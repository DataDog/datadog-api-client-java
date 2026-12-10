// Get periodic cluster autoscaling recommendations returns "The latest recommendations, or an empty
// data array for a
// cluster that is not visible." response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.OrchestrationApi;
import com.datadog.api.client.v2.model.ClusterAutoscalingRecommendationsResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled(
        "v2.getClusterAutoscalingPeriodicRecommendations", true);
    OrchestrationApi apiInstance = new OrchestrationApi(defaultClient);

    try {
      ClusterAutoscalingRecommendationsResponse result =
          apiInstance.getClusterAutoscalingPeriodicRecommendations(
              "cascl-sdk-missing-exampleorchestration");
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling OrchestrationApi#getClusterAutoscalingPeriodicRecommendations");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
