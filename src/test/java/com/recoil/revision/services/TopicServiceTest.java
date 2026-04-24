package com.recoil.revision.services;

import com.recoil.revision.dao.TopicDAO;
import com.recoil.revision.model.Topic;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.test.util.ReflectionTestUtils;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class TopicServiceTest {

    private TopicService topicService;
    private CapturingTopicDao capturingTopicDao;

    @BeforeEach
    void setUp() {
        topicService = new TopicService();
        capturingTopicDao = new CapturingTopicDao();
        ReflectionTestUtils.setField(topicService, "topicDao", capturingTopicDao.createProxy());
    }

    @Test
    void getTopicsWithPaginationShouldCapSizeAndDefaultSortToNextRevisionDate() {
        topicService.getTopicsWithPagination(0, 75, null, "asc");

        Pageable pageable = capturingTopicDao.getCapturedPageable();
        assertEquals(50, pageable.getPageSize());
        assertEquals(0, pageable.getPageNumber());
        assertSort(pageable, "nextRevisionDate", Sort.Direction.ASC);
    }

    @Test
    void getTopicsWithPaginationShouldUseProvidedSortField() {
        topicService.getTopicsWithPagination(1, 20, "rating", "asc");

        Pageable pageable = capturingTopicDao.getCapturedPageable();
        assertEquals(20, pageable.getPageSize());
        assertEquals(1, pageable.getPageNumber());
        assertSort(pageable, "rating", Sort.Direction.ASC);
    }

    @Test
    void getTopicsWithPaginationShouldFallbackToDefaultForUnsupportedSortField() {
        topicService.getTopicsWithPagination(0, 10, "unsupportedField", "asc");

        assertSort(capturingTopicDao.getCapturedPageable(), "nextRevisionDate", Sort.Direction.ASC);
    }

    @Test
    void getTopicsWithPaginationShouldSupportDescendingOrder() {
        topicService.getTopicsWithPagination(0, 10, "rating", "desc");

        assertSort(capturingTopicDao.getCapturedPageable(), "rating", Sort.Direction.DESC);
    }

    private void assertSort(Pageable pageable, String expectedProperty, Sort.Direction expectedDirection) {
        Sort.Order sortOrder = pageable.getSort().getOrderFor(expectedProperty);
        assertNotNull(sortOrder);
        assertEquals(expectedDirection, sortOrder.getDirection());
    }

    private static final class CapturingTopicDao implements InvocationHandler {

        private Pageable capturedPageable;

        private TopicDAO createProxy() {
            return (TopicDAO) Proxy.newProxyInstance(
                    TopicDAO.class.getClassLoader(),
                    new Class[]{TopicDAO.class},
                    this
            );
        }

        private Pageable getCapturedPageable() {
            return capturedPageable;
        }

        @Override
        public Object invoke(Object proxy, Method method, Object[] args) {
            if ("findAll".equals(method.getName())
                    && args != null
                    && args.length == 1
                    && args[0] instanceof Pageable pageable) {
                capturedPageable = pageable;
                return new PageImpl<>(List.of(new Topic()));
            }

            if ("toString".equals(method.getName())) {
                return "CapturingTopicDao";
            }

            if ("hashCode".equals(method.getName())) {
                return System.identityHashCode(proxy);
            }

            if ("equals".equals(method.getName())) {
                return proxy == args[0];
            }

            throw new UnsupportedOperationException("Unexpected method: " + method.getName());
        }
    }
}
