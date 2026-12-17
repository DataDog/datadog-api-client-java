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

    // there is a valid "rum_application" in the system
    UUID RUM_APPLICATION_DATA_ID = null;
    try {
      RUM_APPLICATION_DATA_ID = UUID.fromString(System.getenv("RUM_APPLICATION_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    RUMGeoIPProcessingUpdateRequest body =
        new RUMGeoIPProcessingUpdateRequest()
            .data(
                new RUMGeoIPProcessingUpdateData()
                    .attributes(
                        new RUMGeoIPProcessingUpdateAttributes().removeGeo(false).removeIp(true))
                    .id(RUM_APPLICATION_DATA_ID)
                    .type(RUMGeoIPProcessingType.RUM_GEOIP_PROCESSING));

    try {
      RUMGeoIPProcessingResponse result =
          apiInstance.updateRUMGeoIPProcessing(RUM_APPLICATION_DATA_ID, body);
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
