// Create a new campaign returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ScorecardsApi;
import com.datadog.api.client.v2.model.CampaignPriority;
import com.datadog.api.client.v2.model.CampaignResponse;
import com.datadog.api.client.v2.model.CampaignType;
import com.datadog.api.client.v2.model.CreateCampaignRequest;
import com.datadog.api.client.v2.model.CreateCampaignRequestAttributes;
import com.datadog.api.client.v2.model.CreateCampaignRequestData;
import com.datadog.api.client.v2.model.ScorecardPolicyScope;
import com.datadog.api.client.v2.model.ScorecardPolicyScopeEntry;
import java.time.OffsetDateTime;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    ScorecardsApi apiInstance = new ScorecardsApi(defaultClient);

    // there is a valid "create_scorecard_rule" in the system
    String CREATE_SCORECARD_RULE_DATA_ID = System.getenv("CREATE_SCORECARD_RULE_DATA_ID");

    CreateCampaignRequest body =
        new CreateCampaignRequest()
            .data(
                new CreateCampaignRequestData()
                    .attributes(
                        new CreateCampaignRequestAttributes()
                            .name("Example-Scorecard")
                            .key("examplescorecard")
                            .ownerId("550e8400-e29b-41d4-a716-446655440000")
                            .startDate(OffsetDateTime.parse("2026-01-01T00:00:00Z"))
                            .priority(CampaignPriority.HIGH)
                            .policyScope(
                                new ScorecardPolicyScope()
                                    .scopes(
                                        Collections.singletonList(
                                            new ScorecardPolicyScopeEntry()
                                                .kind("service")
                                                .query("*:*"))))
                            .ruleIds(Collections.singletonList(CREATE_SCORECARD_RULE_DATA_ID)))
                    .type(CampaignType.CAMPAIGN));

    try {
      CampaignResponse result = apiInstance.createScorecardCampaign(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ScorecardsApi#createScorecardCampaign");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
