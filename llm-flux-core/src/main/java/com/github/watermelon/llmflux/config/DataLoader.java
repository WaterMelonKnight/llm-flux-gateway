package com.github.watermelon.llmflux.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ReactiveStringRedisTemplate redisTemplate;

    @Override
    public void run(String... args) throws Exception {
        // 模拟数据：
        // 虚拟Key: sk-user-123
        // 真实Key: sk-real-openai-888 (你自己找个能用的 key 或者填个假的测试)
        // 格式 -> Key: "gw:key:sk-user-123", Value: "sk-real-openai-888"

        System.out.println("🚀 正在初始化测试数据到 Redis...");

        redisTemplate.opsForValue()
                .set("gw:key:sk-user-123", "sk-proj-YourRealOpenAIKeyHere")
                .subscribe(success -> System.out.println("✅ 测试 Key [sk-user-123] 已写入 Redis"));
    }
}
