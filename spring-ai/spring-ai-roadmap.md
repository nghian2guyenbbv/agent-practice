# Spring AI Roadmap 🚀

Welcome to the comprehensive roadmap for mastering **Spring AI** — the framework that brings Spring ecosystem's portability and modular design to artificial intelligence and generative AI applications.

---

## Phase 1: Foundations & Core Concepts
*Understand what Spring AI is and how it integrates with the Spring Boot ecosystem.*

- [ ] **Introduction to Spring AI**
  - What is Spring AI? (Design principles: Portability, Modularity)
  - Comparison with LangChain, LlamaIndex, and Semantic Kernel.
- [ ] **Setting Up the Environment**
  - Java 17+ & Spring Boot 3.x requirements.
  - Maven/Gradle dependency management (Spring Milestones / Snapshots repositories if needed).
- [ ] **Core Abstractions**
  - **Prompt & Message API** (System, User, Assistant messages).
  - **ChatModel & ChatResponse** (Unified interface across AI providers).
  - **EmbeddingModel & EmbeddingResponse**.
  - **ImageModel** & **AudioModel**.

---

## Phase 2: Connecting to AI Providers & Models
*Learn how to configure and switch between different AI model providers seamlessly.*

- [ ] **OpenAI & Azure OpenAI**
  - API Key configuration (`spring.ai.openai.api-key`).
  - Using GPT-4o, GPT-4, and GPT-3.5 models.
- [ ] **Open Source & Local Models**
  - **Ollama** (Running Llama 3, Mistral, Phi-3 locally).
  - **Hugging Face** integration.
- [ ] **Alternative Cloud Providers**
  - Anthropic (Claude)
  - Google Vertex AI / Gemini
  - AWS Bedrock
  - Mistral AI

---

## Phase 3: Advanced Prompting & Structured Outputs
*Go beyond simple text generation.*

- [ ] **Prompt Templates**
  - Using `PromptTemplate` and `SystemPromptTemplate`.
  - Placeholder substitution (`{topic}`, `{context}`).
- [ ] **Structured Output / Entity Extraction**
  - Mapping AI responses directly to Java Records and POJOs using `BeanOutputConverter`.
  - Using `MapOutputConverter` and `ListOutputConverter`.
- [ ] **Function Calling (Tool Execution)**
  - Exposing Java methods/services to the LLM.
  - Configuring `@Bean` functions or method annotations for dynamic tool execution.

---

## Phase 4: Retrieval-Augmented Generation (RAG)
*Connect LLMs to your private data and enterprise knowledge bases.*

- [ ] **Document Readers & Transformers**
  - Reading PDFs, Markdown, JSON, Text files (`TikaDocumentReader`, `TextReader`).
  - Document splitting and chunking strategies (`TokenTextSplitter`).
- [ ] **Vector Databases**
  - Understanding Vector Embeddings.
  - Integration with Spring AI Vector Stores:
    - **PGVector** (PostgreSQL)
    - **Milvus**
    - **Chroma**
    - **Neo4j**
    - **Pinecone**
    - **Redis**
- [ ] **RAG Architecture Implementation**
  - Loading documents $\rightarrow$ Generating Embeddings $\rightarrow$ Storing in Vector DB $\rightarrow$ Semantic Similarity Search $\rightarrow$ Augmenting Prompts.
  - Using `VectorStore` API and `QuestionAnswerAdvisor`.

---

## Phase 5: Chat Memory, Advisors, & Agents
*Build stateful, conversational AI applications.*

- [ ] **Chat Memory**
  - Maintaining conversation history (`ChatMemory`, `InMemoryChatMemory`).
  - Integrating chat memory with persistent stores (JDBC, Redis).
- [ ] **Advisors API**
  - Using `MessageChatMemoryAdvisor` and `QuestionAnswerAdvisor`.
  - Writing custom Advisors for logging, security, content filtering, and rate limiting.
- [ ] **Agentic Workflows**
  - Building autonomous agents with reasoning and tool loops.
  - Multi-step task execution.

---

## Phase 6: Evaluation, Testing, & Production Readiness
*Ensure your Spring AI application is reliable, secure, and production-ready.*

- [ ] **Evaluation & Observability**
  - Monitoring token usage and latency.
  - Integrating with Spring Boot Actuator and Micrometer.
  - Evaluating RAG accuracy (Faithfulness, Relevance).
- [ ] **Security & Resilience**
  - Handling API rate limits and circuit breakers (Resilience4j).
  - Sanitizing user inputs and preventing prompt injection.
- [ ] **Testing Spring AI Apps**
  - Mocking AI models and responses (`MockChatModel`).
  - Integration testing with Testcontainers (e.g., Testcontainers for Ollama or PGVector).

---

## Phase 7: Capstone Projects
*Put your knowledge into practice with real-world projects.*

1. **Enterprise Knowledge Bot:** A RAG-based chatbot that answers employee HR/IT questions from internal company PDFs using PGVector and Ollama.
2. **AI-Powered E-Commerce Assistant:** A chat assistant with function calling that can search inventory, check order status, and recommend products.
3. **Structured Data Extractor:** An automated pipeline that reads scanned invoices, extracts line items into Java records using Spring AI, and saves them to a database.

---
*Happy Coding with Spring AI! 🚀*
