// Update the event pipeline order returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.EventPipelinesApi;
import com.datadog.api.client.v2.model.EventPipelineOrderAttributes;
import com.datadog.api.client.v2.model.EventPipelineOrderResponse;
import com.datadog.api.client.v2.model.EventPipelineOrderType;
import com.datadog.api.client.v2.model.EventPipelineOrderUpdateData;
import com.datadog.api.client.v2.model.EventPipelineOrderUpdateRequest;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateEventPipelineOrder", true);
    EventPipelinesApi apiInstance = new EventPipelinesApi(defaultClient);

    // there is a valid "event_pipeline_order" in the system
    String EVENT_PIPELINE_ORDER_ATTRIBUTES_PIPELINE_IDS_0 =
        System.getenv("EVENT_PIPELINE_ORDER_ATTRIBUTES_PIPELINE_IDS_0");

    EventPipelineOrderUpdateRequest body =
        new EventPipelineOrderUpdateRequest()
            .data(
                new EventPipelineOrderUpdateData()
                    .type(EventPipelineOrderType.EVENT_PIPELINE_ORDER)
                    .attributes(
                        new EventPipelineOrderAttributes()
                            .pipelineIds(
                                Collections.singletonList(
                                    EVENT_PIPELINE_ORDER_ATTRIBUTES_PIPELINE_IDS_0))));

    try {
      EventPipelineOrderResponse result = apiInstance.updateEventPipelineOrder(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EventPipelinesApi#updateEventPipelineOrder");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
