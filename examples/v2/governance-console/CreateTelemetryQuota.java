// Create a telemetry quota returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.GovernanceConsoleApi;
import com.datadog.api.client.v2.model.TelemetryQuotaCreateAttributes;
import com.datadog.api.client.v2.model.TelemetryQuotaCreateData;
import com.datadog.api.client.v2.model.TelemetryQuotaCreateRequest;
import com.datadog.api.client.v2.model.TelemetryQuotaGranularity;
import com.datadog.api.client.v2.model.TelemetryQuotaNotificationThreshold;
import com.datadog.api.client.v2.model.TelemetryQuotaOrigin;
import com.datadog.api.client.v2.model.TelemetryQuotaResponse;
import com.datadog.api.client.v2.model.TelemetryQuotaType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createTelemetryQuota", true);
    GovernanceConsoleApi apiInstance = new GovernanceConsoleApi(defaultClient);

    TelemetryQuotaCreateRequest body =
        new TelemetryQuotaCreateRequest()
            .data(
                new TelemetryQuotaCreateData()
                    .type(TelemetryQuotaType.TELEMETRY_QUOTA)
                    .attributes(
                        new TelemetryQuotaCreateAttributes()
                            .origin(TelemetryQuotaOrigin.SPANS)
                            .name("Example-Governance-Console")
                            .limit(1000000000000L)
                            .granularity(TelemetryQuotaGranularity.MONTHLY)
                            .enabled(false)
                            .notificationThresholds(
                                Collections.singletonList(
                                    new TelemetryQuotaNotificationThreshold()
                                        .threshold(90)
                                        .targets(
                                            Collections.singletonList("@test@example.com"))))));

    try {
      TelemetryQuotaResponse result = apiInstance.createTelemetryQuota(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling GovernanceConsoleApi#createTelemetryQuota");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
