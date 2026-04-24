package com.recoil.revision.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "revision_history")
public class RevisionHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer oldRating;

    private Integer newRating;

    private LocalDate revisionDate;

    @ManyToOne
    @JoinColumn(name = "topic_id")
    private Topic topic;

    public RevisionHistory() {
    }

    public Long getId() {
        return id;
    }

    public Integer getOldRating() {
        return oldRating;
    }

    public void setOldRating(Integer oldRating) {
        this.oldRating = oldRating;
    }

    public Integer getNewRating() {
        return newRating;
    }

    public void setNewRating(Integer newRating) {
        this.newRating = newRating;
    }

    public LocalDate getRevisionDate() {
        return revisionDate;
    }

    public void setRevisionDate(LocalDate revisionDate) {
        this.revisionDate = revisionDate;
    }

    public Topic getTopic() {
        return topic;
    }

    public void setTopic(Topic topic) {
        this.topic = topic;
    }
}
