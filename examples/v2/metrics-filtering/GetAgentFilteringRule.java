// Get an Agent filtering rule returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.MetricsFilteringApi;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.getAgentFilteringRule", true);
    MetricsFilteringApi apiInstance = new MetricsFilteringApi(defaultClient);

    try {
      MetricAgentFilteringRuleResponse result = apiInstance.getAgentFilteringRule("abc");
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricsFilteringApi#getAgentFilteringRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
