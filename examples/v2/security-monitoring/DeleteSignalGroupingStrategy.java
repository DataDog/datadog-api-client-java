// Delete a user-defined signal grouping strategy returns "No Content" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.SecurityMonitoringApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.deleteSignalGroupingStrategy", true);
    SecurityMonitoringApi apiInstance = new SecurityMonitoringApi(defaultClient);

    // there is a valid "signal_grouping_strategy" in the system
    Long SIGNAL_GROUPING_STRATEGY_DATA_ATTRIBUTES_VERSION =
        Long.parseLong(System.getenv("SIGNAL_GROUPING_STRATEGY_DATA_ATTRIBUTES_VERSION"));
    String SIGNAL_GROUPING_STRATEGY_DATA_ID = System.getenv("SIGNAL_GROUPING_STRATEGY_DATA_ID");

    try {
      apiInstance.deleteSignalGroupingStrategy(
          SIGNAL_GROUPING_STRATEGY_DATA_ID, SIGNAL_GROUPING_STRATEGY_DATA_ATTRIBUTES_VERSION);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling SecurityMonitoringApi#deleteSignalGroupingStrategy");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
