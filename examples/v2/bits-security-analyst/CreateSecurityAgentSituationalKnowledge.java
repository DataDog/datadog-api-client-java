// Create a situational knowledge entry returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeCreateAttributes;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeCreateData;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeCreateRequest;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeResponse;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeStatus;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createSecurityAgentSituationalKnowledge", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    SecurityAgentSituationalKnowledgeCreateRequest body =
        new SecurityAgentSituationalKnowledgeCreateRequest()
            .data(
                new SecurityAgentSituationalKnowledgeCreateData()
                    .type(SecurityAgentSituationalKnowledgeType.SITUATIONAL_KNOWLEDGE)
                    .attributes(
                        new SecurityAgentSituationalKnowledgeCreateAttributes()
                            .title("Example-Bits-Security-Analyst")
                            .content(
                                "Large S3 reads from role backup-runner between 01:00 and 03:00 UTC"
                                    + " are expected. Example-Bits-Security-Analyst")
                            .tags(Collections.singletonList("service:backup"))
                            .status(SecurityAgentSituationalKnowledgeStatus.DISABLED)));

    try {
      SecurityAgentSituationalKnowledgeResponse result =
          apiInstance.createSecurityAgentSituationalKnowledge(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling BitsSecurityAnalystApi#createSecurityAgentSituationalKnowledge");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
