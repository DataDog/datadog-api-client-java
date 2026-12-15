# Data Quality Monitoring

`com.datadoghq:datadog-api-client-data-quality-monitoring`

## Description

Data Observability monitor runs.

Manage and run data observability monitors.

## Installation

### Maven users

Add this dependency to your project's POM, with `VERSION` replaced by the release you use:

```xml
<dependency>
  <groupId>com.datadoghq</groupId>
  <artifactId>datadog-api-client-data-quality-monitoring</artifactId>
  <version>VERSION</version>
</dependency>
```

### Gradle users

Add this dependency to your project's build file:

```groovy
implementation "com.datadoghq:datadog-api-client-data-quality-monitoring:VERSION"
```

The package brings `com.datadoghq:datadog-api-client-core` with it.

## Getting Started

```java
import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.dataqualitymonitoring.v2.api.DataObservabilityApi;

public class Example {
  public static void main(String[] args) throws ApiException {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setUnstableOperationEnabled("v2.getDataObservabilityMonitorRunStatus", true);
    DataObservabilityApi apiInstance = new DataObservabilityApi(defaultClient);
    // Define the arguments of the call first.
    System.out.println(apiInstance.getDataObservabilityMonitorRunStatus(runId));
  }
}
```

See the README of `com.datadoghq:datadog-api-client-core` for authentication, servers, unstable operations and retries.

## Author

support@datadoghq.com
