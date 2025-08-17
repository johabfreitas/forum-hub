package br.com.johabfreitas.forumhub.controller;

import br.com.johabfreitas.forumhub.dto.ReplyDTO;
import br.com.johabfreitas.forumhub.model.Reply;
import br.com.johabfreitas.forumhub.model.User;
import br.com.johabfreitas.forumhub.repository.UserRepository;
import br.com.johabfreitas.forumhub.service.ReplyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topics/{topicId}/replies")
@RequiredArgsConstructor
public class ReplyController {

    private final ReplyService replyService;
    private final UserRepository userRepository;

    @GetMapping
    public List<Reply> list(@PathVariable Long topicId) {
        return replyService.listByTopic(topicId);
    }

    @PostMapping
    public ResponseEntity<Reply> create(@PathVariable Long topicId, @RequestBody ReplyDTO dto, Authentication auth) {
        User author = userRepository.findByUsername(auth.getName()).orElseThrow();
        return ResponseEntity.ok(replyService.create(topicId, dto, author));
    }
}
