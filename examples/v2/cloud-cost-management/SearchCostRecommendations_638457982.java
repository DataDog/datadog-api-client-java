// Search cost recommendations returns "OK" response with pagination

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.PaginationIterable;
import com.datadog.api.client.v2.api.CloudCostManagementApi;
import com.datadog.api.client.v2.model.CostRecommendationData;
import com.datadog.api.client.v2.model.RecommendationsFilterRequest;
import com.datadog.api.client.v2.model.RecommendationsFilterRequestData;
import com.datadog.api.client.v2.model.RecommendationsFilterRequestDataAttributes;
import com.datadog.api.client.v2.model.RecommendationsFilterRequestDataType;
import com.datadog.api.client.v2.model.RecommendationsFilterRequestScope;
import com.datadog.api.client.v2.model.RecommendationsFilterRequestSortItems;
import java.util.Arrays;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.searchCostRecommendations", true);
    CloudCostManagementApi apiInstance = new CloudCostManagementApi(defaultClient);

    RecommendationsFilterRequest body =
        new RecommendationsFilterRequest()
            .data(
                new RecommendationsFilterRequestData()
                    .attributes(
                        new RecommendationsFilterRequestDataAttributes()
                            .projection(Arrays.asList("@recommender.id", "env"))
                            .scope(RecommendationsFilterRequestScope.CCM)
                            .sort(
                                Collections.singletonList(
                                    new RecommendationsFilterRequestSortItems()
                                        .expression("@potential_daily_savings")
                                        .order("DESC"))))
                    .id("@resource_table:aws_ec2_instance")
                    .type(RecommendationsFilterRequestDataType.RECOMMENDATIONS_FILTER));

    try {
      PaginationIterable<CostRecommendationData> iterable =
          apiInstance.searchCostRecommendationsWithPagination(body);

      for (CostRecommendationData item : iterable) {
        System.out.println(item);
      }
    } catch (RuntimeException e) {
      System.err.println(
          "Exception when calling CloudCostManagementApi#searchCostRecommendationsWithPagination");
      System.err.println("Reason: " + e.getMessage());
      e.printStackTrace();
    }
  }
}
