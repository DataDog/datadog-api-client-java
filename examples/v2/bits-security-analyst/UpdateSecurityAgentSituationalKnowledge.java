// Update situational knowledge returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeResponse;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeStatus;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeType;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeUpdateAttributes;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeUpdateData;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeUpdateRequest;
import java.time.OffsetDateTime;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateSecurityAgentSituationalKnowledge", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    SecurityAgentSituationalKnowledgeUpdateRequest body =
        new SecurityAgentSituationalKnowledgeUpdateRequest()
            .data(
                new SecurityAgentSituationalKnowledgeUpdateData()
                    .attributes(
                        new SecurityAgentSituationalKnowledgeUpdateAttributes()
                            .applicableDatasource("aws_cloudtrail")
                            .content(
                                "Security team is running an authorized scan from 203.0.113.10"
                                    + " through next Monday.")
                            .expectedVersion(1L)
                            .expiresAt(OffsetDateTime.parse("2026-12-31T23:59:59Z"))
                            .status(SecurityAgentSituationalKnowledgeStatus.ENABLED)
                            .tags(Collections.singletonList("source:cloudtrail"))
                            .title("Planned penetration test"))
                    .type(SecurityAgentSituationalKnowledgeType.SITUATIONAL_KNOWLEDGE));

    try {
      SecurityAgentSituationalKnowledgeResponse result =
          apiInstance.updateSecurityAgentSituationalKnowledge(
              "550e8400-e29b-41d4-a716-446655440000", body);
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
