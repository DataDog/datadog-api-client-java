// Set a detection rule activation returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentRuleActivationResponse;
import com.datadog.api.client.v2.model.SecurityAgentRuleActivationType;
import com.datadog.api.client.v2.model.SecurityAgentRuleActivationUpdateAttributes;
import com.datadog.api.client.v2.model.SecurityAgentRuleActivationUpdateData;
import com.datadog.api.client.v2.model.SecurityAgentRuleActivationUpdateRequest;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateSecurityAgentRuleActivation", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    SecurityAgentRuleActivationUpdateRequest body =
        new SecurityAgentRuleActivationUpdateRequest()
            .data(
                new SecurityAgentRuleActivationUpdateData()
                    .attributes(new SecurityAgentRuleActivationUpdateAttributes().enabled(true))
                    .type(SecurityAgentRuleActivationType.RULE_ACTIVATION));

    try {
      SecurityAgentRuleActivationResponse result =
          apiInstance.updateSecurityAgentRuleActivation("abc-def-ghi", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling BitsSecurityAnalystApi#updateSecurityAgentRuleActivation");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
