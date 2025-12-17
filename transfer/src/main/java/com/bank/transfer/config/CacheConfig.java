package com.bank.transfer.config;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.jcache.JCacheCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.cache.Caching;
import javax.cache.configuration.MutableConfiguration;
import javax.cache.expiry.CreatedExpiryPolicy;
import javax.cache.expiry.Duration;
import java.util.concurrent.TimeUnit;

/**
 * Конфигурация кеширования для приложения Transfer
 */
@Configuration
@EnableCaching
public class CacheConfig {

    private static final String PROFILE_CACHE = "profileCache";
    private static final int TTL_DAYS = 5;

    @Bean
    public CacheManager cacheManager() {
        final javax.cache.CacheManager jcacheCacheManager = Caching.getCachingProvider()
                .getCacheManager();

        if (jcacheCacheManager.getCache(PROFILE_CACHE) == null) {
            final javax.cache.configuration.Configuration<Object, Object> configuration =
                    createCacheConfiguration();
            jcacheCacheManager.createCache(PROFILE_CACHE, configuration);
        }

        return new JCacheCacheManager(jcacheCacheManager);
    }

    /**
     * Создает конфигурацию кеша с TTL 5 дней
     * @return конфигурация кеша
     */
    private javax.cache.configuration.Configuration<Object, Object> createCacheConfiguration() {
        return new MutableConfiguration<Object, Object>()
                .setTypes(Object.class, Object.class)
                .setStoreByValue(false)
                .setExpiryPolicyFactory(
                        CreatedExpiryPolicy.factoryOf(
                                new Duration(TimeUnit.DAYS, TTL_DAYS)
                        )
                )
                .setStatisticsEnabled(true);
    }
}
