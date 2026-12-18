// Attach a holdout to an experiment returns "The holdout was attached." response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ExperimentsApi;
import com.datadog.api.client.v2.model.ExperimentsAttachExperimentHoldoutV2Request;
import com.datadog.api.client.v2.model.ExperimentsAttachExperimentHoldoutV2RequestData;
import com.datadog.api.client.v2.model.ExperimentsExperimentHoldoutV2DTODataType;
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

    // there is a valid "holdout" in the system
    UUID HOLDOUT_DATA_ID = null;
    try {
      HOLDOUT_DATA_ID = UUID.fromString(System.getenv("HOLDOUT_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    ExperimentsAttachExperimentHoldoutV2Request body =
        new ExperimentsAttachExperimentHoldoutV2Request()
            .data(
                new ExperimentsAttachExperimentHoldoutV2RequestData()
                    .id(HOLDOUT_DATA_ID)
                    .type(ExperimentsExperimentHoldoutV2DTODataType.EXPERIMENT_HOLDOUTS));

    try {
      apiInstance.attachExperimentHoldout(CONFIGURED_EXPERIMENT_DATA_ID, body);
    } catch (ApiException e) {
      System.err.println("Exception when calling ExperimentsApi#attachExperimentHoldout");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
