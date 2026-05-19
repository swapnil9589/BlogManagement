package project.layers.controllers;

import org.springframework.security.core.Authentication;
import project.helpers.blogdto.BlogDto;
import project.layers.entities.BlogsEntity;
import project.layers.services.BlogsService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api-v1/blogs")
public class BlogsController {
    private final BlogsService blogsService;

    @GetMapping
    public List<BlogsEntity> fetchAllBlogs(Authentication authentication) {
        return blogsService.allBlogOfUser(authentication.getName());
    }

    @PostMapping
    public boolean postBlog(@RequestHeader String username, @RequestBody BlogDto blog) {
        blogsService.postblog(username, blog);
        return true;
    }

    @GetMapping("/{blogid}")
    public BlogsEntity findbyidBlog(@RequestParam String blogid) {
        return blogsService.blogById(blogid);
    }
}
