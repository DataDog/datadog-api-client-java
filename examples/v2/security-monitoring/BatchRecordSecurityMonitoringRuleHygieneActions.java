// Record hygiene actions for a batch of rules returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.SecurityMonitoringApi;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHygieneActionBatchItem;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHygieneActionBatchRequest;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHygieneActionBatchRequestAttributes;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHygieneActionBatchRequestData;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHygieneActionBatchRequestType;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHygieneActionListResponse;
import com.datadog.api.client.v2.model.SecurityMonitoringRuleHygieneActionType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    SecurityMonitoringApi apiInstance = new SecurityMonitoringApi(defaultClient);

    SecurityMonitoringRuleHygieneActionBatchRequest body =
        new SecurityMonitoringRuleHygieneActionBatchRequest()
            .data(
                new SecurityMonitoringRuleHygieneActionBatchRequestData()
                    .attributes(
                        new SecurityMonitoringRuleHygieneActionBatchRequestAttributes()
                            .actions(
                                Collections.singletonList(
                                    new SecurityMonitoringRuleHygieneActionBatchItem()
                                        .action(SecurityMonitoringRuleHygieneActionType.NO_ACTION)
                                        .note("Cleared by the API spec test suite.")
                                        .ruleId("def-000-ijp"))))
                    .type(
                        SecurityMonitoringRuleHygieneActionBatchRequestType
                            .BATCH_RULE_HYGIENE_ACTION_REQUEST));

    try {
      SecurityMonitoringRuleHygieneActionListResponse result =
          apiInstance.batchRecordSecurityMonitoringRuleHygieneActions(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling"
              + " SecurityMonitoringApi#batchRecordSecurityMonitoringRuleHygieneActions");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
