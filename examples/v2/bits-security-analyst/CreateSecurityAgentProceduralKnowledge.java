// Create a procedural knowledge entry returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentProceduralKnowledgeRequest;
import com.datadog.api.client.v2.model.SecurityAgentProceduralKnowledgeRequestAttributes;
import com.datadog.api.client.v2.model.SecurityAgentProceduralKnowledgeRequestData;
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

    SecurityAgentProceduralKnowledgeRequest body =
        new SecurityAgentProceduralKnowledgeRequest()
            .data(
                new SecurityAgentProceduralKnowledgeRequestData()
                    .attributes(
                        new SecurityAgentProceduralKnowledgeRequestAttributes()
                            .content(
                                """
1. Check the user's recent VPN logins.
2. Ask the user to confirm the login.
""")
                            .name("Triage impossible travel")
                            .status(SecurityAgentProceduralKnowledgeStatus.ENABLED)
                            .tags(Collections.singletonList("source:okta")))
                    .type(
                        SecurityAgentProceduralKnowledgeType.BITS_AI_ANALYST_PROCEDURAL_KNOWLEDGE));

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
