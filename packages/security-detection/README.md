# Security Detection

`com.datadoghq:datadog-api-client-security-detection`

## Description

Detection rules, signals, suppressions, security filters, notification rules, historical detections, entity risk scores and threat intelligence.

Retrieves security risk scores for entities in your organization.

Create and manage your security rules, signals, filters, and more. See the [Datadog Security page](https://docs.datadoghq.com/security/) for more information.

Ingest and manage threat intelligence data for security enrichment and investigation.

## Installation

### Maven users

Add this dependency to your project's POM, with `VERSION` replaced by the release you use:

```xml
<dependency>
  <groupId>com.datadoghq</groupId>
  <artifactId>datadog-api-client-security-detection</artifactId>
  <version>VERSION</version>
</dependency>
```

### Gradle users

Add this dependency to your project's build file:

```groovy
implementation "com.datadoghq:datadog-api-client-security-detection:VERSION"
```

The package brings `com.datadoghq:datadog-api-client-core` with it.

## Getting Started

```java
import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.securitydetection.v2.api.EntityRiskScoresApi;

public class Example {
  public static void main(String[] args) throws ApiException {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setUnstableOperationEnabled("v2.listEntityRiskScores", true);
    EntityRiskScoresApi apiInstance = new EntityRiskScoresApi(defaultClient);
    System.out.println(apiInstance.listEntityRiskScores());
  }
}
```

See the README of `com.datadoghq:datadog-api-client-core` for authentication, servers, unstable operations and retries.

## Author

support@datadoghq.com
