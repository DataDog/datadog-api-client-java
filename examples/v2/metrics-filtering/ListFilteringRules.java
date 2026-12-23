// List filtering rules returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.MetricsFilteringApi;
import com.datadog.api.client.v2.model.MetricFilteringRuleListResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.listFilteringRules", true);
    MetricsFilteringApi apiInstance = new MetricsFilteringApi(defaultClient);

    try {
      MetricFilteringRuleListResponse result = apiInstance.listFilteringRules();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricsFilteringApi#listFilteringRules");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
