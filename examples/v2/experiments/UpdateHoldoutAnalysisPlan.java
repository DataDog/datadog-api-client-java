// Update holdout analysis plan returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ExperimentsApi;
import com.datadog.api.client.v2.model.ExperimentsAnalysisPlanWriteV2RequestDataType;
import com.datadog.api.client.v2.model.ExperimentsHoldoutAnalysisPlanV2Attributes;
import com.datadog.api.client.v2.model.ExperimentsHoldoutAnalysisPlanV2MutationResponse;
import com.datadog.api.client.v2.model.ExperimentsHoldoutAnalysisPlanV2Request;
import com.datadog.api.client.v2.model.ExperimentsHoldoutAnalysisPlanV2RequestData;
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

    ExperimentsHoldoutAnalysisPlanV2Request body =
        new ExperimentsHoldoutAnalysisPlanV2Request()
            .data(
                new ExperimentsHoldoutAnalysisPlanV2RequestData()
                    .attributes(
                        new ExperimentsHoldoutAnalysisPlanV2Attributes()
                            .confidenceLevel(0.9)
                            .isCupedEnabled(true))
                    .id(HOLDOUT_DATA_ID)
                    .type(ExperimentsAnalysisPlanWriteV2RequestDataType.ANALYSIS_PLANS));

    try {
      ExperimentsHoldoutAnalysisPlanV2MutationResponse result =
          apiInstance.updateHoldoutAnalysisPlan(HOLDOUT_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ExperimentsApi#updateHoldoutAnalysisPlan");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
