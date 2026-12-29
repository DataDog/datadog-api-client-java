// Steer a Bits AI investigation returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsAiApi;
import com.datadog.api.client.v2.model.SteerInvestigationRequest;
import com.datadog.api.client.v2.model.SteerInvestigationRequestData;
import com.datadog.api.client.v2.model.SteerInvestigationRequestDataAttributes;
import com.datadog.api.client.v2.model.SteerInvestigationRequestType;
import com.datadog.api.client.v2.model.SteerInvestigationResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.steerInvestigation", true);
    BitsAiApi apiInstance = new BitsAiApi(defaultClient);

    SteerInvestigationRequest body =
        new SteerInvestigationRequest()
            .data(
                new SteerInvestigationRequestData()
                    .attributes(
                        new SteerInvestigationRequestDataAttributes()
                            .message("Focus on the checkout service."))
                    .type(SteerInvestigationRequestType.STEER_INVESTIGATION_REQUEST));

    try {
      SteerInvestigationResponse result =
          apiInstance.steerInvestigation("a1b2c3d4-5e6f-7a8b-9c0d-1e2f3a4b5c6d", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling BitsAiApi#steerInvestigation");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
