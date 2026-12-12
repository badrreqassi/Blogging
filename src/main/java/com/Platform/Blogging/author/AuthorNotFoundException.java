package com.Platform.Blogging.author;

import com.Platform.Blogging.error.NotFoundException;

public class AuthorNotFoundException extends NotFoundException {
    public AuthorNotFoundException(String message) {
        super(message);
    }
}
