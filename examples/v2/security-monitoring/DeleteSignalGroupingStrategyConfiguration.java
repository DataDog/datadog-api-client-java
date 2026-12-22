// Reset a signal grouping strategy configuration returns "No Content" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.SecurityMonitoringApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.deleteSignalGroupingStrategyConfiguration", true);
    SecurityMonitoringApi apiInstance = new SecurityMonitoringApi(defaultClient);

    // there is a valid "signal_grouping_strategy_configuration" in the system
    Long SIGNAL_GROUPING_STRATEGY_CONFIGURATION_DATA_ATTRIBUTES_VERSION =
        Long.parseLong(
            System.getenv("SIGNAL_GROUPING_STRATEGY_CONFIGURATION_DATA_ATTRIBUTES_VERSION"));

    try {
      apiInstance.deleteSignalGroupingStrategyConfiguration(
          "repeated_detection", SIGNAL_GROUPING_STRATEGY_CONFIGURATION_DATA_ATTRIBUTES_VERSION);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling SecurityMonitoringApi#deleteSignalGroupingStrategyConfiguration");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
