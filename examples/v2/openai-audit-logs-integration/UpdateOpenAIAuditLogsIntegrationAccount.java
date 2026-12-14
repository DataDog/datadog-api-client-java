// Update an OpenAI Audit Logs integration account returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.OpenAiAuditLogsIntegrationApi;
import com.datadog.api.client.v2.model.IntegrationAccountType;
import com.datadog.api.client.v2.model.OpenAIAuditLogsAuditLogsIntegrationDataflowRequest;
import com.datadog.api.client.v2.model.OpenAIAuditLogsIntegrationAccountAuthenticationUpdate;
import com.datadog.api.client.v2.model.OpenAIAuditLogsIntegrationAccountBearerTokenAuthType;
import com.datadog.api.client.v2.model.OpenAIAuditLogsIntegrationAccountBearerTokenAuthUpdate;
import com.datadog.api.client.v2.model.OpenAIAuditLogsIntegrationAccountResponse;
import com.datadog.api.client.v2.model.OpenAIAuditLogsIntegrationAccountUpdateAttributes;
import com.datadog.api.client.v2.model.OpenAIAuditLogsIntegrationAccountUpdateData;
import com.datadog.api.client.v2.model.OpenAIAuditLogsIntegrationAccountUpdateRequest;
import com.datadog.api.client.v2.model.OpenAIAuditLogsIntegrationDataflowsRequest;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateOpenAIAuditLogsIntegrationAccount", true);
    OpenAiAuditLogsIntegrationApi apiInstance = new OpenAiAuditLogsIntegrationApi(defaultClient);

    OpenAIAuditLogsIntegrationAccountUpdateRequest body =
        new OpenAIAuditLogsIntegrationAccountUpdateRequest()
            .data(
                new OpenAIAuditLogsIntegrationAccountUpdateData()
                    .attributes(
                        new OpenAIAuditLogsIntegrationAccountUpdateAttributes()
                            .name("openai-audit-logs-acme")
                            .authentication(
                                new OpenAIAuditLogsIntegrationAccountAuthenticationUpdate(
                                    new OpenAIAuditLogsIntegrationAccountBearerTokenAuthUpdate()
                                        .authType(
                                            OpenAIAuditLogsIntegrationAccountBearerTokenAuthType
                                                .BEARER_TOKEN)
                                        .token("your-token")))
                            .dataflows(
                                new OpenAIAuditLogsIntegrationDataflowsRequest()
                                    .openaiAuditLogs(
                                        new OpenAIAuditLogsAuditLogsIntegrationDataflowRequest()
                                            .enabled(true))))
                    .id("4c7e9a21-6f3d-4b8e-a5c2-9d1e7f0b3a64")
                    .type(IntegrationAccountType.INTEGRATION_ACCOUNT));

    try {
      OpenAIAuditLogsIntegrationAccountResponse result =
          apiInstance.updateOpenAIAuditLogsIntegrationAccount("account_id", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling"
              + " OpenAiAuditLogsIntegrationApi#updateOpenAIAuditLogsIntegrationAccount");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
