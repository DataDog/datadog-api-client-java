// Get a situational knowledge entry returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createSecurityAgentSituationalKnowledge", true);
    defaultClient.setUnstableOperationEnabled("v2.getSecurityAgentSituationalKnowledge", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    // there is a valid "situational_knowledge" in the system
    String SITUATIONAL_KNOWLEDGE_DATA_ID = System.getenv("SITUATIONAL_KNOWLEDGE_DATA_ID");

    try {
      SecurityAgentSituationalKnowledgeResponse result =
          apiInstance.getSecurityAgentSituationalKnowledge(SITUATIONAL_KNOWLEDGE_DATA_ID);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling BitsSecurityAnalystApi#getSecurityAgentSituationalKnowledge");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
