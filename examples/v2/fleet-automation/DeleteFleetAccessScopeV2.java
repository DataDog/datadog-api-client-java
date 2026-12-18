// Delete an access scope returns "No Content" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.FleetAutomationApi;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.deleteFleetAccessScopeV2", true);
    FleetAutomationApi apiInstance = new FleetAutomationApi(defaultClient);

    // there is a valid "fleet_access_scope" in the system
    UUID FLEET_ACCESS_SCOPE_ID = null;
    try {
      FLEET_ACCESS_SCOPE_ID = UUID.fromString(System.getenv("FLEET_ACCESS_SCOPE_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    try {
      apiInstance.deleteFleetAccessScopeV2(FLEET_ACCESS_SCOPE_ID);
    } catch (ApiException e) {
      System.err.println("Exception when calling FleetAutomationApi#deleteFleetAccessScopeV2");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
