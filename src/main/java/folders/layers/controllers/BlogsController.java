package folders.layers.controllers;

import folders.Dtos.BlogDto.BlogDto;
import folders.layers.entities.BlogsEntity;
import folders.layers.services.BlogsService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api-v1/blogs")
public class BlogsController {
    private final BlogsService blogsService;


    @GetMapping("/{username}")
    public List<BlogsEntity> fetchAllBlogs(@PathVariable String username) {
        return blogsService.allBlogOfUser(username);
    }

    @PostMapping
    public boolean postBlog(@RequestHeader String username, @RequestBody BlogDto blog) {

        System.out.println("username is "+username+"    here");
        blogsService.postblog(username, blog);
        return true;
    }

    @GetMapping
    public BlogsEntity findbyidBlog(@RequestParam String blogid) {
        return blogsService.blogById(blogid);
    }
}
