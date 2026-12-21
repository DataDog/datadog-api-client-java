// Validate an observability pipeline with Archive Search destinations returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ObservabilityPipelinesApi;
import com.datadog.api.client.v2.model.AzureStorageDestination;
import com.datadog.api.client.v2.model.AzureStorageDestinationArchiveSearch;
import com.datadog.api.client.v2.model.AzureStorageDestinationType;
import com.datadog.api.client.v2.model.ObservabilityPipelineAmazonS3Destination;
import com.datadog.api.client.v2.model.ObservabilityPipelineAmazonS3DestinationArchiveSearch;
import com.datadog.api.client.v2.model.ObservabilityPipelineAmazonS3DestinationStorageClass;
import com.datadog.api.client.v2.model.ObservabilityPipelineAmazonS3DestinationType;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfig;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfigDestinationItem;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfigPipelineType;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfigSourceItem;
import com.datadog.api.client.v2.model.ObservabilityPipelineDataAttributes;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatadogAgentSource;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatadogAgentSourceType;
import com.datadog.api.client.v2.model.ObservabilityPipelineGoogleCloudStorageDestination;
import com.datadog.api.client.v2.model.ObservabilityPipelineGoogleCloudStorageDestinationArchiveSearch;
import com.datadog.api.client.v2.model.ObservabilityPipelineGoogleCloudStorageDestinationStorageClass;
import com.datadog.api.client.v2.model.ObservabilityPipelineGoogleCloudStorageDestinationType;
import com.datadog.api.client.v2.model.ObservabilityPipelineSpec;
import com.datadog.api.client.v2.model.ObservabilityPipelineSpecData;
import com.datadog.api.client.v2.model.ValidationResponse;
import java.util.Arrays;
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
                    .type("pipelines")
                    .attributes(
                        new ObservabilityPipelineDataAttributes()
                            .name("Pipeline with Archive Search destinations")
                            .config(
                                new ObservabilityPipelineConfig()
                                    .pipelineType(ObservabilityPipelineConfigPipelineType.LOGS)
                                    .sources(
                                        Collections.singletonList(
                                            new ObservabilityPipelineConfigSourceItem(
                                                new ObservabilityPipelineDatadogAgentSource()
                                                    .id("logs-source")
                                                    .type(
                                                        ObservabilityPipelineDatadogAgentSourceType
                                                            .DATADOG_AGENT))))
                                    .destinations(
                                        Arrays.asList(
                                            new ObservabilityPipelineConfigDestinationItem(
                                                new ObservabilityPipelineAmazonS3Destination()
                                                    .id("amazon_s3-archive")
                                                    .inputs(
                                                        Collections.singletonList("logs-source"))
                                                    .type(
                                                        ObservabilityPipelineAmazonS3DestinationType
                                                            .AMAZON_S3)
                                                    .archiveSearch(
                                                        new ObservabilityPipelineAmazonS3DestinationArchiveSearch()
                                                            .enabled(false)
                                                            .accountId("123456789012")
                                                            .roleName("")
                                                            .reconciledArchiveRecordId(
                                                                "test-archive-s3"))
                                                    .bucket("test-archive")
                                                    .region("us-east-1")
                                                    .storageClass(
                                                        ObservabilityPipelineAmazonS3DestinationStorageClass
                                                            .STANDARD)
                                                    .keyPrefix("logs/")),
                                            new ObservabilityPipelineConfigDestinationItem(
                                                new ObservabilityPipelineGoogleCloudStorageDestination()
                                                    .id("google_cloud_storage-archive")
                                                    .inputs(
                                                        Collections.singletonList("logs-source"))
                                                    .type(
                                                        ObservabilityPipelineGoogleCloudStorageDestinationType
                                                            .GOOGLE_CLOUD_STORAGE)
                                                    .archiveSearch(
                                                        new ObservabilityPipelineGoogleCloudStorageDestinationArchiveSearch()
                                                            .clientEmail("test-archive@example.com")
                                                            .projectId(null))
                                                    .bucket("test-archive")
                                                    .storageClass(
                                                        ObservabilityPipelineGoogleCloudStorageDestinationStorageClass
                                                            .STANDARD)),
                                            new ObservabilityPipelineConfigDestinationItem(
                                                new AzureStorageDestination()
                                                    .id("azure_storage-archive")
                                                    .inputs(
                                                        Collections.singletonList("logs-source"))
                                                    .type(AzureStorageDestinationType.AZURE_STORAGE)
                                                    .archiveSearch(
                                                        new AzureStorageDestinationArchiveSearch()
                                                            .enabled(true)
                                                            .tenantId("test-tenant")
                                                            .clientId("test-client")
                                                            .storageAccount("teststorage"))
                                                    .containerName("test-archive")))))));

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
