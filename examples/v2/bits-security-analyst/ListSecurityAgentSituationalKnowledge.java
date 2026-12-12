// List situational knowledge returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi.ListSecurityAgentSituationalKnowledgeOptionalParameters;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeListResponse;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createSecurityAgentSituationalKnowledge", true);
    defaultClient.setUnstableOperationEnabled("v2.listSecurityAgentSituationalKnowledge", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    // there is a valid "situational_knowledge" in the system
    String SITUATIONAL_KNOWLEDGE_DATA_ID = System.getenv("SITUATIONAL_KNOWLEDGE_DATA_ID");

    try {
      SecurityAgentSituationalKnowledgeListResponse result =
          apiInstance.listSecurityAgentSituationalKnowledge(
              new ListSecurityAgentSituationalKnowledgeOptionalParameters()
                  .filterId(Collections.singletonList(SITUATIONAL_KNOWLEDGE_DATA_ID)));
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling BitsSecurityAnalystApi#listSecurityAgentSituationalKnowledge");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
