// Confirm deletion of an AI Gateway provider returns "No Content" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.AiGatewayApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.confirmAIGatewayProviderDeletion", true);
    AiGatewayApi apiInstance = new AiGatewayApi(defaultClient);

    try {
      apiInstance.confirmAIGatewayProviderDeletion(
          42L, "9f559a18c6d29eaf4071b8632520d4bee834f76fc54b873a8b5d037505e7bc16");
    } catch (ApiException e) {
      System.err.println("Exception when calling AiGatewayApi#confirmAIGatewayProviderDeletion");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
