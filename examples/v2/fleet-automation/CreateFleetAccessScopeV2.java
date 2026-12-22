// Create an access scope returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.FleetAutomationApi;
import com.datadog.api.client.v2.model.FleetAccessScopeCreateAttributes;
import com.datadog.api.client.v2.model.FleetAccessScopeCreateData;
import com.datadog.api.client.v2.model.FleetAccessScopeCreateRequest;
import com.datadog.api.client.v2.model.FleetAccessScopeFeatures;
import com.datadog.api.client.v2.model.FleetAccessScopeResponse;
import com.datadog.api.client.v2.model.FleetAccessScopeType;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createFleetAccessScopeV2", true);
    FleetAutomationApi apiInstance = new FleetAutomationApi(defaultClient);

    FleetAccessScopeCreateRequest body =
        new FleetAccessScopeCreateRequest()
            .data(
                new FleetAccessScopeCreateData()
                    .attributes(
                        new FleetAccessScopeCreateAttributes()
                            .description("Test Example-Fleet-Automation scope")
                            .features(new FleetAccessScopeFeatures().configure(false).upgrade(true))
                            .query("env:prod AND service:example-fleet-automation"))
                    .type(FleetAccessScopeType.ACCESS_SCOPE));

    try {
      FleetAccessScopeResponse result = apiInstance.createFleetAccessScopeV2(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling FleetAutomationApi#createFleetAccessScopeV2");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
