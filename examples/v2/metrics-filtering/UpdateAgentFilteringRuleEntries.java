// Replace an Agent filtering rule returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.MetricsFilteringApi;
import com.datadog.api.client.v2.model.MetricAgentFilteringEntryInput;
import com.datadog.api.client.v2.model.MetricAgentFilteringEntryType;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleMutationResponse;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleReplaceAttributes;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleReplaceData;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleReplaceRequest;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateAgentFilteringRuleEntries", true);
    MetricsFilteringApi apiInstance = new MetricsFilteringApi(defaultClient);

    MetricAgentFilteringRuleReplaceRequest body =
        new MetricAgentFilteringRuleReplaceRequest()
            .data(
                new MetricAgentFilteringRuleReplaceData()
                    .type(MetricAgentFilteringRuleType.METRIC_AGENT_FILTERING_RULES)
                    .id("abc")
                    .attributes(
                        new MetricAgentFilteringRuleReplaceAttributes()
                            .name("my-rule")
                            .entries(
                                Collections.singletonList(
                                    new MetricAgentFilteringEntryInput()
                                        .type(
                                            MetricAgentFilteringEntryType
                                                .METRIC_AGENT_FILTERING_PREFIXES)
                                        .value("myapp.")))));

    try {
      MetricAgentFilteringRuleMutationResponse result =
          apiInstance.updateAgentFilteringRuleEntries("abc", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling MetricsFilteringApi#updateAgentFilteringRuleEntries");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
