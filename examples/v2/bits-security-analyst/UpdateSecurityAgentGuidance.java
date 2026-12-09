// Update guidance returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentGuidanceResponse;
import com.datadog.api.client.v2.model.SecurityAgentGuidanceStatus;
import com.datadog.api.client.v2.model.SecurityAgentGuidanceType;
import com.datadog.api.client.v2.model.SecurityAgentGuidanceUpdateAttributes;
import com.datadog.api.client.v2.model.SecurityAgentGuidanceUpdateData;
import com.datadog.api.client.v2.model.SecurityAgentGuidanceUpdateRequest;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateSecurityAgentGuidance", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    SecurityAgentGuidanceUpdateRequest body =
        new SecurityAgentGuidanceUpdateRequest()
            .data(
                new SecurityAgentGuidanceUpdateData()
                    .attributes(
                        new SecurityAgentGuidanceUpdateAttributes()
                            .content(
                                "1. Check approved travel tickets. 2. Verify MFA method and device"
                                    + " posture.")
                            .expectedVersion(1L)
                            .name("Okta impossible travel triage")
                            .status(SecurityAgentGuidanceStatus.ENABLED)
                            .tags(Collections.singletonList("source:okta")))
                    .type(SecurityAgentGuidanceType.GUIDANCE));

    try {
      SecurityAgentGuidanceResponse result =
          apiInstance.updateSecurityAgentGuidance("660e8400-e29b-41d4-a716-446655440001", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling BitsSecurityAnalystApi#updateSecurityAgentGuidance");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
