package folders.utilitiesConfigrations.configration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfigClassManin {

    @Bean
    public RedisTemplate<String, String> redisConfigHere(RedisConnectionFactory factory) {
        RedisTemplate<String, String> templete = new RedisTemplate<>();
        templete.setConnectionFactory(factory);
        templete.setKeySerializer(new StringRedisSerializer());
        templete.setValueSerializer(new StringRedisSerializer());
        return templete;
    }
}