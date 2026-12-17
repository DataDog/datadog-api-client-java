// Create a cloud integration account returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.CloudIntegrationsApi;
import com.datadog.api.client.v2.model.CloudIntegrationAccountCreateAttributes;
import com.datadog.api.client.v2.model.CloudIntegrationAccountCreateData;
import com.datadog.api.client.v2.model.CloudIntegrationAccountCreateRequest;
import com.datadog.api.client.v2.model.CloudIntegrationAccountResponse;
import com.datadog.api.client.v2.model.CloudIntegrationAccountType;
import java.util.Map;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createCloudIntegrationAccount", true);
    CloudIntegrationsApi apiInstance = new CloudIntegrationsApi(defaultClient);

    CloudIntegrationAccountCreateRequest body =
        new CloudIntegrationAccountCreateRequest()
            .data(
                new CloudIntegrationAccountCreateData()
                    .attributes(
                        new CloudIntegrationAccountCreateAttributes()
                            .name("nebius-prod")
                            .settings(Map.ofEntries(Map.entry("region", "us-1")))
                            .secrets(Map.ofEntries(Map.entry("access_token", "my-access-token"))))
                    .type(CloudIntegrationAccountType.ACCOUNT));

    try {
      CloudIntegrationAccountResponse result =
          apiInstance.createCloudIntegrationAccount("nebius-cloud", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling CloudIntegrationsApi#createCloudIntegrationAccount");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
