// Update an Agent filtering rule returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.MetricsFilteringApi;
import com.datadog.api.client.v2.model.MetricAgentFilteringEntryInput;
import com.datadog.api.client.v2.model.MetricAgentFilteringEntryType;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleMutationResponse;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleType;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleUpdateAttributes;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleUpdateData;
import com.datadog.api.client.v2.model.MetricAgentFilteringRuleUpdateRequest;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateAgentFilteringRule", true);
    MetricsFilteringApi apiInstance = new MetricsFilteringApi(defaultClient);

    MetricAgentFilteringRuleUpdateRequest body =
        new MetricAgentFilteringRuleUpdateRequest()
            .data(
                new MetricAgentFilteringRuleUpdateData()
                    .type(MetricAgentFilteringRuleType.METRIC_AGENT_FILTERING_RULES)
                    .id("abc")
                    .attributes(
                        new MetricAgentFilteringRuleUpdateAttributes()
                            .name("my-rule")
                            .entriesToAdd(
                                Collections.singletonList(
                                    new MetricAgentFilteringEntryInput()
                                        .type(
                                            MetricAgentFilteringEntryType
                                                .METRIC_AGENT_FILTERING_PREFIXES)
                                        .value("myapp.")))
                            .entriesToRemove(
                                Collections.singletonList(
                                    new MetricAgentFilteringEntryInput()
                                        .type(
                                            MetricAgentFilteringEntryType
                                                .METRIC_AGENT_FILTERING_PREFIXES)
                                        .value("myapp.")))));

    try {
      MetricAgentFilteringRuleMutationResponse result =
          apiInstance.updateAgentFilteringRule("abc", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricsFilteringApi#updateAgentFilteringRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
