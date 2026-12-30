// Update an existing scorecard rule returns "Rule updated successfully" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ScorecardsApi;
import com.datadog.api.client.v2.model.RuleAttributesRequest;
import com.datadog.api.client.v2.model.RulePolicyType;
import com.datadog.api.client.v2.model.RuleType;
import com.datadog.api.client.v2.model.ScorecardPolicyScope;
import com.datadog.api.client.v2.model.ScorecardPolicyScopeEntry;
import com.datadog.api.client.v2.model.UpdateRuleRequest;
import com.datadog.api.client.v2.model.UpdateRuleRequestData;
import com.datadog.api.client.v2.model.UpdateRuleResponse;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    ScorecardsApi apiInstance = new ScorecardsApi(defaultClient);

    UpdateRuleRequest body =
        new UpdateRuleRequest()
            .data(
                new UpdateRuleRequestData()
                    .type(RuleType.RULE)
                    .attributes(
                        new RuleAttributesRequest()
                            .name("Team Defined")
                            .enabled(true)
                            .scorecardId("q8MQxk8TCqrHnWkp")
                            .scorecardName("Deployments automated via Deployment Trains")
                            .level(2)
                            .policyScope(
                                new ScorecardPolicyScope()
                                    .scopes(
                                        Collections.singletonList(
                                            new ScorecardPolicyScopeEntry()
                                                .kind("service")
                                                .query("team:my-team"))))
                            .policyType(RulePolicyType.DDSQL)
                            .policyDefinition(
                                "SELECT 'service' AS entity_kind, service.name AS entity_key, CASE"
                                    + " WHEN service.name IN (SELECT service_name FROM"
                                    + " dd.service_deployments) THEN 'pass' ELSE 'fail' END AS"
                                    + " state FROM dd.services AS service WHERE service.is_archived"
                                    + " = FALSE")));

    try {
      UpdateRuleResponse result = apiInstance.updateScorecardRule("rule_id", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ScorecardsApi#updateScorecardRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
