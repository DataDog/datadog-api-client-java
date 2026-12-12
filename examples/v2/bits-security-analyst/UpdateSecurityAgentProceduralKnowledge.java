// Update a procedural knowledge entry returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentProceduralKnowledgeResponse;
import com.datadog.api.client.v2.model.SecurityAgentProceduralKnowledgeStatus;
import com.datadog.api.client.v2.model.SecurityAgentProceduralKnowledgeType;
import com.datadog.api.client.v2.model.SecurityAgentProceduralKnowledgeUpdateAttributes;
import com.datadog.api.client.v2.model.SecurityAgentProceduralKnowledgeUpdateData;
import com.datadog.api.client.v2.model.SecurityAgentProceduralKnowledgeUpdateRequest;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createSecurityAgentProceduralKnowledge", true);
    defaultClient.setUnstableOperationEnabled("v2.updateSecurityAgentProceduralKnowledge", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    // there is a valid "procedural_knowledge" in the system
    String PROCEDURAL_KNOWLEDGE_DATA_ATTRIBUTES_NAME =
        System.getenv("PROCEDURAL_KNOWLEDGE_DATA_ATTRIBUTES_NAME");
    String PROCEDURAL_KNOWLEDGE_DATA_ID = System.getenv("PROCEDURAL_KNOWLEDGE_DATA_ID");

    SecurityAgentProceduralKnowledgeUpdateRequest body =
        new SecurityAgentProceduralKnowledgeUpdateRequest()
            .data(
                new SecurityAgentProceduralKnowledgeUpdateData()
                    .id(PROCEDURAL_KNOWLEDGE_DATA_ID)
                    .type(SecurityAgentProceduralKnowledgeType.PROCEDURAL_KNOWLEDGE)
                    .attributes(
                        new SecurityAgentProceduralKnowledgeUpdateAttributes()
                            .name(PROCEDURAL_KNOWLEDGE_DATA_ATTRIBUTES_NAME)
                            .content(
                                """
1. Check the user's recent VPN logins.
2. Check the device posture.
3. Ask the user to confirm the login. Example-Bits-Security-Analyst
""")
                            .tags(Collections.singletonList("source:okta"))
                            .status(SecurityAgentProceduralKnowledgeStatus.DISABLED)));

    try {
      SecurityAgentProceduralKnowledgeResponse result =
          apiInstance.updateSecurityAgentProceduralKnowledge(PROCEDURAL_KNOWLEDGE_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling BitsSecurityAnalystApi#updateSecurityAgentProceduralKnowledge");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
