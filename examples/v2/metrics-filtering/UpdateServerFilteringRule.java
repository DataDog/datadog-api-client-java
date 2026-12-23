// Update a Server filtering rule returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.MetricsFilteringApi;
import com.datadog.api.client.v2.model.MetricServerFilteringEntryInput;
import com.datadog.api.client.v2.model.MetricServerFilteringEntryType;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleMutationResponse;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleType;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleUpdateAttributes;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleUpdateData;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleUpdateRequest;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateServerFilteringRule", true);
    MetricsFilteringApi apiInstance = new MetricsFilteringApi(defaultClient);

    MetricServerFilteringRuleUpdateRequest body =
        new MetricServerFilteringRuleUpdateRequest()
            .data(
                new MetricServerFilteringRuleUpdateData()
                    .type(MetricServerFilteringRuleType.METRIC_SERVER_FILTERING_RULES)
                    .id("550e8400-e29b-41d4-a716-446655440000")
                    .attributes(
                        new MetricServerFilteringRuleUpdateAttributes()
                            .name("my-rule")
                            .entriesToAdd(
                                Collections.singletonList(
                                    new MetricServerFilteringEntryInput()
                                        .type(
                                            MetricServerFilteringEntryType
                                                .METRIC_SERVER_FILTERING_PREFIXES)
                                        .value("myapp.")))
                            .entriesToRemove(
                                Collections.singletonList(
                                    new MetricServerFilteringEntryInput()
                                        .type(
                                            MetricServerFilteringEntryType
                                                .METRIC_SERVER_FILTERING_PREFIXES)
                                        .value("myapp.")))));

    try {
      MetricServerFilteringRuleMutationResponse result =
          apiInstance.updateServerFilteringRule("550e8400-e29b-41d4-a716-446655440000", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricsFilteringApi#updateServerFilteringRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
