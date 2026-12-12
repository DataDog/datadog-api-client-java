// List procedural knowledge returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi.ListSecurityAgentProceduralKnowledgeOptionalParameters;
import com.datadog.api.client.v2.model.SecurityAgentProceduralKnowledgeListResponse;
import com.datadog.api.client.v2.model.SecurityAgentProceduralKnowledgeStatus;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createSecurityAgentProceduralKnowledge", true);
    defaultClient.setUnstableOperationEnabled("v2.listSecurityAgentProceduralKnowledge", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    try {
      SecurityAgentProceduralKnowledgeListResponse result =
          apiInstance.listSecurityAgentProceduralKnowledge(
              new ListSecurityAgentProceduralKnowledgeOptionalParameters()
                  .filterStatus(SecurityAgentProceduralKnowledgeStatus.DISABLED)
                  .pageSize(50L));
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling BitsSecurityAnalystApi#listSecurityAgentProceduralKnowledge");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
