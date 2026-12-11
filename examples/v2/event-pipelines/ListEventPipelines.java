// List event pipelines returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.EventPipelinesApi;
import com.datadog.api.client.v2.model.EventPipelinesListResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.listEventPipelines", true);
    EventPipelinesApi apiInstance = new EventPipelinesApi(defaultClient);

    try {
      EventPipelinesListResponse result = apiInstance.listEventPipelines();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EventPipelinesApi#listEventPipelines");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
