// Update a permanent RUM retention filter returns "Updated" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.RumRetentionFiltersApi;
import com.datadog.api.client.v2.model.RUMCrossProductSamplingUpdate;
import com.datadog.api.client.v2.model.RUMPermanentRetentionFilterID;
import com.datadog.api.client.v2.model.RUMPermanentRetentionFilterResponse;
import com.datadog.api.client.v2.model.RUMPermanentRetentionFilterType;
import com.datadog.api.client.v2.model.RUMPermanentRetentionFilterUpdateAttributes;
import com.datadog.api.client.v2.model.RUMPermanentRetentionFilterUpdateData;
import com.datadog.api.client.v2.model.RUMPermanentRetentionFilterUpdateRequest;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    RumRetentionFiltersApi apiInstance = new RumRetentionFiltersApi(defaultClient);

    // there is a valid "rum_application" in the system
    UUID RUM_APPLICATION_DATA_ID = null;
    try {
      RUM_APPLICATION_DATA_ID = UUID.fromString(System.getenv("RUM_APPLICATION_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    RUMPermanentRetentionFilterUpdateRequest body =
        new RUMPermanentRetentionFilterUpdateRequest()
            .data(
                new RUMPermanentRetentionFilterUpdateData()
                    .id(RUMPermanentRetentionFilterID.SYNTHETICS_SESSIONS)
                    .type(RUMPermanentRetentionFilterType.PERMANENT_RETENTION_FILTERS)
                    .attributes(
                        new RUMPermanentRetentionFilterUpdateAttributes()
                            .crossProductSampling(
                                new RUMCrossProductSamplingUpdate()
                                    .traceEnabled(true)
                                    .traceSampleRate(25.0))));

    try {
      RUMPermanentRetentionFilterResponse result =
          apiInstance.updatePermanentRetentionFilter(
              RUM_APPLICATION_DATA_ID, RUMPermanentRetentionFilterID.SYNTHETICS_SESSIONS, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling RumRetentionFiltersApi#updatePermanentRetentionFilter");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
