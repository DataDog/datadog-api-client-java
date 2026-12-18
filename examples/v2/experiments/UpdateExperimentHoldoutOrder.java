// Update experiment holdout evaluation order returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ExperimentsApi;
import com.datadog.api.client.v2.model.ExperimentsExperimentHoldoutOrderV2DTODataType;
import com.datadog.api.client.v2.model.ExperimentsExperimentHoldoutV2DTOArray;
import com.datadog.api.client.v2.model.ExperimentsUpdateExperimentHoldoutOrderV2Request;
import com.datadog.api.client.v2.model.ExperimentsUpdateExperimentHoldoutOrderV2RequestData;
import com.datadog.api.client.v2.model.ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes;
import java.util.Collections;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    ExperimentsApi apiInstance = new ExperimentsApi(defaultClient);

    // there is a valid "configured_experiment" in the system
    UUID CONFIGURED_EXPERIMENT_DATA_ID = null;
    try {
      CONFIGURED_EXPERIMENT_DATA_ID =
          UUID.fromString(System.getenv("CONFIGURED_EXPERIMENT_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    // there is a valid "holdout_with_experiment" in the system
    UUID HOLDOUT_WITH_EXPERIMENT_DATA_ID = null;
    try {
      HOLDOUT_WITH_EXPERIMENT_DATA_ID =
          UUID.fromString(System.getenv("HOLDOUT_WITH_EXPERIMENT_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    ExperimentsUpdateExperimentHoldoutOrderV2Request body =
        new ExperimentsUpdateExperimentHoldoutOrderV2Request()
            .data(
                new ExperimentsUpdateExperimentHoldoutOrderV2RequestData()
                    .attributes(
                        new ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes()
                            .holdoutIds(Collections.singletonList(HOLDOUT_WITH_EXPERIMENT_DATA_ID)))
                    .type(
                        ExperimentsExperimentHoldoutOrderV2DTODataType.EXPERIMENT_HOLDOUT_ORDERS));

    try {
      ExperimentsExperimentHoldoutV2DTOArray result =
          apiInstance.updateExperimentHoldoutOrder(CONFIGURED_EXPERIMENT_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ExperimentsApi#updateExperimentHoldoutOrder");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
