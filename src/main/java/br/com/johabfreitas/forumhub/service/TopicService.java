package br.com.johabfreitas.forumhub.service;

import br.com.johabfreitas.forumhub.dto.TopicDTO;
import br.com.johabfreitas.forumhub.model.Topic;
import br.com.johabfreitas.forumhub.model.User;
import br.com.johabfreitas.forumhub.repository.TopicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TopicService {

    private final TopicRepository topicRepository;

    public List<Topic> list() {
        return topicRepository.findAll();
    }

    public Topic get(Long id) {
        return topicRepository.findById(id).orElseThrow();
    }

    public Topic create(TopicDTO dto, User author) {
        Topic t = new Topic();
        t.setTitle(dto.getTitle());
        t.setContent(dto.getContent());
        t.setAuthor(author);
        return topicRepository.save(t);
    }

    public Topic update(Long id, TopicDTO dto) {
        Topic t = get(id);
        t.setTitle(dto.getTitle());
        t.setContent(dto.getContent());
        return topicRepository.save(t);
    }

    public void delete(Long id) {
        topicRepository.deleteById(id);
    }
}
