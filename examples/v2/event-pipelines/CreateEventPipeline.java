// Create an event pipeline returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.EventPipelinesApi;
import com.datadog.api.client.v2.model.EventPipelineCreateAttributes;
import com.datadog.api.client.v2.model.EventPipelineCreateData;
import com.datadog.api.client.v2.model.EventPipelineCreateRequest;
import com.datadog.api.client.v2.model.EventPipelineFilter;
import com.datadog.api.client.v2.model.EventPipelineProcessor;
import com.datadog.api.client.v2.model.EventPipelineResponse;
import com.datadog.api.client.v2.model.EventPipelineStatusRemapper;
import com.datadog.api.client.v2.model.EventPipelineStatusRemapperType;
import com.datadog.api.client.v2.model.EventPipelineType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createEventPipeline", true);
    EventPipelinesApi apiInstance = new EventPipelinesApi(defaultClient);

    EventPipelineCreateRequest body =
        new EventPipelineCreateRequest()
            .data(
                new EventPipelineCreateData()
                    .type(EventPipelineType.EVENT_PIPELINE)
                    .attributes(
                        new EventPipelineCreateAttributes()
                            .name("Example-Event-Pipeline")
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
      EventPipelineResponse result = apiInstance.createEventPipeline(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling EventPipelinesApi#createEventPipeline");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
