package folders.utilitiesConfigrations.configration;

import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.MongoTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@EnableTransactionManagement
public class TrancationConfig {
    @Bean
    public PlatformTransactionManager trancationConfig(MongoDatabaseFactory factory) {
        return new MongoTransactionManager(factory);
    }
}

