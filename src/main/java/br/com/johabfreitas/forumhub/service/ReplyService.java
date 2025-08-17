package br.com.johabfreitas.forumhub.service;

import br.com.johabfreitas.forumhub.dto.ReplyDTO;
import br.com.johabfreitas.forumhub.model.Reply;
import br.com.johabfreitas.forumhub.model.Topic;
import br.com.johabfreitas.forumhub.model.User;
import br.com.johabfreitas.forumhub.repository.ReplyRepository;
import br.com.johabfreitas.forumhub.repository.TopicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReplyService {

    private final ReplyRepository replyRepository;
    private final TopicRepository topicRepository;

    public List<Reply> list() {
        return replyRepository.findAll();
    }

    public List<Reply> listByTopic(Long topicId) {
        Topic topic = topicRepository.findById(topicId).orElseThrow();
        return topic.getReplies();
    }

    public Reply create(Long topicId, ReplyDTO dto, User author) {
        Topic topic = topicRepository.findById(topicId).orElseThrow();
        Reply r = new Reply();
        r.setContent(dto.getContent());
        r.setAuthor(author);
        r.setTopic(topic);
        return replyRepository.save(r);
    }
}
