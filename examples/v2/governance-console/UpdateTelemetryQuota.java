// Update a telemetry quota returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.GovernanceConsoleApi;
import com.datadog.api.client.v2.model.TelemetryQuotaNotificationThreshold;
import com.datadog.api.client.v2.model.TelemetryQuotaResponse;
import com.datadog.api.client.v2.model.TelemetryQuotaType;
import com.datadog.api.client.v2.model.TelemetryQuotaUpdateAttributes;
import com.datadog.api.client.v2.model.TelemetryQuotaUpdateData;
import com.datadog.api.client.v2.model.TelemetryQuotaUpdateRequest;
import java.util.Collections;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateTelemetryQuota", true);
    GovernanceConsoleApi apiInstance = new GovernanceConsoleApi(defaultClient);

    // there is a valid "telemetry_quota" in the system
    UUID TELEMETRY_QUOTA_DATA_ID = null;
    try {
      TELEMETRY_QUOTA_DATA_ID = UUID.fromString(System.getenv("TELEMETRY_QUOTA_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    TelemetryQuotaUpdateRequest body =
        new TelemetryQuotaUpdateRequest()
            .data(
                new TelemetryQuotaUpdateData()
                    .id(TELEMETRY_QUOTA_DATA_ID)
                    .type(TelemetryQuotaType.TELEMETRY_QUOTA)
                    .attributes(
                        new TelemetryQuotaUpdateAttributes()
                            .name("Example-Governance-Console-updated")
                            .limit(999999999999L)
                            .notificationThresholds(
                                Collections.singletonList(
                                    new TelemetryQuotaNotificationThreshold()
                                        .threshold(75)
                                        .targets(
                                            Collections.singletonList("@test@example.com"))))));

    try {
      TelemetryQuotaResponse result =
          apiInstance.updateTelemetryQuota(TELEMETRY_QUOTA_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling GovernanceConsoleApi#updateTelemetryQuota");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
