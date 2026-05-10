package folders.controllers;

import folders.entities.BlogsEntity;
import folders.services.BlogsService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@RestController
@RequestMapping("/api-v1/blogs")
public class BlogsController {
    private final BlogsService blogsService;


    @GetMapping("/{username}")
    public List<Optional<BlogsEntity>> fetchAllBlogs(@PathVariable String username) {
        return blogsService.allBlogOfUser(username);
    }

    @PostMapping("/{username}")
    public boolean postBlog(@PathVariable String username, @RequestBody BlogsEntity blog) {
        blogsService.postblog(username, blog);
        return true;
    }

    @GetMapping
    public BlogsEntity findbyidBlog(@RequestParam String id) {
        return blogsService.blogById(id);
    }
}
