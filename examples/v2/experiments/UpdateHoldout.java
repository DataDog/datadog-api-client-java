// Update a holdout returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ExperimentsApi;
import com.datadog.api.client.v2.model.ExperimentsHoldoutV2DTODataType;
import com.datadog.api.client.v2.model.ExperimentsHoldoutV2MutationResponse;
import com.datadog.api.client.v2.model.ExperimentsUpdateHoldoutV2Request;
import com.datadog.api.client.v2.model.ExperimentsUpdateHoldoutV2RequestData;
import com.datadog.api.client.v2.model.ExperimentsUpdateHoldoutV2RequestDataAttributes;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    ExperimentsApi apiInstance = new ExperimentsApi(defaultClient);

    // there is a valid "holdout" in the system
    UUID HOLDOUT_DATA_ID = null;
    try {
      HOLDOUT_DATA_ID = UUID.fromString(System.getenv("HOLDOUT_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    ExperimentsUpdateHoldoutV2Request body =
        new ExperimentsUpdateHoldoutV2Request()
            .data(
                new ExperimentsUpdateHoldoutV2RequestData()
                    .attributes(
                        new ExperimentsUpdateHoldoutV2RequestDataAttributes()
                            .name("holdout-14bb9543f523edde-updated"))
                    .id(HOLDOUT_DATA_ID)
                    .type(ExperimentsHoldoutV2DTODataType.HOLDOUTS));

    try {
      ExperimentsHoldoutV2MutationResponse result =
          apiInstance.updateHoldout(HOLDOUT_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ExperimentsApi#updateHoldout");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
