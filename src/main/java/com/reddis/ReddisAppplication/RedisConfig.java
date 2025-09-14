package com.reddis.ReddisAppplication;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.util.List;

@Configuration
public class RedisConfig {

    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory factory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(factory);

        template.setKeySerializer(new StringRedisSerializer());
        template.setValueSerializer(new GenericJackson2JsonRedisSerializer());

        return template;
    }
    @Bean
    public EmbeddingModel embeddingModel() {
        return new EmbeddingModel() {
            @Override
            public EmbeddingResponse call(EmbeddingRequest request) {
                return null;
            }

            @Override
            public float[] embed(String text) {
                // Dummy logic – return a fixed-size vector
                return new float[]{0.0f, 0.0f, 0.0f};
            }

            @Override
            public float[] embed(Document document) {
                return new float[0];
            }

            @Override
            public List<float[]> embed(List<String> texts) {
                return EmbeddingModel.super.embed(texts);
            }

            @Override
            public List<float[]> embed(List<Document> documents, EmbeddingOptions options, BatchingStrategy batchingStrategy) {
                return EmbeddingModel.super.embed(documents, options, batchingStrategy);
            }

            @Override
            public EmbeddingResponse embedForResponse(List<String> texts) {
                return EmbeddingModel.super.embedForResponse(texts);
            }

            @Override
            public int dimensions() {
                return EmbeddingModel.super.dimensions();
            }
        };
    }
}
