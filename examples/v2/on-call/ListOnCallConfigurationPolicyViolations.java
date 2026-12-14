// List violations of an On-Call configuration policy returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.OnCallApi;
import com.datadog.api.client.v2.model.ConfigurationPolicyViolationGroupsResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.listOnCallConfigurationPolicyViolations", true);
    OnCallApi apiInstance = new OnCallApi(defaultClient);

    try {
      ConfigurationPolicyViolationGroupsResponse result =
          apiInstance.listOnCallConfigurationPolicyViolations(
              "3f2c9c3e-5f5b-4c8f-9a5e-2f0e7b0d1a11");
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling OnCallApi#listOnCallConfigurationPolicyViolations");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
