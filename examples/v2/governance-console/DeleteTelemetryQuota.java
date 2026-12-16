// Delete a telemetry quota returns "No Content" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.GovernanceConsoleApi;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.deleteTelemetryQuota", true);
    GovernanceConsoleApi apiInstance = new GovernanceConsoleApi(defaultClient);

    // there is a valid "telemetry_quota" in the system
    UUID TELEMETRY_QUOTA_DATA_ID = null;
    try {
      TELEMETRY_QUOTA_DATA_ID = UUID.fromString(System.getenv("TELEMETRY_QUOTA_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    try {
      apiInstance.deleteTelemetryQuota(TELEMETRY_QUOTA_DATA_ID);
    } catch (ApiException e) {
      System.err.println("Exception when calling GovernanceConsoleApi#deleteTelemetryQuota");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
