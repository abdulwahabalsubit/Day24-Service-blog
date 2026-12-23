package org.example.day24serviceblog.Model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Blog {
    @NotNull(message = "the id should be not empty")
    private String id;
    @NotNull(message = "the title should be not empty")
    @Size(min = 4)
    private String title;
    @NotNull(message = "the body should be not empty")
    private String body;
}
