// Create a procedural knowledge entry returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentProceduralKnowledgeCreateAttributes;
import com.datadog.api.client.v2.model.SecurityAgentProceduralKnowledgeCreateData;
import com.datadog.api.client.v2.model.SecurityAgentProceduralKnowledgeCreateRequest;
import com.datadog.api.client.v2.model.SecurityAgentProceduralKnowledgeResponse;
import com.datadog.api.client.v2.model.SecurityAgentProceduralKnowledgeStatus;
import com.datadog.api.client.v2.model.SecurityAgentProceduralKnowledgeType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createSecurityAgentProceduralKnowledge", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    SecurityAgentProceduralKnowledgeCreateRequest body =
        new SecurityAgentProceduralKnowledgeCreateRequest()
            .data(
                new SecurityAgentProceduralKnowledgeCreateData()
                    .type(SecurityAgentProceduralKnowledgeType.PROCEDURAL_KNOWLEDGE)
                    .attributes(
                        new SecurityAgentProceduralKnowledgeCreateAttributes()
                            .name("Example-Bits-Security-Analyst")
                            .content(
                                """
1. Check the user's recent VPN logins.
2. Ask the user to confirm the login. Example-Bits-Security-Analyst
""")
                            .tags(Collections.singletonList("source:okta"))
                            .status(SecurityAgentProceduralKnowledgeStatus.DISABLED)));

    try {
      SecurityAgentProceduralKnowledgeResponse result =
          apiInstance.createSecurityAgentProceduralKnowledge(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling BitsSecurityAnalystApi#createSecurityAgentProceduralKnowledge");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
