// Delete a saved action returns "No Content" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ActionPlatformApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    ActionPlatformApi apiInstance = new ActionPlatformApi(defaultClient);

    // there is a valid "saved_action" in the system
    String SAVED_ACTION_DATA_ID = System.getenv("SAVED_ACTION_DATA_ID");

    try {
      apiInstance.deleteActionPlatformSavedAction(SAVED_ACTION_DATA_ID);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling ActionPlatformApi#deleteActionPlatformSavedAction");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
