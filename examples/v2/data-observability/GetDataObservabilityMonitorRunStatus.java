// Get data observability monitor run status returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.DataObservabilityApi;
import com.datadog.api.client.v2.model.GetDataObservabilityMonitorRunStatusResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.getDataObservabilityMonitorRunStatus", true);
    DataObservabilityApi apiInstance = new DataObservabilityApi(defaultClient);

    try {
      GetDataObservabilityMonitorRunStatusResponse result =
          apiInstance.getDataObservabilityMonitorRunStatus("abc123def456");
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling DataObservabilityApi#getDataObservabilityMonitorRunStatus");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
