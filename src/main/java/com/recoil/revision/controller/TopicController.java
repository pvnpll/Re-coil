package com.recoil.revision.controller;


import com.recoil.revision.model.RevisionHistory;
import com.recoil.revision.model.Topic;
import com.recoil.revision.services.TopicService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topics")
public class TopicController {

    @Autowired
    private TopicService topicService;

    // Add new topic
    @PostMapping
    public Topic addTopic(@Valid @RequestBody Topic topic) {
        return topicService.saveTopic(topic);
    }

    // Get all topics
    @GetMapping
    public List<Topic> getAllTopics() {
        return topicService.getAllTopics();
    }

    @GetMapping("/due")
    public List<Topic> getDueTopics() {
        return topicService.getDueTopics();
    }

    @PutMapping("/{id}/rate")
    public Topic updateTopicRating(@PathVariable Long id, @RequestParam Integer rating) {
        return topicService.updateTopicRating(id, rating);
    }

    @GetMapping("/weak")
    public List<Topic> getWeakTopics() {
        return topicService.getWeakTopics();
    }

    @GetMapping("/subject/{subject}")
    public List<Topic> getTopicsBySubject(@PathVariable String subject) {
        return topicService.getTopicsBySubject(subject);
    }

    @DeleteMapping("/{id}")
    public String deleteTopic(@PathVariable Long id) {
        return topicService.deleteTopic(id);
    }

    @GetMapping("/search")
    public List<Topic> searchTopics(@RequestParam String name) {
        return topicService.searchTopics(name);
    }

    @GetMapping("/{id}/history")
    public List<RevisionHistory> getRevisionHistory(@PathVariable Long id) {
        return topicService.getRevisionHistory(id);
    }

    @GetMapping("/paged")
    public Page<Topic> getTopicsWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "nextRevisionDate") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        return topicService.getTopicsWithPagination(page, size, sortBy, direction);
    }
}
