// Update percentile aggregations returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.MetricsApi;
import com.datadog.api.client.v2.model.MetricPercentileAggregationRequest;
import com.datadog.api.client.v2.model.MetricPercentileAggregationRequestAttributes;
import com.datadog.api.client.v2.model.MetricPercentileAggregationRequestData;
import com.datadog.api.client.v2.model.MetricPercentileAggregationResponse;
import com.datadog.api.client.v2.model.MetricPercentileAggregationType;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    MetricsApi apiInstance = new MetricsApi(defaultClient);

    MetricPercentileAggregationRequest body =
        new MetricPercentileAggregationRequest()
            .data(
                new MetricPercentileAggregationRequestData()
                    .attributes(new MetricPercentileAggregationRequestAttributes().enabled(true))
                    .type(MetricPercentileAggregationType.PERCENTILE_AGGREGATIONS));

    try {
      MetricPercentileAggregationResponse result =
          apiInstance.updateMetricPercentileAggregations("dist.http.endpoint.request", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MetricsApi#updateMetricPercentileAggregations");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
