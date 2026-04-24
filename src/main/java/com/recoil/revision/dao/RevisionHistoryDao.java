package com.recoil.revision.dao;

import com.recoil.revision.model.RevisionHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
    public interface RevisionHistoryDao extends JpaRepository<RevisionHistory, Long> {
        List<RevisionHistory> findByTopicId(Long topicId);
    }
