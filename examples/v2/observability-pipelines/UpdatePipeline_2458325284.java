// Update a pipeline preserves opaque UI metadata

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ObservabilityPipelinesApi;
import com.datadog.api.client.v2.model.ObservabilityPipeline;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfig;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfigDestinationItem;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfigProcessorGroup;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfigProcessorItem;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfigSourceItem;
import com.datadog.api.client.v2.model.ObservabilityPipelineData;
import com.datadog.api.client.v2.model.ObservabilityPipelineDataAttributes;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatadogAgentSource;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatadogAgentSourceType;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatadogLogsDestination;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatadogLogsDestinationType;
import com.datadog.api.client.v2.model.ObservabilityPipelineFilterProcessor;
import com.datadog.api.client.v2.model.ObservabilityPipelineFilterProcessorType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    ObservabilityPipelinesApi apiInstance = new ObservabilityPipelinesApi(defaultClient);

    // there is a valid "pipeline_with_ui_metadata" in the system
    String PIPELINE_WITH_UI_METADATA_DATA_ATTRIBUTES_CONFIG_UI_METADATA =
        System.getenv("PIPELINE_WITH_UI_METADATA_DATA_ATTRIBUTES_CONFIG_UI_METADATA");
    String PIPELINE_WITH_UI_METADATA_DATA_ID = System.getenv("PIPELINE_WITH_UI_METADATA_DATA_ID");

    ObservabilityPipeline body =
        new ObservabilityPipeline()
            .data(
                new ObservabilityPipelineData()
                    .id(PIPELINE_WITH_UI_METADATA_DATA_ID)
                    .type("pipelines")
                    .attributes(
                        new ObservabilityPipelineDataAttributes()
                            .name("Updated UI metadata Example-Observability-Pipeline")
                            .config(
                                new ObservabilityPipelineConfig()
                                    .sources(
                                        Collections.singletonList(
                                            new ObservabilityPipelineConfigSourceItem(
                                                new ObservabilityPipelineDatadogAgentSource()
                                                    .id("source-1")
                                                    .type(
                                                        ObservabilityPipelineDatadogAgentSourceType
                                                            .DATADOG_AGENT))))
                                    .processorGroups(
                                        Collections.singletonList(
                                            new ObservabilityPipelineConfigProcessorGroup()
                                                .id("group-1")
                                                .inputs(Collections.singletonList("source-1"))
                                                .enabled(true)
                                                .include("*")
                                                .processors(
                                                    Collections.singletonList(
                                                        new ObservabilityPipelineConfigProcessorItem(
                                                            new ObservabilityPipelineFilterProcessor()
                                                                .id("filter-1")
                                                                .type(
                                                                    ObservabilityPipelineFilterProcessorType
                                                                        .FILTER)
                                                                .include("*")
                                                                .enabled(true))))))
                                    .destinations(
                                        Collections.singletonList(
                                            new ObservabilityPipelineConfigDestinationItem(
                                                new ObservabilityPipelineDatadogLogsDestination()
                                                    .id("destination-1")
                                                    .type(
                                                        ObservabilityPipelineDatadogLogsDestinationType
                                                            .DATADOG_LOGS)
                                                    .inputs(Collections.singletonList("group-1")))))
                                    .uiMetadata(
                                        PIPELINE_WITH_UI_METADATA_DATA_ATTRIBUTES_CONFIG_UI_METADATA))));

    try {
      ObservabilityPipeline result =
          apiInstance.updatePipeline(PIPELINE_WITH_UI_METADATA_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ObservabilityPipelinesApi#updatePipeline");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
