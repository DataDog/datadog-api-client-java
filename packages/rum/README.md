# Real User Monitoring

`com.datadoghq:datadog-api-client-rum`

## Description

RUM applications, configuration, metrics, retention filters, operations, Managed Archive configurations and archived session recovery.

Manage your Real User Monitoring (RUM) applications, and search or aggregate your RUM events over HTTP. See the [RUM & Session Replay page](https://docs.datadoghq.com/real_user_monitoring/) for more information.

Manage the [Real User Monitoring (RUM)](https://docs.datadoghq.com/real_user_monitoring/)
configuration for your organization.

Get insights into the performance of your Real User Monitoring (RUM) applications over HTTP. See the [RUM &
Session Replay page](https://docs.datadoghq.com/real_user_monitoring/) for more information.

Configure Managed Archives for RUM applications. Your organization must have Managed Archives enabled.

Requires `rum_rehydration_filter_read` to list or get configurations, or `rum_rehydration_filter_write` to create, update, or delete them.

Manage configuration of [RUM-based metrics](https://app.datadoghq.com/rum/generate-metrics) for your organization.

Manage [RUM Operations](https://docs.datadoghq.com/real_user_monitoring/operations_monitoring/), business
transactions detected from RUM events through a configurable journey, and their links
to journeys. See the [RUM & Session Replay page](https://docs.datadoghq.com/real_user_monitoring/)
for more information.

Search archived RUM sessions and recover individual sessions or query-based batches. Your organization must have Managed Archives enabled. Creating, counting, listing, and canceling batches also require batch recovery enablement.

Requires `rum_rehydration_filter_read` for search and request details, or `rum_rehydration_index` to create, estimate recoverable sessions, list batches, or cancel recovery requests.

Manage [RUM SDK configurations](https://docs.datadoghq.com/real_user_monitoring/) delivered to RUM applications via Remote Configuration.

Manage retention filters through [Manage Applications](https://app.datadoghq.com/rum/list) of RUM for your organization.

Manage RUM retention quota configurations for your organization's RUM applications.

Manage teams ownership mappings between RUM views and the teams that own them.
See <https://docs.datadoghq.com/real_user_monitoring/ownership_of_views/>.

## Installation

### Maven users

Add this dependency to your project's POM, with `VERSION` replaced by the release you use:

```xml
<dependency>
  <groupId>com.datadoghq</groupId>
  <artifactId>datadog-api-client-rum</artifactId>
  <version>VERSION</version>
</dependency>
```

### Gradle users

Add this dependency to your project's build file:

```groovy
implementation "com.datadoghq:datadog-api-client-rum:VERSION"
```

The package brings `com.datadoghq:datadog-api-client-core` with it.

## Getting Started

```java
import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.rum.v2.api.RumApi;

public class Example {
  public static void main(String[] args) throws ApiException {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    RumApi apiInstance = new RumApi(defaultClient);
    // Define the arguments of the call first.
    System.out.println(apiInstance.aggregateRUMEvents(body));
  }
}
```

See the README of `com.datadoghq:datadog-api-client-core` for authentication, servers, unstable operations and retries.

## Author

support@datadoghq.com
