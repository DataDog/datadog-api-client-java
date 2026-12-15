// Update GeoIP processing configuration returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.RumApi;
import com.datadog.api.client.v2.model.RUMGeoIPProcessingResponse;
import com.datadog.api.client.v2.model.RUMGeoIPProcessingType;
import com.datadog.api.client.v2.model.RUMGeoIPProcessingUpdateAttributes;
import com.datadog.api.client.v2.model.RUMGeoIPProcessingUpdateData;
import com.datadog.api.client.v2.model.RUMGeoIPProcessingUpdateRequest;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    RumApi apiInstance = new RumApi(defaultClient);

    RUMGeoIPProcessingUpdateRequest body =
        new RUMGeoIPProcessingUpdateRequest()
            .data(
                new RUMGeoIPProcessingUpdateData()
                    .attributes(
                        new RUMGeoIPProcessingUpdateAttributes().removeGeo(false).removeIp(true))
                    .id(UUID.fromString("abcd1234-0000-0000-abcd-1234abcd5678"))
                    .type(RUMGeoIPProcessingType.RUM_GEOIP_PROCESSING));

    try {
      RUMGeoIPProcessingResponse result =
          apiInstance.updateRUMGeoIPProcessing(
              UUID.fromString("9b1deb4d-3b7d-4bad-9bdd-2b0d7b3dcb6d"), body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling RumApi#updateRUMGeoIPProcessing");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
