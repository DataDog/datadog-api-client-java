// Get a RUM retention quota configuration returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.RumRetentionQuotasApi;
import com.datadog.api.client.v2.model.RUMRetentionQuotaConfigResponse;
import com.datadog.api.client.v2.model.RUMRetentionQuotaScopeType;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    RumRetentionQuotasApi apiInstance = new RumRetentionQuotasApi(defaultClient);

    // there is a valid "rum_application" in the system
    UUID RUM_APPLICATION_DATA_ID = null;
    try {
      RUM_APPLICATION_DATA_ID = UUID.fromString(System.getenv("RUM_APPLICATION_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    try {
      RUMRetentionQuotaConfigResponse result =
          apiInstance.getRUMQuotaConfig(
              RUMRetentionQuotaScopeType.APPLICATION, RUM_APPLICATION_DATA_ID);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling RumRetentionQuotasApi#getRUMQuotaConfig");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
