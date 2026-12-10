// Start a GPU benchmark sweep returns "Accepted" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.GpuBenchmarksApi;
import com.datadog.api.client.v2.model.GpuBenchmarkSweepCreateAttributes;
import com.datadog.api.client.v2.model.GpuBenchmarkSweepCreateData;
import com.datadog.api.client.v2.model.GpuBenchmarkSweepCreateRequest;
import com.datadog.api.client.v2.model.GpuBenchmarkSweepKind;
import com.datadog.api.client.v2.model.GpuBenchmarkSweepResponse;
import com.datadog.api.client.v2.model.GpuBenchmarkSweepType;
import java.util.Arrays;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createGPUBenchmarkSweep", true);
    GpuBenchmarksApi apiInstance = new GpuBenchmarksApi(defaultClient);

    GpuBenchmarkSweepCreateRequest body =
        new GpuBenchmarkSweepCreateRequest()
            .data(
                new GpuBenchmarkSweepCreateData()
                    .attributes(
                        new GpuBenchmarkSweepCreateAttributes()
                            .concurrencyLevels(Arrays.asList(1L, 2L, 4L, 8L, 16L, 32L, 64L))
                            .goodputThreshold(0.95)
                            .kind(GpuBenchmarkSweepKind.SEARCH)
                            .maxConcurrency(64L)
                            .minConcurrency(1L))
                    .type(GpuBenchmarkSweepType.GPU_BENCHMARK_SWEEPS));

    try {
      GpuBenchmarkSweepResponse result =
          apiInstance.createGPUBenchmarkSweep(
              UUID.fromString("6f1c2d3e-4a5b-4c6d-8e7f-9a0b1c2d3e4f"), body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling GpuBenchmarksApi#createGPUBenchmarkSweep");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
