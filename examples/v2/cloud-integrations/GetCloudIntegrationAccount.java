// Get a cloud integration account returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.CloudIntegrationsApi;
import com.datadog.api.client.v2.model.CloudIntegrationAccountResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.getCloudIntegrationAccount", true);
    CloudIntegrationsApi apiInstance = new CloudIntegrationsApi(defaultClient);

    try {
      CloudIntegrationAccountResponse result =
          apiInstance.getCloudIntegrationAccount("nebius-cloud", "account_id");
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling CloudIntegrationsApi#getCloudIntegrationAccount");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
