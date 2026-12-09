// Create guidance returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentGuidanceCreateAttributes;
import com.datadog.api.client.v2.model.SecurityAgentGuidanceCreateData;
import com.datadog.api.client.v2.model.SecurityAgentGuidanceCreateRequest;
import com.datadog.api.client.v2.model.SecurityAgentGuidanceResponse;
import com.datadog.api.client.v2.model.SecurityAgentGuidanceStatus;
import com.datadog.api.client.v2.model.SecurityAgentGuidanceType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createSecurityAgentGuidance", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    SecurityAgentGuidanceCreateRequest body =
        new SecurityAgentGuidanceCreateRequest()
            .data(
                new SecurityAgentGuidanceCreateData()
                    .attributes(
                        new SecurityAgentGuidanceCreateAttributes()
                            .content(
                                "1. Check whether the user has an approved travel ticket. 2. Verify"
                                    + " MFA method and device posture.")
                            .name("Okta impossible travel triage")
                            .status(SecurityAgentGuidanceStatus.ENABLED)
                            .tags(Collections.singletonList("source:okta")))
                    .type(SecurityAgentGuidanceType.GUIDANCE));

    try {
      SecurityAgentGuidanceResponse result = apiInstance.createSecurityAgentGuidance(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling BitsSecurityAnalystApi#createSecurityAgentGuidance");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
