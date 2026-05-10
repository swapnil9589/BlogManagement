package folders.services;

import folders.entities.BlogsEntity;
import folders.entities.UserEntity;
import folders.repositories.BlogsRepository;
import folders.repositories.UserRepository;
import folders.utils.RunTimeExceptionManager;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class BlogsService {
    private final BlogsRepository blogsRepository;
    private final UserRepository user;

    public List<Optional<BlogsEntity>> allBlogOfUser(String username) {
        UserEntity userByUsername = user.findUserByUsername(username);
        if (userByUsername == null) throw new RunTimeExceptionManager("USER NOT FOUND PLEASE CHECK USERNAME");
        List<String> blogsId = userByUsername.getBlogsId();
        List<Optional<BlogsEntity>> allblogOfUser = new ArrayList<>();
        for (String id : blogsId) {
            Optional<BlogsEntity> byId = blogsRepository.findById(id);
            allblogOfUser.add(byId);
        }
        return allblogOfUser;
    }


    public BlogsEntity blogById(String blogId) {
        Optional<BlogsEntity> byIdBlog = blogsRepository.findById(blogId);
        return byIdBlog.orElse(null);
    }


    public BlogsEntity postblog(String username, BlogsEntity blog) {
        UserEntity dbuser = user.findUserByUsername(username);
        if (dbuser == null) throw new RunTimeExceptionManager("USER NOT FOUND PLEASE CHECK USERNAME");
        BlogsEntity saveBlog = blogsRepository.save(blog);
        boolean add = dbuser.getBlogsId().add(saveBlog.getId());
        user.save(dbuser);
        return saveBlog;
    }

    public boolean removeBlog(String username) {
        UserEntity userByUsername = user.findUserByUsername(username);
        return true;
    }

}
