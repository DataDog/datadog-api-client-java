// Send a findings notification preview returns "Successfully sent the notification preview"
// response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.SecurityMonitoringApi;
import com.datadog.api.client.v2.model.FindingNotificationPreviewResponse;
import com.datadog.api.client.v2.model.FindingNotificationRuleAggregation;
import com.datadog.api.client.v2.model.FindingNotificationRuleFindingType;
import com.datadog.api.client.v2.model.FindingNotificationRuleManualRouting;
import com.datadog.api.client.v2.model.FindingNotificationRuleRouting;
import com.datadog.api.client.v2.model.FindingNotificationRuleRoutingMode;
import com.datadog.api.client.v2.model.FindingNotificationRuleScope;
import com.datadog.api.client.v2.model.FindingNotificationRuleType;
import com.datadog.api.client.v2.model.PreviewFindingNotificationRuleAttributes;
import com.datadog.api.client.v2.model.PreviewFindingNotificationRuleData;
import com.datadog.api.client.v2.model.PreviewFindingNotificationRuleRequest;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.sendSecurityFindingsNotificationPreview", true);
    SecurityMonitoringApi apiInstance = new SecurityMonitoringApi(defaultClient);

    PreviewFindingNotificationRuleRequest body =
        new PreviewFindingNotificationRuleRequest()
            .data(
                new PreviewFindingNotificationRuleData()
                    .attributes(
                        new PreviewFindingNotificationRuleAttributes()
                            .aggregation(new FindingNotificationRuleAggregation().window(86400000L))
                            .name("Rule 1")
                            .routing(
                                new FindingNotificationRuleRouting(
                                    new FindingNotificationRuleManualRouting()
                                        .mode(FindingNotificationRuleRoutingMode.MANUAL)
                                        .targets(Collections.singletonList("@slack-test"))))
                            .rule(
                                new FindingNotificationRuleScope()
                                    .findingTypes(
                                        Collections.singletonList(
                                            FindingNotificationRuleFindingType.MISCONFIGURATION))
                                    .query("@severity:critical env:prod")))
                    .type(FindingNotificationRuleType.NOTIFICATION_RULES));

    try {
      FindingNotificationPreviewResponse result =
          apiInstance.sendSecurityFindingsNotificationPreview(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling SecurityMonitoringApi#sendSecurityFindingsNotificationPreview");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
