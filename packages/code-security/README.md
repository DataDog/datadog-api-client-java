# Code Security

`com.datadoghq:datadog-api-client-code-security`

## Description

Static analysis rulesets and analysis server.

Manage the configuration of Code Security, such as custom IaC (Infrastructure as Code) rules written in Rego.
See [Code Security](https://docs.datadoghq.com/security/code_security/) for more information.

API for static analysis

## Installation

### Maven users

Add this dependency to your project's POM, with `VERSION` replaced by the release you use:

```xml
<dependency>
  <groupId>com.datadoghq</groupId>
  <artifactId>datadog-api-client-code-security</artifactId>
  <version>VERSION</version>
</dependency>
```

### Gradle users

Add this dependency to your project's build file:

```groovy
implementation "com.datadoghq:datadog-api-client-code-security:VERSION"
```

The package brings `com.datadoghq:datadog-api-client-core` with it.

## Getting Started

```java
import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.codesecurity.v2.api.CodeSecurityApi;

public class Example {
  public static void main(String[] args) throws ApiException {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setUnstableOperationEnabled("v2.listSecurityIaCCustomRules", true);
    CodeSecurityApi apiInstance = new CodeSecurityApi(defaultClient);
    System.out.println(apiInstance.listSecurityIaCCustomRules());
  }
}
```

See the README of `com.datadoghq:datadog-api-client-core` for authentication, servers, unstable operations and retries.

## Author

support@datadoghq.com
