// Update an event pipeline returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.EventPipelinesApi;
import com.datadog.api.client.v2.model.EventPipelineFilter;
import com.datadog.api.client.v2.model.EventPipelineProcessor;
import com.datadog.api.client.v2.model.EventPipelineResponse;
import com.datadog.api.client.v2.model.EventPipelineStatusRemapper;
import com.datadog.api.client.v2.model.EventPipelineStatusRemapperType;
import com.datadog.api.client.v2.model.EventPipelineType;
import com.datadog.api.client.v2.model.EventPipelineUpdateAttributes;
import com.datadog.api.client.v2.model.EventPipelineUpdateData;
import com.datadog.api.client.v2.model.EventPipelineUpdateRequest;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateEventPipeline", true);
    EventPipelinesApi apiInstance = new EventPipelinesApi(defaultClient);

    // there is a valid "event_pipeline" in the system
    String EVENT_PIPELINE_DATA_ID = System.getenv("EVENT_PIPELINE_DATA_ID");

    EventPipelineUpdateRequest body =
        new EventPipelineUpdateRequest()
            .data(
                new EventPipelineUpdateData()
                    .id(EVENT_PIPELINE_DATA_ID)
                    .type(EventPipelineType.EVENT_PIPELINE)
                    .attributes(
                        new EventPipelineUpdateAttributes()
                            .name("Example-Event-Pipeline-updated")
                            .isEnabled(false)
                            .filter(
                                new EventPipelineFilter().query("source:datadog-api-client-test"))
                            .processors(
                                Collections.singletonList(
                                    new EventPipelineProcessor(
                                        new EventPipelineStatusRemapper()
                                            .type(EventPipelineStatusRemapperType.STATUS_REMAPPER)
                                            .name("Remap status")
                                            .isEnabled(true)
                                            .sources(Collections.singletonList("state")))))));

    try {
      EventPipelineResponse result = apiInstance.updateEventPipeline(EVENT_PIPELINE_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EventPipelinesApi#updateEventPipeline");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
