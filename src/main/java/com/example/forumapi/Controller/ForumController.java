package com.example.forumapi.Controller;

import com.example.forumapi.Service.ForumService;
import com.example.forumapi.dto.Forum;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/forum")
public class ForumController {
    private final ForumService forumService;

    public ForumController(ForumService forumService) {
        this.forumService = forumService;
    }

    @GetMapping
    public ResponseEntity<List<Forum>> findAll() {
        List<Forum> forums = forumService.findAll();

        // return new ResponseEntity<>(forum, HttpStatus.OK);
        return ResponseEntity.ok(forums);
    }

    @PostMapping
    public ResponseEntity<Forum> saveForum(@RequestParam long userId,
                                           @RequestBody Forum forum,
                                           UriComponentsBuilder uriBuilder) {
        Forum createdForum = forumService.saveForum(userId, forum);

        URI location = uriBuilder.path("api/forum/{id}")
                .buildAndExpand(createdForum.getThreadId()).toUri();

        return ResponseEntity.created(location).body(createdForum);
    }
}
