// ListActionPlatformSavedActions returns a collection

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ActionPlatformApi;
import com.datadog.api.client.v2.model.ActionPlatformSavedActionsResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    ActionPlatformApi apiInstance = new ActionPlatformApi(defaultClient);

    try {
      ActionPlatformSavedActionsResponse result = apiInstance.listActionPlatformSavedActions();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ActionPlatformApi#listActionPlatformSavedActions");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
