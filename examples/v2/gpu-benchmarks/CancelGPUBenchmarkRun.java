// Cancel a GPU benchmark run returns "Accepted" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.GpuBenchmarksApi;
import com.datadog.api.client.v2.model.GpuBenchmarkRunResponse;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.cancelGPUBenchmarkRun", true);
    GpuBenchmarksApi apiInstance = new GpuBenchmarksApi(defaultClient);

    try {
      GpuBenchmarkRunResponse result =
          apiInstance.cancelGPUBenchmarkRun(
              UUID.fromString("0c1d2e3f-4a5b-4c6d-8e7f-a0b1c2d3e4f5"));
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling GpuBenchmarksApi#cancelGPUBenchmarkRun");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
