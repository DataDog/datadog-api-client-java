// List configuration policies a user violates returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.OnCallApi;
import com.datadog.api.client.v2.model.ConfigurationPoliciesResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled(
        "v2.listOnCallUserConfigurationPolicyViolations", true);
    OnCallApi apiInstance = new OnCallApi(defaultClient);

    try {
      ConfigurationPoliciesResponse result =
          apiInstance.listOnCallUserConfigurationPolicyViolations(
              "00000000-0000-0000-0000-000000000000");
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling OnCallApi#listOnCallUserConfigurationPolicyViolations");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
