// Update an Azure OpenAI integration account returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.AzureOpenAiIntegrationApi;
import com.datadog.api.client.v2.model.AzureOpenAIIntegrationAccountAuthenticationUpdate;
import com.datadog.api.client.v2.model.AzureOpenAIIntegrationAccountBearerTokenAuthType;
import com.datadog.api.client.v2.model.AzureOpenAIIntegrationAccountBearerTokenAuthUpdate;
import com.datadog.api.client.v2.model.AzureOpenAIIntegrationAccountResponse;
import com.datadog.api.client.v2.model.AzureOpenAIIntegrationAccountSettingsUpdate;
import com.datadog.api.client.v2.model.AzureOpenAIIntegrationAccountUpdateAttributes;
import com.datadog.api.client.v2.model.AzureOpenAIIntegrationAccountUpdateData;
import com.datadog.api.client.v2.model.AzureOpenAIIntegrationAccountUpdateRequest;
import com.datadog.api.client.v2.model.IntegrationAccountType;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateAzureOpenAIIntegrationAccount", true);
    AzureOpenAiIntegrationApi apiInstance = new AzureOpenAiIntegrationApi(defaultClient);

    AzureOpenAIIntegrationAccountUpdateRequest body =
        new AzureOpenAIIntegrationAccountUpdateRequest()
            .data(
                new AzureOpenAIIntegrationAccountUpdateData()
                    .attributes(
                        new AzureOpenAIIntegrationAccountUpdateAttributes()
                            .name("azure-openai-acme")
                            .authentication(
                                new AzureOpenAIIntegrationAccountAuthenticationUpdate(
                                    new AzureOpenAIIntegrationAccountBearerTokenAuthUpdate()
                                        .authType(
                                            AzureOpenAIIntegrationAccountBearerTokenAuthType
                                                .BEARER_TOKEN)
                                        .token("your-token")))
                            .settings(
                                new AzureOpenAIIntegrationAccountSettingsUpdate()
                                    .resourceId("my-openai-resource")
                                    .deploymentId("gpt-4o-evaluations")
                                    .modelVersion("2024-08-01-preview")))
                    .id("9e2b5d71-3c8a-4f16-b7d4-0a6e1c9f2d58")
                    .type(IntegrationAccountType.INTEGRATION_ACCOUNT));

    try {
      AzureOpenAIIntegrationAccountResponse result =
          apiInstance.updateAzureOpenAIIntegrationAccount("account_id", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling AzureOpenAiIntegrationApi#updateAzureOpenAIIntegrationAccount");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
