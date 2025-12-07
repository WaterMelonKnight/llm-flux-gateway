"A Cloud-Native, High-Performance AI Gateway built with Java Spring Boot 3 & WebFlux." "一款基于 Java Spring Boot 3 和 K8s 的云原生高性能 AI 流量治理与计费网关。"
# llm-flux-gateway
# LLM-Flux Gateway
# 智流 (LLM-Flux)


graph TD
User[用户/客户端] -->|1. Bearer sk-virtual-key| Nginx[Nginx / L4 Load Balancer]
Nginx -->|2. HTTP Request| GW[Spring Cloud Gateway (Java)]

    subgraph "核心网关层 (Java)"
        GW -->|3. 鉴权 & 余额检查| Redis[(Redis 缓存)]
        GW -->|4. 路由转发| Provider[OpenAI / Claude / DeepSeek]
        GW -->|5. 异步落库| Async[Spring Event / 异步线程]
    end
    
    subgraph "数据持久层"
        Async -->|6. 写入流水 & 同步余额| MySQL[(MySQL 数据库)]
        MySQL -.->|7. 定时对账| Redis
    end