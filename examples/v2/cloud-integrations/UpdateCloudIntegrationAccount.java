// Update a cloud integration account returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.CloudIntegrationsApi;
import com.datadog.api.client.v2.model.CloudIntegrationAccountResponse;
import com.datadog.api.client.v2.model.CloudIntegrationAccountType;
import com.datadog.api.client.v2.model.CloudIntegrationAccountUpdateAttributes;
import com.datadog.api.client.v2.model.CloudIntegrationAccountUpdateData;
import com.datadog.api.client.v2.model.CloudIntegrationAccountUpdateRequest;
import java.util.Map;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateCloudIntegrationAccount", true);
    CloudIntegrationsApi apiInstance = new CloudIntegrationsApi(defaultClient);

    CloudIntegrationAccountUpdateRequest body =
        new CloudIntegrationAccountUpdateRequest()
            .data(
                new CloudIntegrationAccountUpdateData()
                    .attributes(
                        new CloudIntegrationAccountUpdateAttributes()
                            .name("nebius-prod-renamed")
                            .settings(Map.ofEntries(Map.entry("region", "us-1")))
                            .secrets(Map.ofEntries(Map.entry("access_token", "my-access-token"))))
                    .id("1af25599-a5ca-4885-9aca-f4b7ee3f7e01")
                    .type(CloudIntegrationAccountType.ACCOUNT));

    try {
      CloudIntegrationAccountResponse result =
          apiInstance.updateCloudIntegrationAccount("nebius-cloud", "account_id", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling CloudIntegrationsApi#updateCloudIntegrationAccount");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
