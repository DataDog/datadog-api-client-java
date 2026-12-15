// Get an Azure OpenAI integration account returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.AzureOpenAiIntegrationApi;
import com.datadog.api.client.v2.model.AzureOpenAIIntegrationAccountResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.getAzureOpenAIIntegrationAccount", true);
    AzureOpenAiIntegrationApi apiInstance = new AzureOpenAiIntegrationApi(defaultClient);

    try {
      AzureOpenAIIntegrationAccountResponse result =
          apiInstance.getAzureOpenAIIntegrationAccount("account_id");
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling AzureOpenAiIntegrationApi#getAzureOpenAIIntegrationAccount");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
