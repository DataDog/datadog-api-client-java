// Update a signal grouping strategy configuration returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.SecurityMonitoringApi;
import com.datadog.api.client.v2.model.SignalGroupingStrategiesConfigurationType;
import com.datadog.api.client.v2.model.SignalGroupingStrategyConfigurationResponse;
import com.datadog.api.client.v2.model.SignalGroupingStrategyConfigurationUpdateAttributes;
import com.datadog.api.client.v2.model.SignalGroupingStrategyConfigurationUpdateData;
import com.datadog.api.client.v2.model.SignalGroupingStrategyConfigurationUpdateRequest;
import java.util.Map;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateSignalGroupingStrategyConfiguration", true);
    SecurityMonitoringApi apiInstance = new SecurityMonitoringApi(defaultClient);

    SignalGroupingStrategyConfigurationUpdateRequest body =
        new SignalGroupingStrategyConfigurationUpdateRequest()
            .data(
                new SignalGroupingStrategyConfigurationUpdateData()
                    .id("repeated_detection")
                    .type(
                        SignalGroupingStrategiesConfigurationType
                            .SIGNAL_GROUPING_STRATEGIES_CONFIGURATION)
                    .attributes(
                        new SignalGroupingStrategyConfigurationUpdateAttributes()
                            .values(Map.ofEntries(Map.entry("lookback", "86400")))));

    try {
      SignalGroupingStrategyConfigurationResponse result =
          apiInstance.updateSignalGroupingStrategyConfiguration("repeated_detection", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling SecurityMonitoringApi#updateSignalGroupingStrategyConfiguration");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
