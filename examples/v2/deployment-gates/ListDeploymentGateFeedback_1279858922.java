// List deployment gate feedback returns "OK" response with pagination

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.PaginationIterable;
import com.datadog.api.client.v2.api.DeploymentGatesApi;
import com.datadog.api.client.v2.model.DeploymentGateFeedbackData;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.listDeploymentGateFeedback", true);
    DeploymentGatesApi apiInstance = new DeploymentGatesApi(defaultClient);

    try {
      PaginationIterable<DeploymentGateFeedbackData> iterable =
          apiInstance.listDeploymentGateFeedbackWithPagination(
              UUID.fromString("1b8b7a52-5f2e-4b55-9d2a-6c7f9e8a1d01"));

      for (DeploymentGateFeedbackData item : iterable) {
        System.out.println(item);
      }
    } catch (RuntimeException e) {
      System.err.println(
          "Exception when calling DeploymentGatesApi#listDeploymentGateFeedbackWithPagination");
      System.err.println("Reason: " + e.getMessage());
      e.printStackTrace();
    }
  }
}
