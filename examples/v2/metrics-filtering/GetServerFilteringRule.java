// Get a Server filtering rule returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.MetricsFilteringApi;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.getServerFilteringRule", true);
    MetricsFilteringApi apiInstance = new MetricsFilteringApi(defaultClient);

    try {
      MetricServerFilteringRuleResponse result =
          apiInstance.getServerFilteringRule("550e8400-e29b-41d4-a716-446655440000");
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricsFilteringApi#getServerFilteringRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
