// Create a GPU benchmark dataset returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.GpuBenchmarksApi;
import com.datadog.api.client.v2.model.GpuBenchmarkDatasetCreateAttributes;
import com.datadog.api.client.v2.model.GpuBenchmarkDatasetCreateData;
import com.datadog.api.client.v2.model.GpuBenchmarkDatasetCreateRequest;
import com.datadog.api.client.v2.model.GpuBenchmarkDatasetFormat;
import com.datadog.api.client.v2.model.GpuBenchmarkDatasetResponse;
import com.datadog.api.client.v2.model.GpuBenchmarkDatasetType;
import com.datadog.api.client.v2.model.GpuBenchmarkDatasetVolume;
import com.datadog.api.client.v2.model.GpuBenchmarkLocation;
import com.datadog.api.client.v2.model.GpuBenchmarkLocationType;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createGPUBenchmarkDataset", true);
    GpuBenchmarksApi apiInstance = new GpuBenchmarksApi(defaultClient);

    GpuBenchmarkDatasetCreateRequest body =
        new GpuBenchmarkDatasetCreateRequest()
            .data(
                new GpuBenchmarkDatasetCreateData()
                    .attributes(
                        new GpuBenchmarkDatasetCreateAttributes()
                            .format(GpuBenchmarkDatasetFormat.MOONCAKE_TRACE)
                            .hasTimestamps(true)
                            .location(
                                new GpuBenchmarkLocation()
                                    .orchClusterId(
                                        UUID.fromString("9f2b3c1e-6a2d-4c7e-9a1f-2b3c4d5e6f70"))
                                    .type(GpuBenchmarkLocationType.DATADOG))
                            .name("Production chat traffic")
                            .volume(
                                new GpuBenchmarkDatasetVolume()
                                    .claimName("datadog-gpu-benchmark-datasets")
                                    .path("2026-11/traces.jsonl")))
                    .type(GpuBenchmarkDatasetType.GPU_BENCHMARK_DATASETS));

    try {
      GpuBenchmarkDatasetResponse result = apiInstance.createGPUBenchmarkDataset(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling GpuBenchmarksApi#createGPUBenchmarkDataset");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
