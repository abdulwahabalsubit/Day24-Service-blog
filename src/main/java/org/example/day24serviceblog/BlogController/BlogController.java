package org.example.day24serviceblog.BlogController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.day24serviceblog.ApiResponse.ApiResponse;
import org.example.day24serviceblog.BlogService.BlogService;
import org.example.day24serviceblog.Model.Blog;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/blog")
@RequiredArgsConstructor
public class BlogController {
    private final BlogService blogService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllBlog() {
        ArrayList<Blog> blogs = blogService.getBlogs();
        return ResponseEntity.status(200).body(blogs);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addBlog(@RequestBody @Valid Blog blog, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        blogService.addBlog(blog);
        return ResponseEntity.status(200).body(new ApiResponse("blog added successfull"));
    }

    @PutMapping("/update-blog-by-id/{id}")
    public ResponseEntity<?> updateBlogById(@RequestBody @Valid Blog blog, @PathVariable String id, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdate = blogService.updateBolgById(id, blog);
        if (isUpdate) {
            return ResponseEntity.status(200).body(new ApiResponse("blog updated successfully"));
        } else return ResponseEntity.status(400).body(new ApiResponse("blog not exist"));
    }

    @DeleteMapping("/delete-blog-by-id/{id}")
    public ResponseEntity<?> deleteBlogById(@PathVariable String id) {

        boolean isDelete = blogService.DeleteBlogById(id);
        if (isDelete) {
            return ResponseEntity.status(200).body(new ApiResponse("blog deleted successfully"));
        } else return ResponseEntity.status(400).body(new ApiResponse("blog not exist"));
    }

    @GetMapping("/find-blog-by-id/{id}")
    public ResponseEntity<?> findBlogById(@PathVariable String id) {
        Blog blog = blogService.getBolgById(id);
        if (blog != null) {
            return ResponseEntity.status(200).body(blog);
        } else return ResponseEntity.status(400).body(new ApiResponse("blog not exist"));
    }

    @GetMapping("/find-blog-by-title/{title}")
    public ResponseEntity<?> findBlogByTitle(@PathVariable String title) {
        ArrayList<Blog> blogs = blogService.getBolgsByTitle(title);
        if (blogs != null) {
            return ResponseEntity.status(200).body(blogs);
        } else return ResponseEntity.status(400).body(new ApiResponse("blog not exist"));
    }

}
