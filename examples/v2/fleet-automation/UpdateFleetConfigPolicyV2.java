// Replace a configuration policy returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.FleetAutomationApi;
import com.datadog.api.client.v2.model.FleetConfigPolicyV2ResourceType;
import com.datadog.api.client.v2.model.FleetConfigPolicyV2Status;
import com.datadog.api.client.v2.model.FleetConfigPolicyV2UpdateAttributes;
import com.datadog.api.client.v2.model.FleetConfigPolicyV2UpdateData;
import com.datadog.api.client.v2.model.FleetConfigPolicyV2UpdateRequest;
import com.datadog.api.client.v2.model.FleetConfigPolicyV2WriteResponse;
import java.util.Arrays;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateFleetConfigPolicyV2", true);
    FleetAutomationApi apiInstance = new FleetAutomationApi(defaultClient);

    // there is a valid "fleet_config_policy" in the system
    String FLEET_CONFIG_POLICY_ID = System.getenv("FLEET_CONFIG_POLICY_ID");

    FleetConfigPolicyV2UpdateRequest body =
        new FleetConfigPolicyV2UpdateRequest()
            .data(
                new FleetConfigPolicyV2UpdateData()
                    .attributes(
                        new FleetConfigPolicyV2UpdateAttributes()
                            .configOperations(
                                """
[{"file_op":"merge-patch","file_path":"/datadog.yaml","patch":{"tags":["env:prod","updated:true"]}}]
""")
                            .description("Updated configuration policy")
                            .name("Updated Example-Fleet-Automation policy")
                            .query("env:prod AND service:example-fleet-automation")
                            .status(FleetConfigPolicyV2Status.INACTIVE)
                            .tags(Arrays.asList("team:fleet", "updated:true"))
                            .version(1L))
                    .id(FLEET_CONFIG_POLICY_ID)
                    .type(FleetConfigPolicyV2ResourceType.CONFIG_POLICY));

    try {
      FleetConfigPolicyV2WriteResponse result =
          apiInstance.updateFleetConfigPolicyV2(FLEET_CONFIG_POLICY_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling FleetAutomationApi#updateFleetConfigPolicyV2");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
