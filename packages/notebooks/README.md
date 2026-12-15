# Notebooks

`com.datadoghq:datadog-api-client-notebooks`

## Description

Notebooks.

Interact with your notebooks through the API to make it easier to organize, find, and
share all of your notebooks with your team and organization. For more information, see the
[Notebooks documentation](https://docs.datadoghq.com/notebooks/).

## Installation

### Maven users

Add this dependency to your project's POM, with `VERSION` replaced by the release you use:

```xml
<dependency>
  <groupId>com.datadoghq</groupId>
  <artifactId>datadog-api-client-notebooks</artifactId>
  <version>VERSION</version>
</dependency>
```

### Gradle users

Add this dependency to your project's build file:

```groovy
implementation "com.datadoghq:datadog-api-client-notebooks:VERSION"
```

The package brings `com.datadoghq:datadog-api-client-core` with it.

## Getting Started

```java
import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.notebooks.v1.api.NotebooksApi;

public class Example {
  public static void main(String[] args) throws ApiException {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    NotebooksApi apiInstance = new NotebooksApi(defaultClient);
    System.out.println(apiInstance.listNotebooks());
  }
}
```

See the README of `com.datadoghq:datadog-api-client-core` for authentication, servers, unstable operations and retries.

## Author

support@datadoghq.com
