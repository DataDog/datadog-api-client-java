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
                    .id(UUID.fromString("15941ba1-e256-4701-9443-96c824b13e88"))
                    .type(RUMGeoIPProcessingType.RUM_GEOIP_PROCESSING));

    try {
      RUMGeoIPProcessingResponse result =
          apiInstance.updateRUMGeoIPProcessing(
              UUID.fromString("15941ba1-e256-4701-9443-96c824b13e88"), body);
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
