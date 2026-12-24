// Create a saved action returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ActionPlatformApi;
import com.datadog.api.client.v2.model.ActionPlatformCreateSavedActionRequest;
import com.datadog.api.client.v2.model.ActionPlatformCreateSavedActionRequestAttributes;
import com.datadog.api.client.v2.model.ActionPlatformCreateSavedActionRequestData;
import com.datadog.api.client.v2.model.ActionPlatformSavedActionAttributesVisibility;
import com.datadog.api.client.v2.model.ActionPlatformSavedActionInput;
import com.datadog.api.client.v2.model.ActionPlatformSavedActionRequestSnippet;
import com.datadog.api.client.v2.model.ActionPlatformSavedActionResponse;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    ActionPlatformApi apiInstance = new ActionPlatformApi(defaultClient);

    ActionPlatformCreateSavedActionRequest body =
        new ActionPlatformCreateSavedActionRequest()
            .data(
                new ActionPlatformCreateSavedActionRequestData()
                    .attributes(
                        new ActionPlatformCreateSavedActionRequestAttributes()
                            .actionDisplayName("HTTP request")
                            .actionFqn("com.datadoghq.http.request")
                            .description("example")
                            .name("HTTP request")
                            .snippetData(
                                new ActionPlatformSavedActionRequestSnippet()
                                    .actionInputs(
                                        Collections.singletonList(
                                            new ActionPlatformSavedActionInput().name("url")))
                                    .connectionId("example"))
                            .visibility(ActionPlatformSavedActionAttributesVisibility.USER))
                    .type("snippets"));

    try {
      ActionPlatformSavedActionResponse result = apiInstance.createActionPlatformSavedAction(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling ActionPlatformApi#createActionPlatformSavedAction");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
