# Session Replay

`com.datadoghq:datadog-api-client-session-replay`

## Description

Replay sessions, playlists, heatmaps and viewership.

Manage heatmap snapshots for RUM replay sessions. Create, update, delete, and retrieve snapshots to visualize user interactions on specific views.

Create and manage playlists of RUM replay sessions. Organize, categorize, and share collections of replay sessions for analysis and collaboration.

Retrieve segments for RUM replay sessions.
Access session replay data stored in event platform or blob storage.

Track and manage RUM replay session viewership. Monitor who watches replay sessions and maintain watch history for audit and analytics purposes.

## Installation

### Maven users

Add this dependency to your project's POM, with `VERSION` replaced by the release you use:

```xml
<dependency>
  <groupId>com.datadoghq</groupId>
  <artifactId>datadog-api-client-session-replay</artifactId>
  <version>VERSION</version>
</dependency>
```

### Gradle users

Add this dependency to your project's build file:

```groovy
implementation "com.datadoghq:datadog-api-client-session-replay:VERSION"
```

The package brings `com.datadoghq:datadog-api-client-core` with it.

## Getting Started

```java
import com.datadog.api.client.core.ApiClient;
import com.datadog.api.client.core.ApiException;
import com.datadog.api.client.sessionreplay.v2.api.RumReplayHeatmapsApi;

public class Example {
  public static void main(String[] args) throws ApiException {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    RumReplayHeatmapsApi apiInstance = new RumReplayHeatmapsApi(defaultClient);
    // Define the arguments of the call first.
    System.out.println(apiInstance.listReplayHeatmapSnapshots(filterViewName));
  }
}
```

See the README of `com.datadoghq:datadog-api-client-core` for authentication, servers, unstable operations and retries.

## Author

support@datadoghq.com
