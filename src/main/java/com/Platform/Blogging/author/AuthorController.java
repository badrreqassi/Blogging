package com.Platform.Blogging.author;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RequestMapping("/author")
@RestController
public class AuthorController {
    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @PostMapping
    public ResponseEntity<AuthorResponse> createAuthor(@Valid @RequestBody AuthorRequest request) {
        AuthorResponse author = this.authorService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(author.id())
                .toUri();
        return ResponseEntity.created(location)
                .header("X-Request-Id", UUID.randomUUID().toString()).body(author);

    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorResponse> getAuthorById(@PathVariable Long id) {
        AuthorResponse author = this.authorService.getAuthor(id);
        return ResponseEntity.ok()
                .header("X-Request-Id", UUID.randomUUID().toString()).body(author);
    }
    @PutMapping("/{id}")
    public ResponseEntity<AuthorResponse> updatePostById(@PathVariable Long id,@Valid @RequestBody AuthorRequest request) {
        AuthorResponse author = this.authorService.updateAuthor(id ,request);
        return ResponseEntity.ok()
                .header("X-Request-Id", UUID.randomUUID().toString()).body(author);

    }

    }
