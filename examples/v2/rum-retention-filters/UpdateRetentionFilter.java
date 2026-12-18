// Update a RUM retention filter returns "Updated" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.RumRetentionFiltersApi;
import com.datadog.api.client.v2.model.RUMRetentionFilterEventType;
import com.datadog.api.client.v2.model.RUMRetentionFilterResponse;
import com.datadog.api.client.v2.model.RUMRetentionFilterType;
import com.datadog.api.client.v2.model.RUMRetentionFilterUpdateAttributes;
import com.datadog.api.client.v2.model.RUMRetentionFilterUpdateData;
import com.datadog.api.client.v2.model.RUMRetentionFilterUpdateRequest;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    RumRetentionFiltersApi apiInstance = new RumRetentionFiltersApi(defaultClient);

    // there is a valid "rum_retention_filter" in the system
    String RUM_RETENTION_FILTER_DATA_ID = System.getenv("RUM_RETENTION_FILTER_DATA_ID");

    RUMRetentionFilterUpdateRequest body =
        new RUMRetentionFilterUpdateRequest()
            .data(
                new RUMRetentionFilterUpdateData()
                    .id(RUM_RETENTION_FILTER_DATA_ID)
                    .type(RUMRetentionFilterType.RETENTION_FILTERS)
                    .attributes(
                        new RUMRetentionFilterUpdateAttributes()
                            .name("Test updating retention filter")
                            .eventType(RUMRetentionFilterEventType.VIEW)
                            .query("view_query")
                            .sampleRate(100.0)
                            .enabled(true)));

    try {
      RUMRetentionFilterResponse result =
          apiInstance.updateRetentionFilter(
              UUID.fromString("15941ba1-e256-4701-9443-96c824b13e88"),
              RUM_RETENTION_FILTER_DATA_ID,
              body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling RumRetentionFiltersApi#updateRetentionFilter");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
