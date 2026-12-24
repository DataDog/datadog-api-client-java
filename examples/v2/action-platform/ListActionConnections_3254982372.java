// List action connections returns "OK" response with pagination

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.PaginationIterable;
import com.datadog.api.client.v2.api.ActionPlatformApi;
import com.datadog.api.client.v2.model.ActionPlatformConnection;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    ActionPlatformApi apiInstance = new ActionPlatformApi(defaultClient);

    try {
      PaginationIterable<ActionPlatformConnection> iterable =
          apiInstance.listActionConnectionsWithPagination();

      for (ActionPlatformConnection item : iterable) {
        System.out.println(item);
      }
    } catch (RuntimeException e) {
      System.err.println(
          "Exception when calling ActionPlatformApi#listActionConnectionsWithPagination");
      System.err.println("Reason: " + e.getMessage());
      e.printStackTrace();
    }
  }
}
