// Get an OpenAI Audit Logs integration account returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.OpenAiAuditLogsIntegrationApi;
import com.datadog.api.client.v2.model.OpenAIAuditLogsIntegrationAccountResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.getOpenAIAuditLogsIntegrationAccount", true);
    OpenAiAuditLogsIntegrationApi apiInstance = new OpenAiAuditLogsIntegrationApi(defaultClient);

    try {
      OpenAIAuditLogsIntegrationAccountResponse result =
          apiInstance.getOpenAIAuditLogsIntegrationAccount("account_id");
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling"
              + " OpenAiAuditLogsIntegrationApi#getOpenAIAuditLogsIntegrationAccount");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
