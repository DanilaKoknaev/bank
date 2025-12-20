package com.bank.profile.config;

import org.springframework.cache.CacheManager;
import org.springframework.cache.jcache.JCacheCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.cache.Caching;
import javax.cache.expiry.CreatedExpiryPolicy;
import javax.cache.expiry.Duration;
import java.util.concurrent.TimeUnit;

/**
 * Конфигурация кэширования для profile сервиса
 */
@Configuration
public class CacheConfig {

    private static final String ACCOUNT_CACHE = "accountCache";

    /**
     * Создаем CacheManager для кэширования данных аккаунтов
     */
    @Bean
    public CacheManager cacheManager() {

        final javax.cache.CacheManager jCacheManager = Caching.getCachingProvider()
                .getCacheManager();

        if (jCacheManager.getCache(ACCOUNT_CACHE) == null) {
            final javax.cache.configuration.Configuration<Object, Object> configuration =
                    new javax.cache.configuration.MutableConfiguration<Object, Object>()
                            .setTypes(Object.class, Object.class)
                            .setStoreByValue(false)
                            .setExpiryPolicyFactory(CreatedExpiryPolicy.factoryOf(
                                            new Duration(TimeUnit.DAYS, 30)
                                    )
                            )
                            .setStatisticsEnabled(true);

            jCacheManager.createCache(ACCOUNT_CACHE, configuration);
        }

        return new JCacheCacheManager(jCacheManager);
    }
}
