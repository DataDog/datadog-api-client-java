// Create a findings notification rule returns "Successfully created the notification rule" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.SecurityMonitoringApi;
import com.datadog.api.client.v2.model.CreateFindingNotificationRuleAttributes;
import com.datadog.api.client.v2.model.CreateFindingNotificationRuleData;
import com.datadog.api.client.v2.model.CreateFindingNotificationRuleRequest;
import com.datadog.api.client.v2.model.FindingNotificationRuleAggregation;
import com.datadog.api.client.v2.model.FindingNotificationRuleFindingType;
import com.datadog.api.client.v2.model.FindingNotificationRuleManualRouting;
import com.datadog.api.client.v2.model.FindingNotificationRuleResponse;
import com.datadog.api.client.v2.model.FindingNotificationRuleRouting;
import com.datadog.api.client.v2.model.FindingNotificationRuleRoutingMode;
import com.datadog.api.client.v2.model.FindingNotificationRuleScope;
import com.datadog.api.client.v2.model.FindingNotificationRuleType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createSecurityFindingsNotificationRule", true);
    SecurityMonitoringApi apiInstance = new SecurityMonitoringApi(defaultClient);

    CreateFindingNotificationRuleRequest body =
        new CreateFindingNotificationRuleRequest()
            .data(
                new CreateFindingNotificationRuleData()
                    .attributes(
                        new CreateFindingNotificationRuleAttributes()
                            .aggregation(new FindingNotificationRuleAggregation().window(0L))
                            .enabled(true)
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
                    .type(FindingNotificationRuleType.NOTIFICATION_RULES));

    try {
      FindingNotificationRuleResponse result =
          apiInstance.createSecurityFindingsNotificationRule(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling SecurityMonitoringApi#createSecurityFindingsNotificationRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
