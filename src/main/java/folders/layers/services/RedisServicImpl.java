package folders.layers.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisServicImpl{

    @Autowired
    private RedisTemplate<String, String> redisConfigHere;

    public void setValue(String key, String value) {
        redisConfigHere.opsForValue().set(key, value);
    }

    public String getValue(String key) {
        return redisConfigHere.opsForValue().get(key);
    }

    public boolean deleteValue(String key) {
        redisConfigHere
                .delete(key);
        return true;
    }

}
