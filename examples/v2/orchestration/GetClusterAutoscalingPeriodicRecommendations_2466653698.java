// Get periodic cluster autoscaling recommendations decodes a populated response filtered by cluster
// ID

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.OrchestrationApi;
import com.datadog.api.client.v2.api.OrchestrationApi.GetClusterAutoscalingPeriodicRecommendationsOptionalParameters;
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
              "sdk-test-cluster",
              new GetClusterAutoscalingPeriodicRecommendationsOptionalParameters()
                  .filterClusterId("6f1e3b63-10cc-4ca6-9d64-cf73f65ed54f"));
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
