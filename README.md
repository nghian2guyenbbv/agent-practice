# Spring AI RAG + Prometheus + Grafana observability

Stack: Spring Boot 3.5, Spring AI 1.0 (Gemini via OpenAI-compatible API), Open-Meteo weather (no key), Qdrant (vector store), MySQL (chat memory), Actuator + Micrometer, Prometheus, Grafana.

## Run
```
$env:GEMINI_API_KEY="..."           # Google AI Studio key (used via Gemini's OpenAI-compatible endpoint)
docker compose -f compose.yml up -d --build   # app + qdrant + mysql + prometheus + grafana
```
To run the app on the host instead: `docker compose -f compose.yml up -d qdrant mysql prometheus grafana` then `mvn spring-boot:run`.
Optionally drop `javatechie_employee_handbook_rag_demo.pdf` in `src/main/resources` to be ingested on startup.

## Endpoints (port 9292)
- Swagger: http://localhost:9292/swagger-ui/index.html
- `GET /api/chat?message=` – chat with JDBC memory
- `GET /api/tool?message=` – tool calling (weather/time)
- `GET /rag/connect?message=` – RAG over Qdrant
- `GET /actuator/prometheus` – metrics

## Observability
1. Prometheus: http://localhost:9090 (scrapes `host.docker.internal:9292` every 5s).
2. Grafana: http://localhost:3000 (admin/admin) → Connections → Data sources → Prometheus, URL `http://prometheus:9090`.
3. New dashboard → metric `gen_ai_client_operation_seconds_count`, filter by label `gen_ai_operation_name` (`chat`, `embedding`); also `gen_ai_client_token_usage_total`, `spring_ai_advisor_*`, `spring_ai_tool_*`.
