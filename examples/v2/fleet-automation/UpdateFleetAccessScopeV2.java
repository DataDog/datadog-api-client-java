// Update an access scope returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.FleetAutomationApi;
import com.datadog.api.client.v2.model.FleetAccessScopeFeatures;
import com.datadog.api.client.v2.model.FleetAccessScopeResponse;
import com.datadog.api.client.v2.model.FleetAccessScopeType;
import com.datadog.api.client.v2.model.FleetAccessScopeUpdateAttributes;
import com.datadog.api.client.v2.model.FleetAccessScopeUpdateData;
import com.datadog.api.client.v2.model.FleetAccessScopeUpdateRequest;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateFleetAccessScopeV2", true);
    FleetAutomationApi apiInstance = new FleetAutomationApi(defaultClient);

    // there is a valid "fleet_access_scope" in the system
    UUID FLEET_ACCESS_SCOPE_ID = null;
    try {
      FLEET_ACCESS_SCOPE_ID = UUID.fromString(System.getenv("FLEET_ACCESS_SCOPE_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    FleetAccessScopeUpdateRequest body =
        new FleetAccessScopeUpdateRequest()
            .data(
                new FleetAccessScopeUpdateData()
                    .attributes(
                        new FleetAccessScopeUpdateAttributes()
                            .features(new FleetAccessScopeFeatures().configure(true)))
                    .type(FleetAccessScopeType.ACCESS_SCOPE));

    try {
      FleetAccessScopeResponse result =
          apiInstance.updateFleetAccessScopeV2(FLEET_ACCESS_SCOPE_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling FleetAutomationApi#updateFleetAccessScopeV2");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
