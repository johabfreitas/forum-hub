package br.com.johabfreitas.forumhub.controller;

import br.com.johabfreitas.forumhub.dto.TopicDTO;
import br.com.johabfreitas.forumhub.model.Topic;
import br.com.johabfreitas.forumhub.model.User;
import br.com.johabfreitas.forumhub.repository.UserRepository;
import br.com.johabfreitas.forumhub.service.TopicService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topics")
@RequiredArgsConstructor
public class TopicController {

    private final TopicService topicService;
    private final UserRepository userRepository;

    @GetMapping
    public List<Topic> list() {
        return topicService.list();
    }

    @GetMapping("/{id}")
    public Topic get(@PathVariable Long id) {
        return topicService.get(id);
    }

    @PostMapping
    public ResponseEntity<Topic> create(@RequestBody TopicDTO dto, Authentication auth) {
        User author = userRepository.findByUsername(auth.getName()).orElseThrow();
        return ResponseEntity.ok(topicService.create(dto, author));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Topic> update(@PathVariable Long id, @RequestBody TopicDTO dto) {
        return ResponseEntity.ok(topicService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        topicService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
