// List Agent filtering entries returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.MetricsFilteringApi;
import com.datadog.api.client.v2.model.MetricAgentFilteringEntryListResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.listAgentFilteringEntries", true);
    MetricsFilteringApi apiInstance = new MetricsFilteringApi(defaultClient);

    try {
      MetricAgentFilteringEntryListResponse result = apiInstance.listAgentFilteringEntries();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricsFilteringApi#listAgentFilteringEntries");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
