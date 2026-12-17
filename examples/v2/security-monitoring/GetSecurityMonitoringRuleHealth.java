// Get a rule's health returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.SecurityMonitoringApi;
import com.datadog.api.client.v2.api.SecurityMonitoringApi.GetSecurityMonitoringRuleHealthOptionalParameters;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHealthResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    SecurityMonitoringApi apiInstance = new SecurityMonitoringApi(defaultClient);

    // there is a valid "rule_health" in the system
    String RULE_HEALTH_ATTRIBUTES_RULEID = System.getenv("RULE_HEALTH_ATTRIBUTES_RULEID");

    try {
      SecurityMonitoringRuleHealthResponse result =
          apiInstance.getSecurityMonitoringRuleHealth(
              RULE_HEALTH_ATTRIBUTES_RULEID,
              new GetSecurityMonitoringRuleHealthOptionalParameters()
                  .includeLogCounts(true)
                  .includeFieldGates(true));
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling SecurityMonitoringApi#getSecurityMonitoringRuleHealth");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
