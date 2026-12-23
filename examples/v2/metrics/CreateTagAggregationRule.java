// Create a tag aggregation rule returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.MetricsApi;
import com.datadog.api.client.v2.model.MetricTagAggregationRuleCreateAttributes;
import com.datadog.api.client.v2.model.MetricTagAggregationRuleCreateData;
import com.datadog.api.client.v2.model.MetricTagAggregationRuleCreateRequest;
import com.datadog.api.client.v2.model.MetricTagAggregationRuleMutationResponse;
import com.datadog.api.client.v2.model.MetricTagAggregationRuleType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createTagAggregationRule", true);
    MetricsApi apiInstance = new MetricsApi(defaultClient);

    MetricTagAggregationRuleCreateRequest body =
        new MetricTagAggregationRuleCreateRequest()
            .data(
                new MetricTagAggregationRuleCreateData()
                    .type(MetricTagAggregationRuleType.METRIC_TAG_AGGREGATION_RULES)
                    .attributes(
                        new MetricTagAggregationRuleCreateAttributes()
                            .ruleName("my-rule")
                            .metricNames(Collections.singletonList("my.metric"))));

    try {
      MetricTagAggregationRuleMutationResponse result = apiInstance.createTagAggregationRule(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricsApi#createTagAggregationRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
