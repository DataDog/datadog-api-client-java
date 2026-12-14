// Create or update a RUM retention quota config returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.RumRetentionQuotasApi;
import com.datadog.api.client.v2.model.RUMRetentionQuotaConfigResponse;
import com.datadog.api.client.v2.model.RUMRetentionQuotaConfigType;
import com.datadog.api.client.v2.model.RUMRetentionQuotaConfigUpdateAttributes;
import com.datadog.api.client.v2.model.RUMRetentionQuotaConfigUpdateData;
import com.datadog.api.client.v2.model.RUMRetentionQuotaConfigUpdateRequest;
import com.datadog.api.client.v2.model.RUMRetentionQuotaCustomConfig;
import com.datadog.api.client.v2.model.RUMRetentionQuotaMode;
import com.datadog.api.client.v2.model.RUMRetentionQuotaReachedAction;
import com.datadog.api.client.v2.model.RUMRetentionQuotaScopeType;
import com.datadog.api.client.v2.model.RUMRetentionQuotaWindowType;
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

    RUMRetentionQuotaConfigUpdateRequest body =
        new RUMRetentionQuotaConfigUpdateRequest()
            .data(
                new RUMRetentionQuotaConfigUpdateData()
                    .attributes(
                        new RUMRetentionQuotaConfigUpdateAttributes()
                            .custom(
                                new RUMRetentionQuotaCustomConfig()
                                    .dailyResetTime("08:00")
                                    .dailyResetTimezone("+09:00")
                                    .quotaReachedAction(RUMRetentionQuotaReachedAction.STOP)
                                    .sessionLimit(1000000L)
                                    .windowType(RUMRetentionQuotaWindowType.DAILY))
                            .mode(RUMRetentionQuotaMode.CUSTOM))
                    .id(RUM_APPLICATION_DATA_ID)
                    .type(RUMRetentionQuotaConfigType.RUM_QUOTA_CONFIG));

    try {
      RUMRetentionQuotaConfigResponse result =
          apiInstance.upsertRUMQuotaConfig(
              RUMRetentionQuotaScopeType.APPLICATION, RUM_APPLICATION_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling RumRetentionQuotasApi#upsertRUMQuotaConfig");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
