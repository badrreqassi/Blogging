package com.Platform.Blogging.comment;

import com.Platform.Blogging.error.NotFoundException;

public class CommentNotFoundException extends NotFoundException {
    public CommentNotFoundException(String message) {
        super(message);
    }
}
