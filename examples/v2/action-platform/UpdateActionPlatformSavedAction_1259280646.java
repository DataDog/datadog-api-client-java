// Updating a saved action selects the resource by its path identifier

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ActionPlatformApi;
import com.datadog.api.client.v2.model.ActionPlatformSavedActionResponse;
import com.datadog.api.client.v2.model.ActionPlatformUpdateSavedActionRequest;
import com.datadog.api.client.v2.model.ActionPlatformUpdateSavedActionRequestAttributes;
import com.datadog.api.client.v2.model.ActionPlatformUpdateSavedActionRequestData;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    ActionPlatformApi apiInstance = new ActionPlatformApi(defaultClient);

    // there is a valid "saved_action" in the system
    String SAVED_ACTION_DATA_ID = System.getenv("SAVED_ACTION_DATA_ID");

    ActionPlatformUpdateSavedActionRequest body =
        new ActionPlatformUpdateSavedActionRequest()
            .data(
                new ActionPlatformUpdateSavedActionRequestData()
                    .id("00000000-0000-0000-0000-000000000000")
                    .type("saved_actions")
                    .attributes(
                        new ActionPlatformUpdateSavedActionRequestAttributes()
                            .name("Updated saved action exampleactionplatform")));

    try {
      ActionPlatformSavedActionResponse result =
          apiInstance.updateActionPlatformSavedAction(SAVED_ACTION_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling ActionPlatformApi#updateActionPlatformSavedAction");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
