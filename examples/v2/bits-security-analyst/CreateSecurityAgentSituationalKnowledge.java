// Create situational knowledge returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeCreateAttributes;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeCreateData;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeCreateRequest;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeCreateStatus;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeResponse;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeType;
import java.time.OffsetDateTime;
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
                    .attributes(
                        new SecurityAgentSituationalKnowledgeCreateAttributes()
                            .applicableDatasource("aws_cloudtrail")
                            .content(
                                "Security team is running an authorized scan from 203.0.113.10"
                                    + " through Friday.")
                            .expiresAt(OffsetDateTime.parse("2026-12-31T23:59:59Z"))
                            .status(SecurityAgentSituationalKnowledgeCreateStatus.ENABLED)
                            .tags(Collections.singletonList("source:cloudtrail"))
                            .title("Planned penetration test"))
                    .type(SecurityAgentSituationalKnowledgeType.SITUATIONAL_KNOWLEDGE));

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
