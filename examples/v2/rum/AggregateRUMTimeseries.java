// Aggregate RUM session timeseries returns "Successful response" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.RumApi;
import com.datadog.api.client.v2.model.RUMTimeseriesAggregateResponse;
import com.datadog.api.client.v2.model.RUMTimeseriesAggregation;
import com.datadog.api.client.v2.model.RUMTimeseriesName;
import java.util.Arrays;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    RumApi apiInstance = new RumApi(defaultClient);

    try {
      RUMTimeseriesAggregateResponse result =
          apiInstance.aggregateRUMTimeseries(
              UUID.fromString("2e3e5d49-2833-4fdf-944d-dc73cd6676c8"),
              UUID.fromString("134f6c05-7da5-42bf-93d6-5f8f17166b21"),
              RUMTimeseriesName.CPU,
              1785924000000L,
              1785924001000L,
              Arrays.asList(RUMTimeseriesAggregation.MIN, RUMTimeseriesAggregation.MAX));
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling RumApi#aggregateRUMTimeseries");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
