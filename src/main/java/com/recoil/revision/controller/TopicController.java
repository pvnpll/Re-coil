package com.recoil.revision.controller;


import com.recoil.revision.dto.TopicResponseDto;
import com.recoil.revision.model.RevisionHistory;
import com.recoil.revision.model.Topic;
import com.recoil.revision.services.TopicService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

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
    public List<TopicResponseDto> getAllTopics() {
        return topicService.getAllTopics().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/due")
    public List<TopicResponseDto> getDueTopics() {
        return topicService.getDueTopics().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @PutMapping("/{id}/rate")
    public Topic updateTopicRating(@PathVariable Long id, @RequestParam Integer rating) {
        return topicService.updateTopicRating(id, rating);
    }

    @GetMapping("/weak")
    public List<TopicResponseDto> getWeakTopics() {
        return topicService.getWeakTopics().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/subject/{subject}")
    public List<TopicResponseDto> getTopicsBySubject(@PathVariable String subject) {
        return topicService.getTopicsBySubject(subject).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @DeleteMapping("/{id}")
    public String deleteTopic(@PathVariable Long id) {
        return topicService.deleteTopic(id);
    }

    @GetMapping("/search")
    public List<TopicResponseDto> searchTopics(@RequestParam String name) {
        return topicService.searchTopics(name).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}/history")
    public List<RevisionHistory> getRevisionHistory(@PathVariable Long id) {
        return topicService.getRevisionHistory(id);
    }

    @GetMapping("/paged")
    public Page<TopicResponseDto> getTopicsWithPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "nextRevisionDate") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        Page<Topic> topicsPage = topicService.getTopicsWithPagination(page, size, sortBy, direction);
        List<TopicResponseDto> dtos = topicsPage.getContent().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        return new PageImpl<>(dtos, topicsPage.getPageable(), topicsPage.getTotalElements());
    }

    private TopicResponseDto convertToDto(Topic topic) {
        return new TopicResponseDto(
                topic.getId(),
                topic.getSubject(),
                topic.getTopicName(),
                topic.getRating(),
                topic.getLastRevisedDate(),
                topic.getNextRevisionDate(),
                topic.getRevisionCount()
        );
    }
}
