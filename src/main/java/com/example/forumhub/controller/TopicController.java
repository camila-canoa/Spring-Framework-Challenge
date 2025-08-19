package com.example.forumhub.controller;

import com.example.forumhub.domain.Topic;
import com.example.forumhub.domain.StatusTopic;
import com.example.forumhub.dto.TopicDTOs.CreateTopicRequest;
import com.example.forumhub.dto.TopicDTOs.UpdateTopicRequest;
import com.example.forumhub.dto.TopicDTOs.TopicResponse;
import com.example.forumhub.repository.TopicRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/topics")
public class TopicController {

    private final TopicRepository repository;

    public TopicController(TopicRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    @Transactional
    public ResponseEntity<TopicResponse> create(@Valid @RequestBody CreateTopicRequest body,
                                                UriComponentsBuilder uriBuilder) {
        Topic entity = Topic.builder()
                .titulo(body.titulo())
                .mensagem(body.mensagem())
                .autor(body.autor())
                .curso(body.curso())
                .status(body.status())
                .build();
        repository.save(entity);
        URI uri = uriBuilder.path("/api/topics/{id}").buildAndExpand(entity.getId()).toUri();
        return ResponseEntity.created(uri).body(TopicResponse.from(entity));
    }

    @GetMapping
    public ResponseEntity<Page<TopicResponse>> list(
            @PageableDefault(size = 10, sort = "dataCriacao") Pageable pageable,
            @RequestParam(value = "status", required = false) StatusTopic status
    ) {
        Page<TopicResponse> page = (status == null
                ? repository.findAll(pageable)
                : repository.findByStatus(status, pageable))
                .map(TopicResponse::from);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicResponse> get(@PathVariable Long id) {
        return repository.findById(id)
                .map(t -> ResponseEntity.ok(TopicResponse.from(t)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<TopicResponse> update(@PathVariable Long id,
                                                @Valid @RequestBody UpdateTopicRequest body) {
        return repository.findById(id)
                .map(entity -> {
                    if (body.titulo() != null) entity.setTitulo(body.titulo());
                    if (body.mensagem() != null) entity.setMensagem(body.mensagem());
                    if (body.status() != null) entity.setStatus(body.status());
                    if (body.autor() != null) entity.setAutor(body.autor());
                    if (body.curso() != null) entity.setCurso(body.curso());
                    return ResponseEntity.ok(TopicResponse.from(entity));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return repository.findById(id)
                .map(entity -> {
                    repository.delete(entity);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
