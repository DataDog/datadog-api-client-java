// Update a tag aggregation rule returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.MetricsApi;
import com.datadog.api.client.v2.model.MetricTagAggregationRuleMutationResponse;
import com.datadog.api.client.v2.model.MetricTagAggregationRuleType;
import com.datadog.api.client.v2.model.MetricTagAggregationRuleUpdateAttributes;
import com.datadog.api.client.v2.model.MetricTagAggregationRuleUpdateData;
import com.datadog.api.client.v2.model.MetricTagAggregationRuleUpdateRequest;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateTagAggregationRule", true);
    MetricsApi apiInstance = new MetricsApi(defaultClient);

    MetricTagAggregationRuleUpdateRequest body =
        new MetricTagAggregationRuleUpdateRequest()
            .data(
                new MetricTagAggregationRuleUpdateData()
                    .type(MetricTagAggregationRuleType.METRIC_TAG_AGGREGATION_RULES)
                    .id("abc")
                    .attributes(
                        new MetricTagAggregationRuleUpdateAttributes()
                            .ruleName("my-rule")
                            .metricsToAdd(Collections.singletonList("my.metric"))
                            .metricsToRemove(Collections.singletonList("my.other.metric"))));

    try {
      MetricTagAggregationRuleMutationResponse result =
          apiInstance.updateTagAggregationRule("id", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricsApi#updateTagAggregationRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
