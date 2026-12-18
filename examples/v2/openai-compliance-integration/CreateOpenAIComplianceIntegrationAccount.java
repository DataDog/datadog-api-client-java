// Create an OpenAI Compliance integration account returns "Created" response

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
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationAccountAuthenticationRequest;
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationAccountBearerTokenAuthRequest;
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationAccountBearerTokenAuthType;
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationAccountCreateAttributes;
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationAccountCreateData;
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationAccountCreateRequest;
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationAccountResponse;
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationAccountSettingsRequest;
import com.datadog.api.client.v2.model.OpenAIComplianceIntegrationDataflowsRequest;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createOpenAIComplianceIntegrationAccount", true);
    OpenAiComplianceIntegrationApi apiInstance = new OpenAiComplianceIntegrationApi(defaultClient);

    OpenAIComplianceIntegrationAccountCreateRequest body =
        new OpenAIComplianceIntegrationAccountCreateRequest()
            .data(
                new OpenAIComplianceIntegrationAccountCreateData()
                    .attributes(
                        new OpenAIComplianceIntegrationAccountCreateAttributes()
                            .name("openai-compliance-acme")
                            .authentication(
                                new OpenAIComplianceIntegrationAccountAuthenticationRequest(
                                    new OpenAIComplianceIntegrationAccountBearerTokenAuthRequest()
                                        .authType(
                                            OpenAIComplianceIntegrationAccountBearerTokenAuthType
                                                .BEARER_TOKEN)
                                        .token("your-token")))
                            .settings(
                                new OpenAIComplianceIntegrationAccountSettingsRequest()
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
                    .type(IntegrationAccountType.INTEGRATION_ACCOUNT));

    try {
      OpenAIComplianceIntegrationAccountResponse result =
          apiInstance.createOpenAIComplianceIntegrationAccount(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling"
              + " OpenAiComplianceIntegrationApi#createOpenAIComplianceIntegrationAccount");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
