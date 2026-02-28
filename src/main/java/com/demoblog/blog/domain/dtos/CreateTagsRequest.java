package com.demoblog.blog.domain.dtos;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateTagsRequest {
    @NotEmpty(message = "Tag names cannot be empty")
    @Size(min = 1, max = 10, message = "At least {min} or last than {max} tag(s) name must be provided")
    private Set< @Pattern(regexp = "^[\\w\\s-]+$", message = "Category name can only contain letters, numbers, spaces, and hyphens")
                 @Size(min = 2, max = 30, message = "Category name must be between {min} and {max} characters")
            String> names;
}
