# GPT Image 2.6 Java SDK for RunAPI

[![Maven Central](https://img.shields.io/maven-central/v/ai.runapi/runapi-gpt-image-2.6)](https://central.sonatype.com/artifact/ai.runapi/runapi-gpt-image-2.6)

The GPT Image 2.6 Java SDK provides typed text-to-image and image editing clients. Requests select `gpt-image-2.6-flare` or `gpt-image-2.6-sunburst`.

## Requirements

The SDK targets Java 8 bytecode and is tested on Java 8, 11, 17, and 21.

## Install

```kotlin
dependencies {
  implementation("ai.runapi:runapi-gpt-image-2.6:0.2.0")
}
```

```xml
<dependency>
  <groupId>ai.runapi</groupId>
  <artifactId>runapi-gpt-image-2.6</artifactId>
  <version>0.2.0</version>
</dependency>
```

## Quick start

```java
import ai.runapi.gptimage26.GptImage26Client;
import ai.runapi.gptimage26.types.CompletedTextToImageResponse;
import ai.runapi.gptimage26.types.TextToImageModel;
import ai.runapi.gptimage26.types.TextToImageParams;

GptImage26Client client = GptImage26Client.builder()
    .apiKey(System.getenv("RUNAPI_API_KEY"))
    .build();

CompletedTextToImageResponse result = client.textToImage().run(
    TextToImageParams.builder()
        .model(TextToImageModel.GPT_IMAGE_2_6_FLARE)
        .prompt("A precise product render on white marble")
        .aspectRatio("1:1")
        .outputResolution("1k")
        .build()
);
```

Use `create` to submit, `get` to fetch task status, and `run` to create and poll until completion. Keep `RUNAPI_API_KEY` in the environment or a secret manager.

RunAPI-generated file URLs are temporary. Store generated files in durable storage within 7 days.

## Links

- Model overview: https://runapi.ai/models/gpt-image-2.6
- Flare: https://runapi.ai/models/gpt-image-2.6/flare
- Sunburst: https://runapi.ai/models/gpt-image-2.6/sunburst
- API reference: https://runapi.ai/docs/api/gpt-image-2-6/text-to-image
- SDK docs: https://runapi.ai/docs/resources/sdks
- Repository: https://github.com/runapi-ai/gpt-image-2.6-sdk

## License

Licensed under the Apache License, Version 2.0.
