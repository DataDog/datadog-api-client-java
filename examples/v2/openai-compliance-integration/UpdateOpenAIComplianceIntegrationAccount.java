// Update an OpenAI Compliance integration account returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.OpenAiComplianceIntegrationApi;
import com.datadog.api.client.v2.model.IntegrationAccountType;
import com.datadog.api.client.v2.model.OpenAIComplianceAgentConsoleIntegrationDataflowRequest;
import com.datadog.api.client.v2.model.OpenAIComplianceAppAuthLogsIntegrationDataflowRequest;
import com.datadog.api.client.v2.model.OpenAIComplianceAppLogsIntegrationDataflowRequest;
import com.datadog.api.client.v2.model.OpenAIComplianceAuditLogsIntegrationDataflowRequest;
import com.datadog.api.client.v2.model.OpenAIComplianceAuthLogsIntegrationDataflowRequest;
import com.datadog.api.client.v2.model.OpenAIComplianceCodexLogsIntegrationDataflowRequest;
import com.datadog.api.client.v2.model.OpenAIComplianceCodexSecurityLogsIntegrationDataflowRequest;
import com.datadog.api.client.v2.model.OpenAIComplianceConversationMessagesIntegrationDataflowRequest;
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationAccountAuthenticationUpdate;
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationAccountBearerTokenAuthType;
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate;
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationAccountResponse;
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationAccountSettingsUpdate;
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationAccountUpdateAttributes;
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationAccountUpdateData;
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationAccountUpdateRequest;
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationDataflowsRequest;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateOpenAIComplianceIntegrationAccount", true);
    OpenAiComplianceIntegrationApi apiInstance = new OpenAiComplianceIntegrationApi(defaultClient);

    OpenAIComplianceIntegrationAccountUpdateRequest body =
        new OpenAIComplianceIntegrationAccountUpdateRequest()
            .data(
                new OpenAIComplianceIntegrationAccountUpdateData()
                    .attributes(
                        new OpenAIComplianceIntegrationAccountUpdateAttributes()
                            .name("openai-compliance-acme")
                            .authentication(
                                new OpenAIComplianceIntegrationAccountAuthenticationUpdate(
                                    new OpenAIComplianceIntegrationAccountBearerTokenAuthUpdate()
                                        .authType(
                                            OpenAIComplianceIntegrationAccountBearerTokenAuthType
                                                .BEARER_TOKEN)
                                        .token("your-token")))
                            .settings(
                                new OpenAIComplianceIntegrationAccountSettingsUpdate()
                                    .openaiComplianceWorkspaceId(
                                        "11111111-aaaa-bbbb-cccc-dddddddddddd"))
                            .dataflows(
                                new OpenAIComplianceIntegrationDataflowsRequest()
                                    .openaiComplianceAuditLogs(
                                        new OpenAIComplianceAuditLogsIntegrationDataflowRequest()
                                            .enabled(true))
                                    .openaiComplianceAuthLogs(
                                        new OpenAIComplianceAuthLogsIntegrationDataflowRequest()
                                            .enabled(true))
                                    .openaiComplianceAppAuthLogs(
                                        new OpenAIComplianceAppAuthLogsIntegrationDataflowRequest()
                                            .enabled(true))
                                    .openaiComplianceCodexSecurityLogs(
                                        new OpenAIComplianceCodexSecurityLogsIntegrationDataflowRequest()
                                            .enabled(true))
                                    .openaiComplianceAppLogs(
                                        new OpenAIComplianceAppLogsIntegrationDataflowRequest()
                                            .enabled(true))
                                    .openaiComplianceCodexLogs(
                                        new OpenAIComplianceCodexLogsIntegrationDataflowRequest()
                                            .enabled(true))
                                    .openaiComplianceConversationMessages(
                                        new OpenAIComplianceConversationMessagesIntegrationDataflowRequest()
                                            .enabled(true))
                                    .openaiComplianceAgentConsole(
                                        new OpenAIComplianceAgentConsoleIntegrationDataflowRequest()
                                            .enabled(true))))
                    .id("6d4a9e13-2b7c-4f85-a1e9-3c0b8d5f7a26")
                    .type(IntegrationAccountType.INTEGRATION_ACCOUNT));

    try {
      OpenAIComplianceIntegrationAccountResponse result =
          apiInstance.updateOpenAIComplianceIntegrationAccount("account_id", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling"
              + " OpenAiComplianceIntegrationApi#updateOpenAIComplianceIntegrationAccount");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
