// Update a findings notification rule returns "Successfully updated the notification rule" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.SecurityMonitoringApi;
import com.datadog.api.client.v2.model.FindingNotificationRuleAggregation;
import com.datadog.api.client.v2.model.FindingNotificationRuleFindingType;
import com.datadog.api.client.v2.model.FindingNotificationRuleManualRouting;
import com.datadog.api.client.v2.model.FindingNotificationRuleResponse;
import com.datadog.api.client.v2.model.FindingNotificationRuleRouting;
import com.datadog.api.client.v2.model.FindingNotificationRuleRoutingMode;
import com.datadog.api.client.v2.model.FindingNotificationRuleScope;
import com.datadog.api.client.v2.model.FindingNotificationRuleType;
import com.datadog.api.client.v2.model.UpdateFindingNotificationRuleAttributes;
import com.datadog.api.client.v2.model.UpdateFindingNotificationRuleData;
import com.datadog.api.client.v2.model.UpdateFindingNotificationRuleRequest;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateSecurityFindingsNotificationRule", true);
    SecurityMonitoringApi apiInstance = new SecurityMonitoringApi(defaultClient);

    // there is a valid "valid_finding_notification_rule" in the system
    String VALID_FINDING_NOTIFICATION_RULE_DATA_ID =
        System.getenv("VALID_FINDING_NOTIFICATION_RULE_DATA_ID");

    UpdateFindingNotificationRuleRequest body =
        new UpdateFindingNotificationRuleRequest()
            .data(
                new UpdateFindingNotificationRuleData()
                    .attributes(
                        new UpdateFindingNotificationRuleAttributes()
                            .aggregation(new FindingNotificationRuleAggregation().window(0L))
                            .enabled(false)
                            .name("Example-Security-Monitoring")
                            .routing(
                                new FindingNotificationRuleRouting(
                                    new FindingNotificationRuleManualRouting()
                                        .mode(FindingNotificationRuleRoutingMode.MANUAL)
                                        .targets(Collections.singletonList("@email@email.com"))))
                            .rule(
                                new FindingNotificationRuleScope()
                                    .findingTypes(
                                        Collections.singletonList(
                                            FindingNotificationRuleFindingType.MISCONFIGURATION))
                                    .query("env:staging")))
                    .id(VALID_FINDING_NOTIFICATION_RULE_DATA_ID)
                    .type(FindingNotificationRuleType.NOTIFICATION_RULES));

    try {
      FindingNotificationRuleResponse result =
          apiInstance.updateSecurityFindingsNotificationRule(
              VALID_FINDING_NOTIFICATION_RULE_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling SecurityMonitoringApi#updateSecurityFindingsNotificationRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
