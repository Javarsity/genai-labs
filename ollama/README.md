# A First Look at the Ollama Spring AI Project

*An introduction to a small Spring Boot application that sends prompts to a locally served Ollama model.*

## The idea

The `ollama` project connects a web API to a language model running through Ollama. A client submits a prompt, Spring AI sends it to the local Ollama service, and the application returns the generated response as plain text.

Unlike a hosted-model integration, this example is configured to use Ollama on your machine. The model runs locally, so you need Ollama and the model files installed; no OpenAI API key is configured in this project.

## How a request flows

1. `OllamaApplication` starts the Spring Boot application.
2. `OllamaController` exposes `GET /ollama/prompt` and reads the required `prompt` query parameter.
3. Spring AI's `ChatClient` sends the prompt to Ollama.
4. The controller returns the generated response content.

The main pieces are:

- **Spring Boot Web MVC** for the HTTP endpoint.
- **Spring AI Ollama starter** for connecting to the local model service and configuring `ChatClient`.
- **`llama3.2:latest`** as the chat model configured in `src/main/resources/application.properties`.

## Try it locally

You will need Java 21 and [Ollama](https://ollama.com/download) installed. Download the model used by the application:

```bash
ollama pull llama3.2:latest
```

List the models available locally:

```bash
ollama ls
```

Run the model:

```bash
ollama run llama3.2
```

Make sure the Ollama service is running. Ollama normally starts its service automatically; if it is not running, start it in a separate terminal:

```bash
ollama serve
```

Then, from the `ollama` directory, start the Spring Boot application:

```bash
./mvnw spring-boot:run
```

On Windows, use `mvnw.cmd spring-boot:run` from PowerShell.

Send a prompt to the application:

```bash
curl --get --data-urlencode "prompt=Explain generative AI in one sentence" \
  http://localhost:8080/ollama/prompt
```

The response body contains the model's answer. The first generation may take longer while the local model loads. Model speed depends on your computer's available memory and hardware.

## What to explore next

This sample is a starting point. You could try another model by changing `spring.ai.ollama.chat.model` to a model installed with Ollama, then add a `POST` endpoint for structured requests, input validation, and provider-error handling. Before exposing the application publicly, consider authentication, rate limiting, and controls for resource usage.
