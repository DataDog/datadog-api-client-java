// Update a situational knowledge entry returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeResponse;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeStatus;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeType;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeUpdateAttributes;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeUpdateData;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeUpdateRequest;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createSecurityAgentSituationalKnowledge", true);
    defaultClient.setUnstableOperationEnabled("v2.updateSecurityAgentSituationalKnowledge", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    // there is a valid "situational_knowledge" in the system
    String SITUATIONAL_KNOWLEDGE_DATA_ID = System.getenv("SITUATIONAL_KNOWLEDGE_DATA_ID");

    SecurityAgentSituationalKnowledgeUpdateRequest body =
        new SecurityAgentSituationalKnowledgeUpdateRequest()
            .data(
                new SecurityAgentSituationalKnowledgeUpdateData()
                    .id(SITUATIONAL_KNOWLEDGE_DATA_ID)
                    .type(SecurityAgentSituationalKnowledgeType.SITUATIONAL_KNOWLEDGE)
                    .attributes(
                        new SecurityAgentSituationalKnowledgeUpdateAttributes()
                            .title("Example-Bits-Security-Analyst")
                            .content(
                                "Large S3 reads from role backup-runner between 01:00 and 04:00 UTC"
                                    + " are expected. Example-Bits-Security-Analyst")
                            .tags(Collections.singletonList("service:backup"))
                            .status(SecurityAgentSituationalKnowledgeStatus.DISABLED)));

    try {
      SecurityAgentSituationalKnowledgeResponse result =
          apiInstance.updateSecurityAgentSituationalKnowledge(SITUATIONAL_KNOWLEDGE_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling BitsSecurityAnalystApi#updateSecurityAgentSituationalKnowledge");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
