// Get the Error Tracking ingestion summary returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ErrorTrackingApi;
import com.datadog.api.client.v2.model.ErrorTrackingIngestionSummaryResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.getErrorTrackingIngestionSummary", true);
    ErrorTrackingApi apiInstance = new ErrorTrackingApi(defaultClient);

    try {
      ErrorTrackingIngestionSummaryResponse result =
          apiInstance.getErrorTrackingIngestionSummary(1636625471000L, 1636629071000L);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling ErrorTrackingApi#getErrorTrackingIngestionSummary");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
