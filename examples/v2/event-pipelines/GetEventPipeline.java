// Get an event pipeline returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.EventPipelinesApi;
import com.datadog.api.client.v2.model.EventPipelineResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.getEventPipeline", true);
    EventPipelinesApi apiInstance = new EventPipelinesApi(defaultClient);

    // there is a valid "event_pipeline" in the system
    String EVENT_PIPELINE_DATA_ID = System.getenv("EVENT_PIPELINE_DATA_ID");

    try {
      EventPipelineResponse result = apiInstance.getEventPipeline(EVENT_PIPELINE_DATA_ID);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EventPipelinesApi#getEventPipeline");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
