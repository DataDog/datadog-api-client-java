// Get the health of a batch of rules returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.SecurityMonitoringApi;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHealthBatchGetRequest;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHealthBatchGetRequestAttributes;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHealthBatchGetRequestData;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHealthBatchGetRequestType;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHealthListResponse;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    SecurityMonitoringApi apiInstance = new SecurityMonitoringApi(defaultClient);

    // there is a valid "rule_health" in the system
    String RULE_HEALTH_ATTRIBUTES_RULEID = System.getenv("RULE_HEALTH_ATTRIBUTES_RULEID");

    SecurityMonitoringRuleHealthBatchGetRequest body =
        new SecurityMonitoringRuleHealthBatchGetRequest()
            .data(
                new SecurityMonitoringRuleHealthBatchGetRequestData()
                    .attributes(
                        new SecurityMonitoringRuleHealthBatchGetRequestAttributes()
                            .ruleIds(Collections.singletonList(RULE_HEALTH_ATTRIBUTES_RULEID)))
                    .type(
                        SecurityMonitoringRuleHealthBatchGetRequestType
                            .BATCH_GET_RULE_HEALTH_REQUEST));

    try {
      SecurityMonitoringRuleHealthListResponse result =
          apiInstance.batchGetSecurityMonitoringRuleHealth(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling SecurityMonitoringApi#batchGetSecurityMonitoringRuleHealth");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
