// Replace a Server filtering rule returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.MetricsFilteringApi;
import com.datadog.api.client.v2.model.MetricServerFilteringEntryInput;
import com.datadog.api.client.v2.model.MetricServerFilteringEntryType;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleMutationResponse;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleReplaceAttributes;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleReplaceData;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleReplaceRequest;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateServerFilteringRuleEntries", true);
    MetricsFilteringApi apiInstance = new MetricsFilteringApi(defaultClient);

    MetricServerFilteringRuleReplaceRequest body =
        new MetricServerFilteringRuleReplaceRequest()
            .data(
                new MetricServerFilteringRuleReplaceData()
                    .type(MetricServerFilteringRuleType.METRIC_SERVER_FILTERING_RULES)
                    .id("550e8400-e29b-41d4-a716-446655440000")
                    .attributes(
                        new MetricServerFilteringRuleReplaceAttributes()
                            .name("my-rule")
                            .entries(
                                Collections.singletonList(
                                    new MetricServerFilteringEntryInput()
                                        .type(
                                            MetricServerFilteringEntryType
                                                .METRIC_SERVER_FILTERING_PREFIXES)
                                        .value("myapp.")))));

    try {
      MetricServerFilteringRuleMutationResponse result =
          apiInstance.updateServerFilteringRuleEntries(
              "550e8400-e29b-41d4-a716-446655440000", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling MetricsFilteringApi#updateServerFilteringRuleEntries");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
