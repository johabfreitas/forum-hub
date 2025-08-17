package br.com.johabfreitas.forumhub.repository;

import br.com.johabfreitas.forumhub.model.Topic;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicRepository extends JpaRepository<Topic, Long> {
}
