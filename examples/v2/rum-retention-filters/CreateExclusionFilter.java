// Create a RUM exclusion filter returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.RumRetentionFiltersApi;
import com.datadog.api.client.v2.model.RUMExclusionFilterCreateAttributes;
import com.datadog.api.client.v2.model.RUMExclusionFilterCreateData;
import com.datadog.api.client.v2.model.RUMExclusionFilterCreateRequest;
import com.datadog.api.client.v2.model.RUMExclusionFilterEventType;
import com.datadog.api.client.v2.model.RUMExclusionFilterResponse;
import com.datadog.api.client.v2.model.RUMExclusionFilterType;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    RumRetentionFiltersApi apiInstance = new RumRetentionFiltersApi(defaultClient);

    RUMExclusionFilterCreateRequest body =
        new RUMExclusionFilterCreateRequest()
            .data(
                new RUMExclusionFilterCreateData()
                    .type(RUMExclusionFilterType.EXCLUSION_FILTERS)
                    .attributes(
                        new RUMExclusionFilterCreateAttributes()
                            .name("Example-RUM-Retention-Filter")
                            .enabled(true)
                            .eventType(RUMExclusionFilterEventType.ERROR)
                            .query("@error.message:*extension*")));

    try {
      RUMExclusionFilterResponse result =
          apiInstance.createExclusionFilter(
              UUID.fromString("a33671aa-24fd-4dcd-ba4b-5bbdbafe7690"), body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling RumRetentionFiltersApi#createExclusionFilter");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
