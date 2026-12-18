// Create a holdout returns "Created" response
import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ExperimentsApi;
import com.datadog.api.client.v2.model.ExperimentsCreateExperimentV2RequestDataAttributesDecisionMetricsItems;
import com.datadog.api.client.v2.model.ExperimentsCreateHoldoutV2Request;
import com.datadog.api.client.v2.model.ExperimentsCreateHoldoutV2RequestData;
import com.datadog.api.client.v2.model.ExperimentsCreateHoldoutV2RequestDataAttributes;
import com.datadog.api.client.v2.model.ExperimentsCreateManagedHoldoutV2RequestAttributes;
import com.datadog.api.client.v2.model.ExperimentsHoldoutFilterType;
import com.datadog.api.client.v2.model.ExperimentsHoldoutV2DTO;
import com.datadog.api.client.v2.model.ExperimentsHoldoutV2DTODataType;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    ExperimentsApi apiInstance = new ExperimentsApi(defaultClient);

    // there is a valid "experiment_metric" in the system
    UUID EXPERIMENT_METRIC_DATA_ID = null;
    try {
      EXPERIMENT_METRIC_DATA_ID = UUID.fromString(System.getenv("EXPERIMENT_METRIC_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    // there is a valid "experiment_subject_type" in the system
    UUID EXPERIMENT_SUBJECT_TYPE_DATA_ID = null;
    try {
      EXPERIMENT_SUBJECT_TYPE_DATA_ID =
          UUID.fromString(System.getenv("EXPERIMENT_SUBJECT_TYPE_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    ExperimentsCreateHoldoutV2Request body =
        new ExperimentsCreateHoldoutV2Request()
            .data(
                new ExperimentsCreateHoldoutV2RequestData()
                    .attributes(
                        new ExperimentsCreateHoldoutV2RequestDataAttributes(
                            new ExperimentsCreateManagedHoldoutV2RequestAttributes()
                                .analysisEnd(OffsetDateTime.now().plusDays(14))
                                .analysisStart(OffsetDateTime.now().plusDays(7))
                                .decisionMetrics(
                                    Collections.singletonList(
                                        new ExperimentsCreateExperimentV2RequestDataAttributesDecisionMetricsItems()
                                            .isPrimary(true)
                                            .metricId(EXPERIMENT_METRIC_DATA_ID)))
                                .experimentInclusionEnd(OffsetDateTime.now().plusDays(7))
                                .experimentInclusionStart(OffsetDateTime.now().plusDays(1))
                                .holdoutType(ExperimentsHoldoutFilterType.SELECTIVE)
                                .usesDatadogFeatureFlags(true)
                                .name("holdout-14bb9543f523edde")
                                .subjectTypeId(EXPERIMENT_SUBJECT_TYPE_DATA_ID)
                                .trafficAllocation(0.05)))
                    .type(ExperimentsHoldoutV2DTODataType.HOLDOUTS));

    try {
      ExperimentsHoldoutV2DTO result = apiInstance.createHoldout(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ExperimentsApi#createHoldout");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
