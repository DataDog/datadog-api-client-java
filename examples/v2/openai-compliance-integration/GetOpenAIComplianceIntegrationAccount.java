// Get an OpenAI Compliance integration account returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.OpenAiComplianceIntegrationApi;
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationAccountResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.getOpenAIComplianceIntegrationAccount", true);
    OpenAiComplianceIntegrationApi apiInstance = new OpenAiComplianceIntegrationApi(defaultClient);

    try {
      OpenAIComplianceIntegrationAccountResponse result =
          apiInstance.getOpenAIComplianceIntegrationAccount("account_id");
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling"
              + " OpenAiComplianceIntegrationApi#getOpenAIComplianceIntegrationAccount");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
