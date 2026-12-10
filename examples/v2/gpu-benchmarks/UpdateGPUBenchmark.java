// Update a GPU benchmark returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.GpuBenchmarksApi;
import com.datadog.api.client.v2.model.GpuBenchmarkResponse;
import com.datadog.api.client.v2.model.GpuBenchmarkType;
import com.datadog.api.client.v2.model.GpuBenchmarkUpdateAttributes;
import com.datadog.api.client.v2.model.GpuBenchmarkUpdateData;
import com.datadog.api.client.v2.model.GpuBenchmarkUpdateRequest;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateGPUBenchmark", true);
    GpuBenchmarksApi apiInstance = new GpuBenchmarksApi(defaultClient);

    // there is a valid "gpu_benchmark" in the system
    UUID GPU_BENCHMARK_DATA_ID = null;
    try {
      GPU_BENCHMARK_DATA_ID = UUID.fromString(System.getenv("GPU_BENCHMARK_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    GpuBenchmarkUpdateRequest body =
        new GpuBenchmarkUpdateRequest()
            .data(
                new GpuBenchmarkUpdateData()
                    .id(GPU_BENCHMARK_DATA_ID)
                    .type(GpuBenchmarkType.GPU_BENCHMARKS)
                    .attributes(
                        new GpuBenchmarkUpdateAttributes().name("Example-GPU-Benchmark-renamed")));

    try {
      GpuBenchmarkResponse result = apiInstance.updateGPUBenchmark(GPU_BENCHMARK_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling GpuBenchmarksApi#updateGPUBenchmark");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
