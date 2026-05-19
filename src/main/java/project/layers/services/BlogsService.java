package project.layers.services;

import project.helpers.blogdto.BlogDto;
import project.layers.entities.BlogsEntity;
import project.layers.entities.UserEntity;
import project.layers.repositories.BlogsRepository;
import project.layers.repositories.UserRepository;
import project.utils.RunTimeExceptionManager;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class BlogsService {
    private final BlogsRepository blogsRepository;
    private final UserRepository user;
    private final ModelMapper modelMapper;

    public List<BlogsEntity> allBlogOfUser(String username) {
        UserEntity userByUsername = user.findUserByUsername(username);
        if (userByUsername == null) throw new RunTimeExceptionManager("USER NOT FOUND PLEASE CHECK USERNAME");
        List<String> blogsId = userByUsername.getBlogsId();

        return blogsRepository.findAllById(blogsId);
    }


    public BlogsEntity blogById(String blogid) {
        Optional<BlogsEntity> byIdBlog = blogsRepository.findById(blogid);
        return byIdBlog.orElse(null);
    }


    public BlogsEntity postblog(String username, BlogDto blog) {

        UserEntity dbuser = user.findUserByUsername(username);

        if (dbuser == null) throw new RunTimeExceptionManager("You can't Post Blog");

        BlogsEntity mapblogs = modelMapper.map(blog, BlogsEntity.class);

        BlogsEntity saveBlog = blogsRepository.save(mapblogs);

        boolean add = dbuser.getBlogsId().add(saveBlog.getId());

        user.save(dbuser);
        return saveBlog;
    }

    public boolean removeBlog(String username) {
        UserEntity userByUsername = user.findUserByUsername(username);
        return true;
    }

}
