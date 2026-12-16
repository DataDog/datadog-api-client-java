// Create a configuration policy returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.FleetAutomationApi;
import com.datadog.api.client.v2.model.FleetConfigPolicyV2CreateAttributes;
import com.datadog.api.client.v2.model.FleetConfigPolicyV2CreateData;
import com.datadog.api.client.v2.model.FleetConfigPolicyV2CreateRequest;
import com.datadog.api.client.v2.model.FleetConfigPolicyV2ResourceType;
import com.datadog.api.client.v2.model.FleetConfigPolicyV2Status;
import com.datadog.api.client.v2.model.FleetConfigPolicyV2WriteResponse;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createFleetConfigPolicyV2", true);
    FleetAutomationApi apiInstance = new FleetAutomationApi(defaultClient);

    FleetConfigPolicyV2CreateRequest body =
        new FleetConfigPolicyV2CreateRequest()
            .data(
                new FleetConfigPolicyV2CreateData()
                    .attributes(
                        new FleetConfigPolicyV2CreateAttributes()
                            .configOperations(
                                """
[{"file_op":"merge-patch","file_path":"/datadog.yaml","patch":{"tags":["env:prod"]}}]
""")
                            .description("Configuration policy created by BDD test")
                            .name("Test Example-Fleet-Automation policy")
                            .query("env:prod AND service:example-fleet-automation")
                            .status(FleetConfigPolicyV2Status.INACTIVE)
                            .tags(Collections.singletonList("team:fleet")))
                    .type(FleetConfigPolicyV2ResourceType.CONFIG_POLICY));

    try {
      FleetConfigPolicyV2WriteResponse result = apiInstance.createFleetConfigPolicyV2(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling FleetAutomationApi#createFleetConfigPolicyV2");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
