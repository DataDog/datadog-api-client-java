# AI Guard

`com.datadoghq:datadog-api-client-ai-guard`

## Description

Evaluation of LLM interactions for prompt injection, jailbreaks and other threats.

Evaluate LLM interactions for security threats such as prompt injection and jailbreak attempts.

## Installation

### Maven users

Add this dependency to your project's POM, with `VERSION` replaced by the release you use:

```xml
<dependency>
  <groupId>com.datadoghq</groupId>
  <artifactId>datadog-api-client-ai-guard</artifactId>
  <version>VERSION</version>
</dependency>
```

### Gradle users

Add this dependency to your project's build file:

```groovy
implementation "com.datadoghq:datadog-api-client-ai-guard:VERSION"
```

The package brings `com.datadoghq:datadog-api-client-core` with it.

## Getting Started

```java
import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.aiguard.v2.api.AiGuardApi;

public class Example {
  public static void main(String[] args) throws ApiException {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setUnstableOperationEnabled("v2.evaluateAIGuardRequest", true);
    AiGuardApi apiInstance = new AiGuardApi(defaultClient);
    // Define the arguments of the call first.
    System.out.println(apiInstance.evaluateAIGuardRequest(body));
  }
}
```

See the README of `com.datadoghq:datadog-api-client-core` for authentication, servers, unstable operations and retries.

## Author

support@datadoghq.com
