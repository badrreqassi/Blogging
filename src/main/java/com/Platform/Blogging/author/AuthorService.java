package com.Platform.Blogging.author;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthorService {
    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Transactional
    public AuthorResponse create(AuthorRequest request){
        Author save = new Author(request.name(), request.email());
        return AuthorResponse.from(save);
    }
    @Transactional(readOnly = true)
    public  AuthorResponse getAuthor(Long id){
        return  AuthorResponse.from(findAuthorById(id));

    }
    public AuthorResponse updateAuthor(Long id, AuthorRequest request){
        Author author = findAuthorById(id);
        author.setName(request.name());
        author.setEmail(request.email());
        return AuthorResponse.from(authorRepository.saveAndFlush(author));
    }
    private Author findAuthorById(Long id){
        return  this.authorRepository.findById(id).orElseThrow(()->new AuthorNotFoundException("Author with id "+id+"are not found") );
    }

}
