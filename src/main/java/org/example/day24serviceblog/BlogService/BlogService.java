package org.example.day24serviceblog.BlogService;

import org.example.day24serviceblog.Model.Blog;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class BlogService {
    ArrayList<Blog> blogs = new ArrayList<>();

    public ArrayList<Blog> getBlogs() {
        return blogs;
    }

    public void addBlog(Blog blog) {
        blogs.add(blog);
    }

    public boolean updateBolgById(String id, Blog blog) {
        for (Blog updateBlog : blogs) {
            if (updateBlog.getId().equalsIgnoreCase(id)) {
                blog.setBody(blog.getBody());
                blog.setTitle(blog.getTitle());
                return true;
            }
        }
        return false;
    }

    public boolean DeleteBlogById(String id) {
        for (Blog deleteBlog : blogs) {
            if (deleteBlog.getId().equalsIgnoreCase(id)) {
                blogs.remove(deleteBlog);
                return true;
            }
        }
        return false;
    }

    public Blog getBolgById(String id) {
        for (Blog findBlog : blogs) {
            if (findBlog.getId().equalsIgnoreCase(id)) {

                return findBlog;
            }
        }
        return null;
    }

    public ArrayList<Blog> getBolgsByTitle(String title) {
        ArrayList<Blog> blogTitle = new ArrayList<>();
        for (Blog getBlogByTitle : blogs) {
            if (getBlogByTitle.getTitle().equalsIgnoreCase(title)) {
                blogTitle.add(getBlogByTitle);
                return blogTitle;
            }
        }
        return null;
    }
}
