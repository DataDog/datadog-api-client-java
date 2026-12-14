// Create an OpenAI Audit Logs integration account returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.OpenAiAuditLogsIntegrationApi;
import com.datadog.api.client.v2.model.IntegrationAccountType;
import com.datadog.api.client.v2.model.OpenAIAuditLogsAuditLogsIntegrationDataflowRequest;
import com.datadog.api.client.v2.model.OpenAIAuditLogsIntegrationAccountAuthenticationRequest;
import com.datadog.api.client.v2.model.OpenAIAuditLogsIntegrationAccountBearerTokenAuthRequest;
import com.datadog.api.client.v2.model.OpenAIAuditLogsIntegrationAccountBearerTokenAuthType;
import com.datadog.api.client.v2.model.OpenAIAuditLogsIntegrationAccountCreateAttributes;
import com.datadog.api.client.v2.model.OpenAIAuditLogsIntegrationAccountCreateData;
import com.datadog.api.client.v2.model.OpenAIAuditLogsIntegrationAccountCreateRequest;
import com.datadog.api.client.v2.model.OpenAIAuditLogsIntegrationAccountResponse;
import com.datadog.api.client.v2.model.OpenAIAuditLogsIntegrationDataflowsRequest;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createOpenAIAuditLogsIntegrationAccount", true);
    OpenAiAuditLogsIntegrationApi apiInstance = new OpenAiAuditLogsIntegrationApi(defaultClient);

    OpenAIAuditLogsIntegrationAccountCreateRequest body =
        new OpenAIAuditLogsIntegrationAccountCreateRequest()
            .data(
                new OpenAIAuditLogsIntegrationAccountCreateData()
                    .attributes(
                        new OpenAIAuditLogsIntegrationAccountCreateAttributes()
                            .name("openai-audit-logs-acme")
                            .authentication(
                                new OpenAIAuditLogsIntegrationAccountAuthenticationRequest(
                                    new OpenAIAuditLogsIntegrationAccountBearerTokenAuthRequest()
                                        .authType(
                                            OpenAIAuditLogsIntegrationAccountBearerTokenAuthType
                                                .BEARER_TOKEN)
                                        .token("your-token")))
                            .dataflows(
                                new OpenAIAuditLogsIntegrationDataflowsRequest()
                                    .openaiAuditLogs(
                                        new OpenAIAuditLogsAuditLogsIntegrationDataflowRequest()
                                            .enabled(true))))
                    .type(IntegrationAccountType.INTEGRATION_ACCOUNT));

    try {
      OpenAIAuditLogsIntegrationAccountResponse result =
          apiInstance.createOpenAIAuditLogsIntegrationAccount(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling"
              + " OpenAiAuditLogsIntegrationApi#createOpenAIAuditLogsIntegrationAccount");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
