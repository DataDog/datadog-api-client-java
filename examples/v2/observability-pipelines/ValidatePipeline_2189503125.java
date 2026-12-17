// Validate an observability pipeline with HTTP server source client_identity inline allowlist
// returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ObservabilityPipelinesApi;
import com.datadog.api.client.v2.model.ObservabilityPipelineClientIdentity;
import com.datadog.api.client.v2.model.ObservabilityPipelineClientIdentityAllowlist;
import com.datadog.api.client.v2.model.ObservabilityPipelineClientIdentityMode;
import com.datadog.api.client.v2.model.ObservabilityPipelineClientIdentityRule;
import com.datadog.api.client.v2.model.ObservabilityPipelineClientIdentityWithInlineAllowlist;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfig;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfigDestinationItem;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfigProcessorGroup;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfigProcessorItem;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfigSourceItem;
import com.datadog.api.client.v2.model.ObservabilityPipelineDataAttributes;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatadogLogsDestination;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatadogLogsDestinationType;
import com.datadog.api.client.v2.model.ObservabilityPipelineDecoding;
import com.datadog.api.client.v2.model.ObservabilityPipelineFilterProcessor;
import com.datadog.api.client.v2.model.ObservabilityPipelineFilterProcessorType;
import com.datadog.api.client.v2.model.ObservabilityPipelineHttpServerSource;
import com.datadog.api.client.v2.model.ObservabilityPipelineHttpServerSourceAuthStrategy;
import com.datadog.api.client.v2.model.ObservabilityPipelineHttpServerSourceType;
import com.datadog.api.client.v2.model.ObservabilityPipelineMtlsServerTlsWithClientIdentity;
import com.datadog.api.client.v2.model.ObservabilityPipelineSpec;
import com.datadog.api.client.v2.model.ObservabilityPipelineSpecData;
import com.datadog.api.client.v2.model.ValidationResponse;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    ObservabilityPipelinesApi apiInstance = new ObservabilityPipelinesApi(defaultClient);

    ObservabilityPipelineSpec body =
        new ObservabilityPipelineSpec()
            .data(
                new ObservabilityPipelineSpecData()
                    .attributes(
                        new ObservabilityPipelineDataAttributes()
                            .config(
                                new ObservabilityPipelineConfig()
                                    .destinations(
                                        Collections.singletonList(
                                            new ObservabilityPipelineConfigDestinationItem(
                                                new ObservabilityPipelineDatadogLogsDestination()
                                                    .id("datadog-logs-destination")
                                                    .inputs(
                                                        Collections.singletonList(
                                                            "my-processor-group"))
                                                    .type(
                                                        ObservabilityPipelineDatadogLogsDestinationType
                                                            .DATADOG_LOGS))))
                                    .processorGroups(
                                        Collections.singletonList(
                                            new ObservabilityPipelineConfigProcessorGroup()
                                                .enabled(true)
                                                .id("my-processor-group")
                                                .include("service:my-service")
                                                .inputs(
                                                    Collections.singletonList("http-server-source"))
                                                .processors(
                                                    Collections.singletonList(
                                                        new ObservabilityPipelineConfigProcessorItem(
                                                            new ObservabilityPipelineFilterProcessor()
                                                                .enabled(true)
                                                                .id("filter-processor")
                                                                .include("status:error")
                                                                .type(
                                                                    ObservabilityPipelineFilterProcessorType
                                                                        .FILTER))))))
                                    .sources(
                                        Collections.singletonList(
                                            new ObservabilityPipelineConfigSourceItem(
                                                new ObservabilityPipelineHttpServerSource()
                                                    .id("http-server-source")
                                                    .type(
                                                        ObservabilityPipelineHttpServerSourceType
                                                            .HTTP_SERVER)
                                                    .authStrategy(
                                                        ObservabilityPipelineHttpServerSourceAuthStrategy
                                                            .NONE)
                                                    .decoding(
                                                        ObservabilityPipelineDecoding.DECODE_JSON)
                                                    .tls(
                                                        new ObservabilityPipelineMtlsServerTlsWithClientIdentity()
                                                            .crtFile("/path/to/cert.crt")
                                                            .caFile("/path/to/ca.crt")
                                                            .keyFile("/path/to/key.key")
                                                            .verifyCertificate(true)
                                                            .clientIdentity(
                                                                new ObservabilityPipelineClientIdentity(
                                                                    new ObservabilityPipelineClientIdentityWithInlineAllowlist()
                                                                        .mode(
                                                                            ObservabilityPipelineClientIdentityMode
                                                                                .ENFORCE)
                                                                        .allowlist(
                                                                            new ObservabilityPipelineClientIdentityAllowlist()
                                                                                .rules(
                                                                                    Collections
                                                                                        .singletonList(
                                                                                            new ObservabilityPipelineClientIdentityRule()
                                                                                                .name(
                                                                                                    "collectors")
                                                                                                .dnsSans(
                                                                                                    Collections
                                                                                                        .singletonList(
                                                                                                            "*.collectors.example.com"))))))))))))
                            .name("Pipeline with HTTP server client identity"))
                    .type("pipelines"));

    try {
      ValidationResponse result = apiInstance.validatePipeline(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ObservabilityPipelinesApi#validatePipeline");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
