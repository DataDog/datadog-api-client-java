// Create a Server filtering rule returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.MetricsFilteringApi;
import com.datadog.api.client.v2.model.MetricServerFilteringEntryInput;
import com.datadog.api.client.v2.model.MetricServerFilteringEntryType;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleCreateAttributes;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleCreateData;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleCreateRequest;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleMutationResponse;
import com.datadog.api.client.v2.model.MetricServerFilteringRuleType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createServerFilteringRule", true);
    MetricsFilteringApi apiInstance = new MetricsFilteringApi(defaultClient);

    MetricServerFilteringRuleCreateRequest body =
        new MetricServerFilteringRuleCreateRequest()
            .data(
                new MetricServerFilteringRuleCreateData()
                    .type(MetricServerFilteringRuleType.METRIC_SERVER_FILTERING_RULES)
                    .attributes(
                        new MetricServerFilteringRuleCreateAttributes()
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
          apiInstance.createServerFilteringRule(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricsFilteringApi#createServerFilteringRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
