package com.recoil.revision.services;

import com.recoil.revision.dao.RevisionHistoryDao;
import com.recoil.revision.dao.TopicDAO;
import com.recoil.revision.exceptions.TopicNotFoundException;
import com.recoil.revision.model.RevisionHistory;
import com.recoil.revision.model.Topic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Service
public class TopicService {

    private static final String DEFAULT_SORT_BY = "nextRevisionDate";
    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of(
            "rating",
            "topicName",
            DEFAULT_SORT_BY,
            "lastRevisedDate"
    );

    @Autowired
    private TopicDAO topicDao;

    @Autowired
    private RevisionHistoryDao revisionHistoryDao;

    // Add new topic
    public Topic saveTopic(Topic topic) {
        topic.setLastRevisedDate(LocalDate.now());
        topic.setNextRevisionDate(calculateNextRevision(topic.getRating()));
        topic.setRevisionCount(1);

        return topicDao.save(topic);
    }

    // Get all topics
    public List<Topic> getAllTopics() {
        return topicDao.findAll();
    }

    public List<Topic> getDueTopics() {
        return topicDao.findByNextRevisionDateLessThanEqual(LocalDate.now());
    }

    public Topic updateTopicRating(Long id, Integer newRating) {
        Topic topic = topicDao.findById(id)
                .orElseThrow(() -> new TopicNotFoundException("Topic not found"));

        Integer oldRating = topic.getRating();

        // Save revision history
        RevisionHistory history = new RevisionHistory();
        history.setTopic(topic);
        history.setOldRating(oldRating);
        history.setNewRating(newRating);
        history.setRevisionDate(LocalDate.now());

        revisionHistoryDao.save(history);

        // Update topic
        topic.setRating(newRating);
        topic.setLastRevisedDate(LocalDate.now());
        topic.setNextRevisionDate(calculateNextRevision(newRating));
        topic.setRevisionCount(topic.getRevisionCount() + 1);

        return topicDao.save(topic);
    }

    public List<Topic> getTopicsBySubject(String subject) {
        return topicDao.findBySubject(subject);
    }

    public List<Topic> getWeakTopics() {
        return topicDao.findByRatingLessThanEqual(2);
    }

    public String deleteTopic(long id) {
        Topic topic = topicDao.findById(id).orElseThrow(() -> new TopicNotFoundException("Topic not found"));
        return "Topic with name " + topic.getTopicName() + " has been deleted";
    }

    public List<Topic> searchTopics(String topicName) {
        return topicDao.findByTopicNameContainingIgnoreCase(topicName);
    }

    public List<RevisionHistory> getRevisionHistory(Long topicId) {
        return revisionHistoryDao.findByTopicId(topicId);
    }

    public Page<Topic> getTopicsWithPagination(int page, int size, String sortBy, String direction) {
        int validatedSize = Math.min(size, 50);
        Sort.Direction sortDirection = "desc".equalsIgnoreCase(direction) ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, validatedSize, Sort.by(sortDirection, resolveSortBy(sortBy)));
        return topicDao.findAll(pageable);
    }

    private String resolveSortBy(String sortBy) {
        if (sortBy == null || sortBy.isBlank()) {
            return DEFAULT_SORT_BY;
        }

        return ALLOWED_SORT_FIELDS.contains(sortBy) ? sortBy : DEFAULT_SORT_BY;
    }

    // Rating logic
    public LocalDate calculateNextRevision(Integer rating) {
        LocalDate today = LocalDate.now();

        if (rating == 1) {
            return today.plusDays(1);
        } else if (rating == 2) {
            return today.plusDays(3);
        } else if (rating == 3) {
            return today.plusDays(7);
        } else if (rating == 4) {
            return today.plusDays(15);
        } else {
            return today.plusDays(30);
        }
    }
}
