// Delete a configuration policy returns "No Content" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.FleetAutomationApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.deleteFleetConfigPolicyV2", true);
    FleetAutomationApi apiInstance = new FleetAutomationApi(defaultClient);

    // there is a valid "fleet_config_policy" in the system
    String FLEET_CONFIG_POLICY_ID = System.getenv("FLEET_CONFIG_POLICY_ID");

    try {
      apiInstance.deleteFleetConfigPolicyV2(FLEET_CONFIG_POLICY_ID);
    } catch (ApiException e) {
      System.err.println("Exception when calling FleetAutomationApi#deleteFleetConfigPolicyV2");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
