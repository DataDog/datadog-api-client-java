// Create an Azure OpenAI integration account returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.AzureOpenAiIntegrationApi;
import com.datadog.api.client.v2.model.AzureOpenAIIntegrationAccountAuthenticationRequest;
import com.datadog.api.client.v2.model.AzureOpenAIIntegrationAccountBearerTokenAuthRequest;
import com.datadog.api.client.v2.model.AzureOpenAIIntegrationAccountBearerTokenAuthType;
import com.datadog.api.client.v2.model.AzureOpenAIIntegrationAccountCreateAttributes;
import com.datadog.api.client.v2.model.AzureOpenAIIntegrationAccountCreateData;
import com.datadog.api.client.v2.model.AzureOpenAIIntegrationAccountCreateRequest;
import com.datadog.api.client.v2.model.AzureOpenAIIntegrationAccountResponse;
import com.datadog.api.client.v2.model.AzureOpenAIIntegrationAccountSettingsRequest;
import com.datadog.api.client.v2.model.IntegrationAccountType;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createAzureOpenAIIntegrationAccount", true);
    AzureOpenAiIntegrationApi apiInstance = new AzureOpenAiIntegrationApi(defaultClient);

    AzureOpenAIIntegrationAccountCreateRequest body =
        new AzureOpenAIIntegrationAccountCreateRequest()
            .data(
                new AzureOpenAIIntegrationAccountCreateData()
                    .attributes(
                        new AzureOpenAIIntegrationAccountCreateAttributes()
                            .name("azure-openai-acme")
                            .authentication(
                                new AzureOpenAIIntegrationAccountAuthenticationRequest(
                                    new AzureOpenAIIntegrationAccountBearerTokenAuthRequest()
                                        .authType(
                                            AzureOpenAIIntegrationAccountBearerTokenAuthType
                                                .BEARER_TOKEN)
                                        .token("your-token")))
                            .settings(
                                new AzureOpenAIIntegrationAccountSettingsRequest()
                                    .resourceId("my-openai-resource")
                                    .deploymentId("gpt-4o-evaluations")
                                    .modelVersion("2024-08-01-preview")))
                    .type(IntegrationAccountType.INTEGRATION_ACCOUNT));

    try {
      AzureOpenAIIntegrationAccountResponse result =
          apiInstance.createAzureOpenAIIntegrationAccount(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling AzureOpenAiIntegrationApi#createAzureOpenAIIntegrationAccount");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
