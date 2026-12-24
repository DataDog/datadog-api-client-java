// ListActionPlatformBundles returns a collection

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ActionPlatformApi;
import com.datadog.api.client.v2.model.ActionPlatformCatalogResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    ActionPlatformApi apiInstance = new ActionPlatformApi(defaultClient);

    try {
      ActionPlatformCatalogResponse result = apiInstance.listActionPlatformBundles();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ActionPlatformApi#listActionPlatformBundles");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
