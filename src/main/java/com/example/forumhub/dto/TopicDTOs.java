package com.example.forumhub.dto;

import com.example.forumhub.domain.StatusTopic;
import com.example.forumhub.domain.Topic;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class TopicDTOs {

    public record CreateTopicRequest(
            @NotBlank @Size(max = 150) String titulo,
            @NotBlank String mensagem,
            @NotBlank @Size(max = 100) String autor,
            @NotBlank @Size(max = 100) String curso,
            @NotNull StatusTopic status
    ) {}

    public record UpdateTopicRequest(
            @Size(max = 150) String titulo,
            String mensagem,
            StatusTopic status,
            @Size(max = 100) String autor,
            @Size(max = 100) String curso
    ) {}

    public record TopicResponse(
            Long id,
            String titulo,
            String mensagem,
            LocalDateTime dataCriacao,
            StatusTopic status,
            String autor,
            String curso
    ) {
        public static TopicResponse from(Topic t) {
            return new TopicResponse(
                    t.getId(),
                    t.getTitulo(),
                    t.getMensagem(),
                    t.getDataCriacao(),
                    t.getStatus(),
                    t.getAutor(),
                    t.getCurso()
            );
        }
    }
}
