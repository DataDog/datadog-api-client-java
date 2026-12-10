// Aggregate cost recommendations returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.CloudCostManagementApi;
import com.datadog.api.client.v2.model.QuerySortOrder;
import com.datadog.api.client.v2.model.RecommendationsAggregateCompute;
import com.datadog.api.client.v2.model.RecommendationsAggregateFunction;
import com.datadog.api.client.v2.model.RecommendationsAggregateGroupBy;
import com.datadog.api.client.v2.model.RecommendationsAggregateRequest;
import com.datadog.api.client.v2.model.RecommendationsAggregateRequestAttributes;
import com.datadog.api.client.v2.model.RecommendationsAggregateRequestData;
import com.datadog.api.client.v2.model.RecommendationsAggregateRequestDataType;
import com.datadog.api.client.v2.model.RecommendationsAggregateResponse;
import com.datadog.api.client.v2.model.RecommendationsAggregateSort;
import com.datadog.api.client.v2.model.RecommendationsAggregateSortType;
import java.util.Arrays;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.aggregateCostRecommendations", true);
    CloudCostManagementApi apiInstance = new CloudCostManagementApi(defaultClient);

    RecommendationsAggregateRequest body =
        new RecommendationsAggregateRequest()
            .data(
                new RecommendationsAggregateRequestData()
                    .attributes(
                        new RecommendationsAggregateRequestAttributes()
                            .computes(
                                Arrays.asList(
                                    new RecommendationsAggregateCompute()
                                        .aggregation(RecommendationsAggregateFunction.SUM)
                                        .expression("@potential_daily_savings")
                                        .output("savings"),
                                    new RecommendationsAggregateCompute()
                                        .aggregation(RecommendationsAggregateFunction.COUNT)
                                        .output("recs")))
                            .filter("@status:Open")
                            .groupBy(
                                Arrays.asList(
                                    new RecommendationsAggregateGroupBy()
                                        .expression("@cloud_provider")
                                        .limit(5L)
                                        .sort(
                                            new RecommendationsAggregateSort()
                                                .aggregation(RecommendationsAggregateFunction.SUM)
                                                .expression("@potential_daily_savings")
                                                .order(QuerySortOrder.DESC)
                                                .type(RecommendationsAggregateSortType.MEASURE)),
                                    new RecommendationsAggregateGroupBy()
                                        .expression("@resource_type")
                                        .limit(20L)
                                        .sort(
                                            new RecommendationsAggregateSort()
                                                .aggregation(RecommendationsAggregateFunction.SUM)
                                                .expression("@potential_daily_savings")
                                                .order(QuerySortOrder.DESC)
                                                .type(RecommendationsAggregateSortType.MEASURE)))))
                    .type(
                        RecommendationsAggregateRequestDataType.RECOMMENDATIONS_AGGREGATE_REQUEST));

    try {
      RecommendationsAggregateResponse result = apiInstance.aggregateCostRecommendations(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling CloudCostManagementApi#aggregateCostRecommendations");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
