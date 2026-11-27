package com.Platform.Blogging.post;

import com.Platform.Blogging.error.NotFoundException;

public class PostNotFoundException  extends NotFoundException {
    public PostNotFoundException(String message) { super(message); }

}
