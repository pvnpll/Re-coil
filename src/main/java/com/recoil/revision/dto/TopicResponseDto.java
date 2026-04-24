package com.recoil.revision.dto;

import java.time.LocalDate;

public class TopicResponseDto {
    private Long id;
    private String subject;
    private String topicName;
    private Integer rating;
    private LocalDate lastRevisedDate;
    private LocalDate nextRevisionDate;
    private Integer revisionCount;

    public TopicResponseDto() {
    }

    public TopicResponseDto(Long id, String subject, String topicName, Integer rating,
                           LocalDate lastRevisedDate, LocalDate nextRevisionDate, Integer revisionCount) {
        this.id = id;
        this.subject = subject;
        this.topicName = topicName;
        this.rating = rating;
        this.lastRevisedDate = lastRevisedDate;
        this.nextRevisionDate = nextRevisionDate;
        this.revisionCount = revisionCount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getTopicName() {
        return topicName;
    }

    public void setTopicName(String topicName) {
        this.topicName = topicName;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public LocalDate getLastRevisedDate() {
        return lastRevisedDate;
    }

    public void setLastRevisedDate(LocalDate lastRevisedDate) {
        this.lastRevisedDate = lastRevisedDate;
    }

    public LocalDate getNextRevisionDate() {
        return nextRevisionDate;
    }

    public void setNextRevisionDate(LocalDate nextRevisionDate) {
        this.nextRevisionDate = nextRevisionDate;
    }

    public Integer getRevisionCount() {
        return revisionCount;
    }

    public void setRevisionCount(Integer revisionCount) {
        this.revisionCount = revisionCount;
    }
}
