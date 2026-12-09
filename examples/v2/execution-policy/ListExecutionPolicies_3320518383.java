// List execution policies returns "OK" response with pagination

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.PaginationIterable;
import com.datadog.api.client.v2.api.ExecutionPolicyApi;
import com.datadog.api.client.v2.model.ExecutionPolicyResponseData;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    ExecutionPolicyApi apiInstance = new ExecutionPolicyApi(defaultClient);

    try {
      PaginationIterable<ExecutionPolicyResponseData> iterable =
          apiInstance.listExecutionPoliciesWithPagination();

      for (ExecutionPolicyResponseData item : iterable) {
        System.out.println(item);
      }
    } catch (RuntimeException e) {
      System.err.println(
          "Exception when calling ExecutionPolicyApi#listExecutionPoliciesWithPagination");
      System.err.println("Reason: " + e.getMessage());
      e.printStackTrace();
    }
  }
}
