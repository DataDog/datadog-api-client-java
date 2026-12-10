// Delete a GPU benchmark returns "No Content" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.GpuBenchmarksApi;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.deleteGPUBenchmark", true);
    GpuBenchmarksApi apiInstance = new GpuBenchmarksApi(defaultClient);

    // there is a valid "gpu_benchmark" in the system
    UUID GPU_BENCHMARK_DATA_ID = null;
    try {
      GPU_BENCHMARK_DATA_ID = UUID.fromString(System.getenv("GPU_BENCHMARK_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    try {
      apiInstance.deleteGPUBenchmark(GPU_BENCHMARK_DATA_ID);
    } catch (ApiException e) {
      System.err.println("Exception when calling GpuBenchmarksApi#deleteGPUBenchmark");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
