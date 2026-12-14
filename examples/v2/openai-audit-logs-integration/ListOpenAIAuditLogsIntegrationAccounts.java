// List OpenAI Audit Logs integration accounts returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.OpenAiAuditLogsIntegrationApi;
import com.datadog.api.client.v2.model.OpenAIAuditLogsIntegrationAccountsResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.listOpenAIAuditLogsIntegrationAccounts", true);
    OpenAiAuditLogsIntegrationApi apiInstance = new OpenAiAuditLogsIntegrationApi(defaultClient);

    try {
      OpenAIAuditLogsIntegrationAccountsResponse result =
          apiInstance.listOpenAIAuditLogsIntegrationAccounts();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling"
              + " OpenAiAuditLogsIntegrationApi#listOpenAIAuditLogsIntegrationAccounts");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
