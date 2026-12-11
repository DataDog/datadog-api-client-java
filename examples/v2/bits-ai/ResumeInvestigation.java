// Resume a Bits AI investigation returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsAiApi;
import com.datadog.api.client.v2.model.ResumeInvestigationRequest;
import com.datadog.api.client.v2.model.ResumeInvestigationRequestData;
import com.datadog.api.client.v2.model.ResumeInvestigationRequestDataAttributes;
import com.datadog.api.client.v2.model.ResumeInvestigationRequestType;
import com.datadog.api.client.v2.model.ResumeInvestigationResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.resumeInvestigation", true);
    BitsAiApi apiInstance = new BitsAiApi(defaultClient);

    ResumeInvestigationRequest body =
        new ResumeInvestigationRequest()
            .data(
                new ResumeInvestigationRequestData()
                    .attributes(
                        new ResumeInvestigationRequestDataAttributes()
                            .message("Check the deployment timeline."))
                    .type(ResumeInvestigationRequestType.RESUME_INVESTIGATION_REQUEST));

    try {
      ResumeInvestigationResponse result =
          apiInstance.resumeInvestigation("a1b2c3d4-5e6f-7a8b-9c0d-1e2f3a4b5c6d", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling BitsAiApi#resumeInvestigation");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
