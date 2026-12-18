// Order RUM retention filters returns "Ordered" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.RumRetentionFiltersApi;
import com.datadog.api.client.v2.model.RUMRetentionFilterType;
import com.datadog.api.client.v2.model.RUMRetentionFiltersOrderData;
import com.datadog.api.client.v2.model.RUMRetentionFiltersOrderRequest;
import com.datadog.api.client.v2.model.RUMRetentionFiltersOrderResponse;
import java.util.Arrays;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    RumRetentionFiltersApi apiInstance = new RumRetentionFiltersApi(defaultClient);

    // there is a valid "rum_retention_filter" in the system
    String RUM_RETENTION_FILTER_DATA_ID = System.getenv("RUM_RETENTION_FILTER_DATA_ID");

    RUMRetentionFiltersOrderRequest body =
        new RUMRetentionFiltersOrderRequest()
            .data(
                Arrays.asList(
                    new RUMRetentionFiltersOrderData()
                        .type(RUMRetentionFilterType.RETENTION_FILTERS)
                        .id("default_sessions"),
                    new RUMRetentionFiltersOrderData()
                        .type(RUMRetentionFilterType.RETENTION_FILTERS)
                        .id(RUM_RETENTION_FILTER_DATA_ID),
                    new RUMRetentionFiltersOrderData()
                        .type(RUMRetentionFilterType.RETENTION_FILTERS)
                        .id("default_errors")));

    try {
      RUMRetentionFiltersOrderResponse result =
          apiInstance.orderRetentionFilters(
              UUID.fromString("15941ba1-e256-4701-9443-96c824b13e88"), body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling RumRetentionFiltersApi#orderRetentionFilters");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
