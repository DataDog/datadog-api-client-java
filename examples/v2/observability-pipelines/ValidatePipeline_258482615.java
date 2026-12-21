// Validate an observability pipeline with database source mssql engine returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ObservabilityPipelinesApi;
import com.datadog.api.client.v2.model.ObservabilityPipelineAzureDataExplorerDestinationAuthManagedIdentity;
import com.datadog.api.client.v2.model.ObservabilityPipelineAzureDataExplorerDestinationAuthManagedIdentityKind;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfig;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfigDestinationItem;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfigProcessorGroup;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfigProcessorItem;
import com.datadog.api.client.v2.model.ObservabilityPipelineConfigSourceItem;
import com.datadog.api.client.v2.model.ObservabilityPipelineDataAttributes;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatabaseSource;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatabaseSourceEngine;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatabaseSourceEngineAuth;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatabaseSourceEngineAuthCredential;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatabaseSourceEngineAuthStrategy;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatabaseSourceEngineType;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatabaseSourceQuery;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatabaseSourceQueryExecution;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatabaseSourceQueryExecutionMode;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatabaseSourceType;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatadogLogsDestination;
import com.datadog.api.client.v2.model.ObservabilityPipelineDatadogLogsDestinationType;
import com.datadog.api.client.v2.model.ObservabilityPipelineFilterProcessor;
import com.datadog.api.client.v2.model.ObservabilityPipelineFilterProcessorType;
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
                                                    Collections.singletonList("database-source"))
                                                .processors(
                                                    Collections.singletonList(
                                                        new ObservabilityPipelineConfigProcessorItem(
                                                            new ObservabilityPipelineFilterProcessor()
                                                                .enabled(true)
                                                                .id("filter-processor")
                                                                .include("service:my-service")
                                                                .type(
                                                                    ObservabilityPipelineFilterProcessorType
                                                                        .FILTER))))))
                                    .sources(
                                        Collections.singletonList(
                                            new ObservabilityPipelineConfigSourceItem(
                                                new ObservabilityPipelineDatabaseSource()
                                                    .id("database-source")
                                                    .type(
                                                        ObservabilityPipelineDatabaseSourceType
                                                            .DATABASE)
                                                    .engine(
                                                        new ObservabilityPipelineDatabaseSourceEngine()
                                                            .type(
                                                                ObservabilityPipelineDatabaseSourceEngineType
                                                                    .MSSQL)
                                                            .connectionStringKey(
                                                                "SOURCE_DATABASE_CONNECTION_STRING")
                                                            .auth(
                                                                new ObservabilityPipelineDatabaseSourceEngineAuth()
                                                                    .strategy(
                                                                        ObservabilityPipelineDatabaseSourceEngineAuthStrategy
                                                                            .ENTRA_ID)
                                                                    .credential(
                                                                        new ObservabilityPipelineDatabaseSourceEngineAuthCredential(
                                                                            new ObservabilityPipelineAzureDataExplorerDestinationAuthManagedIdentity()
                                                                                .azureCredentialKind(
                                                                                    ObservabilityPipelineAzureDataExplorerDestinationAuthManagedIdentityKind
                                                                                        .MANAGED_IDENTITY)))))
                                                    .queries(
                                                        Collections.singletonList(
                                                            new ObservabilityPipelineDatabaseSourceQuery()
                                                                .name("recent-orders")
                                                                .filePath(
                                                                    "queries/recent_orders.sql")
                                                                .execution(
                                                                    new ObservabilityPipelineDatabaseSourceQueryExecution()
                                                                        .mode(
                                                                            ObservabilityPipelineDatabaseSourceQueryExecutionMode
                                                                                .BATCH))
                                                                .schedule("0 2 * * *")))))))
                            .name("Pipeline with Database Source MSSQL"))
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
