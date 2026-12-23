# A First Look at the OpenAI Spring AI Project

*An introduction to a small Spring Boot application that sends a prompt to OpenAI and returns the model's response.*

## The idea

The `openai` project is a minimal Java example of connecting a web API to a generative AI model. A client sends a prompt to the application, Spring AI passes it to the configured OpenAI service, and the application returns the response as plain text.

It is intentionally small: the project demonstrates the basic integration rather than providing a complete chat product or user interface.

## How a request flows

1. `OpenAiApplication` starts the Spring Boot application.
2. `OpenAiController` exposes `GET /openai/prompt` and reads the required `prompt` query parameter.
3. Spring AI's `ChatClient` sends that text as a user message.
4. The controller returns the generated response content.

The main pieces are:

- **Spring Boot Web MVC** for the HTTP endpoint.
- **Spring AI OpenAI starter** for the model integration and `ChatClient` configuration.
- **`OPENAI_API_KEY`** for credentials, read from the environment rather than stored in source control.

## Try it locally

You will need Java 21 and the OpenAI API key available to your environment.

From the `openai` directory, set the key and start the application:

```bash
export OPENAI_API_KEY="your-api-key"
./mvnw spring-boot:run
```

On Windows PowerShell, set the environment variable with `$env:OPENAI_API_KEY="your-api-key"` before running `mvnw.cmd spring-boot:run`.

Then send a prompt:

```bash
curl --get --data-urlencode "prompt=Explain generative AI in one sentence" \
  http://localhost:8080/openai/prompt
```

The response body contains the model's answer. The API key should remain private: do not commit it to this repository or include it in a request URL.

## What to explore next

This sample is a starting point. Natural next steps include adding a `POST` endpoint for structured requests, validating input, handling provider errors, and building a user interface. Before exposing it publicly, consider authentication, rate limiting, and controls for usage and costs.
