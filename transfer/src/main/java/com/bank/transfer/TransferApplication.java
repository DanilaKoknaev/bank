package com.bank.transfer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.jcache.JCacheCacheManager;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import javax.cache.Caching;
import javax.cache.configuration.Configuration;
import javax.cache.configuration.MutableConfiguration;
import javax.cache.expiry.CreatedExpiryPolicy;
import javax.cache.expiry.Duration;
import java.util.concurrent.TimeUnit;

@EnableCaching
@EnableFeignClients
@EnableEurekaClient
@SpringBootApplication(scanBasePackages = {"com.bank.common", "com.bank.transfer"})
public class TransferApplication {
    private static final String PROFILE_CACHE = "profileCache";

    public static void main(String[] args) {
        SpringApplication.run(TransferApplication.class, args);
    }

    @Bean
    public CacheManager cacheManager() {
        final javax.cache.CacheManager jcacheCacheManager = Caching.getCachingProvider()
                .getCacheManager();

        // Проверяем, существует ли уже кеш
        if (jcacheCacheManager.getCache(PROFILE_CACHE) == null) {
            final Configuration<Object, Object> configuration = new MutableConfiguration<Object, Object>()
                    .setTypes(Object.class, Object.class)
                    .setStoreByValue(false)
                    .setExpiryPolicyFactory(
                            CreatedExpiryPolicy.factoryOf(
                                    new Duration(TimeUnit.DAYS, 5)  // 5 дней TTL
                            )
                    )
                    .setStatisticsEnabled(true);

            jcacheCacheManager.createCache(PROFILE_CACHE, configuration);
        }

        return new JCacheCacheManager(jcacheCacheManager);
    }
}
