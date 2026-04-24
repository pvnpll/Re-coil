package com.recoil.revision.dao;

import com.recoil.revision.model.Topic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TopicDAO extends JpaRepository<Topic, Long> {

    List<Topic> findByNextRevisionDateLessThanEqual(LocalDate date);

    List<Topic> findByRatingLessThanEqual(Integer rating);

    List<Topic> findBySubject(String subject);

    List<Topic> findByTopicNameContainingIgnoreCase(String topicName);
}
