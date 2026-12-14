// Delete an On-Call configuration policy returns "No Content" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.OnCallApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.deleteOnCallConfigurationPolicy", true);
    OnCallApi apiInstance = new OnCallApi(defaultClient);

    try {
      apiInstance.deleteOnCallConfigurationPolicy("3f2c9c3e-5f5b-4c8f-9a5e-2f0e7b0d1a11");
    } catch (ApiException e) {
      System.err.println("Exception when calling OnCallApi#deleteOnCallConfigurationPolicy");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
