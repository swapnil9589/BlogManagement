package folders.layers.services;

import folders.Dtos.BlogDto.BlogDto;
import folders.entities.BlogsEntity;
import folders.entities.UserEntity;
import folders.layers.repositories.BlogsRepository;
import folders.layers.repositories.UserRepository;
import folders.utilitiesConfigrations.utils.RunTimeExceptionManager;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class BlogsService {
    private final BlogsRepository blogsRepository;
    private final UserRepository user;
    private final ModelMapper modelMapper;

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
