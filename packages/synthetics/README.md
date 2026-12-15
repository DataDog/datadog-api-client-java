# Synthetic Monitoring

`com.datadoghq:datadog-api-client-synthetics`

## Description

Synthetic tests, global variables, private locations, results and DEM journeys.

Manage Digital Experience Monitoring journeys.

Synthetic tests use simulated requests and actions so you can monitor the availability and performance of systems and applications. Datadog supports the following types of synthetic tests:
- [API tests](https://docs.datadoghq.com/synthetics/api_tests/)
- [Browser tests](https://docs.datadoghq.com/synthetics/browser_tests)
- [Network Path tests](https://docs.datadoghq.com/synthetics/network_path_tests/)
- [Mobile Application tests](https://docs.datadoghq.com/synthetics/mobile_app_testing)
You can use the Datadog API to create, manage, and organize tests and test suites programmatically.
For more information, see the [Synthetic Monitoring documentation](https://docs.datadoghq.com/synthetics/).

## Installation

### Maven users

Add this dependency to your project's POM, with `VERSION` replaced by the release you use:

```xml
<dependency>
  <groupId>com.datadoghq</groupId>
  <artifactId>datadog-api-client-synthetics</artifactId>
  <version>VERSION</version>
</dependency>
```

### Gradle users

Add this dependency to your project's build file:

```groovy
implementation "com.datadoghq:datadog-api-client-synthetics:VERSION"
```

The package brings `com.datadoghq:datadog-api-client-core` with it.

## Getting Started

```java
import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.synthetics.v2.api.DemApi;

public class Example {
  public static void main(String[] args) throws ApiException {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    DemApi apiInstance = new DemApi(defaultClient);
    // Define the arguments of the call first.
    System.out.println(apiInstance.createJourney(body));
  }
}
```

See the README of `com.datadoghq:datadog-api-client-core` for authentication, servers, unstable operations and retries.

## Author

support@datadoghq.com
