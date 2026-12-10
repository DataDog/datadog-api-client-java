// Record a rule's hygiene action returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.SecurityMonitoringApi;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHygieneActionRequest;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHygieneActionRequestAttributes;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHygieneActionRequestData;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHygieneActionResourceType;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHygieneActionResponse;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHygieneActionType;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    SecurityMonitoringApi apiInstance = new SecurityMonitoringApi(defaultClient);

    SecurityMonitoringRuleHygieneActionRequest body =
        new SecurityMonitoringRuleHygieneActionRequest()
            .data(
                new SecurityMonitoringRuleHygieneActionRequestData()
                    .attributes(
                        new SecurityMonitoringRuleHygieneActionRequestAttributes()
                            .action(SecurityMonitoringRuleHygieneActionType.NO_ACTION)
                            .note("Cleared by the API spec test suite."))
                    .type(SecurityMonitoringRuleHygieneActionResourceType.RULE_HYGIENE_ACTION));

    try {
      SecurityMonitoringRuleHygieneActionResponse result =
          apiInstance.recordSecurityMonitoringRuleHygieneAction("def-000-ijp", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling SecurityMonitoringApi#recordSecurityMonitoringRuleHygieneAction");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
