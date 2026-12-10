// Update a situational knowledge entry returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeNonDeletedStatus;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeRequest;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeRequestAttributes;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeRequestData;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeResponse;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeType;
import java.time.OffsetDateTime;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateSecurityAgentSituationalKnowledge", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    SecurityAgentSituationalKnowledgeRequest body =
        new SecurityAgentSituationalKnowledgeRequest()
            .data(
                new SecurityAgentSituationalKnowledgeRequestData()
                    .attributes(
                        new SecurityAgentSituationalKnowledgeRequestAttributes()
                            .applicableDatasource("cloudtrail")
                            .approve(false)
                            .content(
                                "The backup-runner service account logs in from 10.0.0.0/8 every"
                                    + " night at 02:00 UTC.")
                            .expectedVersion(2L)
                            .expirationTime(OffsetDateTime.parse("2027-01-01T00:00:00Z"))
                            .knowledgeSourceId("run-42")
                            .status(SecurityAgentSituationalKnowledgeNonDeletedStatus.ENABLED)
                            .tags(Collections.singletonList("service:backup-runner"))
                            .title("Nightly backup job"))
                    .type(
                        SecurityAgentSituationalKnowledgeType
                            .BITS_AI_ANALYST_SITUATIONAL_KNOWLEDGE));

    try {
      SecurityAgentSituationalKnowledgeResponse result =
          apiInstance.updateSecurityAgentSituationalKnowledge(
              "3f2a1b4c-5d6e-4f70-8a9b-0c1d2e3f4a5b", body);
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
