package com.Platform.Blogging.author;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthorRequest(@NotBlank @Size(max = 150)String name, @Email(message = "Please provide a valid email address") String email) {
}
