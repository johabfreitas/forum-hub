package br.com.johabfreitas.forumhub.repository;

import br.com.johabfreitas.forumhub.model.Reply;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReplyRepository extends JpaRepository<Reply, Long> {
}
