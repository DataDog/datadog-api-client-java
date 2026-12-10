// Delete a GPU benchmark dataset returns "No Content" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.GpuBenchmarksApi;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.deleteGPUBenchmarkDataset", true);
    GpuBenchmarksApi apiInstance = new GpuBenchmarksApi(defaultClient);

    // there is a valid "gpu_benchmark_dataset" in the system
    UUID GPU_BENCHMARK_DATASET_DATA_ID = null;
    try {
      GPU_BENCHMARK_DATASET_DATA_ID =
          UUID.fromString(System.getenv("GPU_BENCHMARK_DATASET_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    try {
      apiInstance.deleteGPUBenchmarkDataset(GPU_BENCHMARK_DATASET_DATA_ID);
    } catch (ApiException e) {
      System.err.println("Exception when calling GpuBenchmarksApi#deleteGPUBenchmarkDataset");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
