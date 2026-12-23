// Create an Agent filtering rule returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.MetricsFilteringApi;
import com.datadog.api.client.v2.model.MetricAgentFilteringEntryInput;
import com.datadog.api.client.v2.model.MetricAgentFilteringEntryType;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleCreateAttributes;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleCreateData;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleCreateRequest;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleMutationResponse;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createAgentFilteringRule", true);
    MetricsFilteringApi apiInstance = new MetricsFilteringApi(defaultClient);

    MetricAgentFilteringRuleCreateRequest body =
        new MetricAgentFilteringRuleCreateRequest()
            .data(
                new MetricAgentFilteringRuleCreateData()
                    .type(MetricAgentFilteringRuleType.METRIC_AGENT_FILTERING_RULES)
                    .attributes(
                        new MetricAgentFilteringRuleCreateAttributes()
                            .name("my-rule")
                            .entries(
                                Collections.singletonList(
                                    new MetricAgentFilteringEntryInput()
                                        .type(
                                            MetricAgentFilteringEntryType
                                                .METRIC_AGENT_FILTERING_PREFIXES)
                                        .value("myapp.")))));

    try {
      MetricAgentFilteringRuleMutationResponse result = apiInstance.createAgentFilteringRule(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricsFilteringApi#createAgentFilteringRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
