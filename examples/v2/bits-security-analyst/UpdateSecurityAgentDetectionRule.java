// Update a Bits Security Analyst detection rule returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentDetectionRuleResponse;
import com.datadog.api.client.v2.model.SecurityAgentDetectionRuleType;
import com.datadog.api.client.v2.model.SecurityAgentDetectionRuleUpdateAttributes;
import com.datadog.api.client.v2.model.SecurityAgentDetectionRuleUpdateData;
import com.datadog.api.client.v2.model.SecurityAgentDetectionRuleUpdateRequest;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    // there is a valid "security_rule" in the system
    String SECURITY_RULE_ID = System.getenv("SECURITY_RULE_ID");

    SecurityAgentDetectionRuleUpdateRequest body =
        new SecurityAgentDetectionRuleUpdateRequest()
            .data(
                new SecurityAgentDetectionRuleUpdateData()
                    .id(SECURITY_RULE_ID)
                    .type(SecurityAgentDetectionRuleType.SECURITY_AGENT_DETECTION_RULE)
                    .attributes(new SecurityAgentDetectionRuleUpdateAttributes().enabled(false)));

    try {
      SecurityAgentDetectionRuleResponse result =
          apiInstance.updateSecurityAgentDetectionRule(SECURITY_RULE_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling BitsSecurityAnalystApi#updateSecurityAgentDetectionRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
