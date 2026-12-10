// Complete a GPU benchmark dataset upload returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.GpuBenchmarksApi;
import com.datadog.api.client.v2.model.GpuBenchmarkDatasetCompleteAttributes;
import com.datadog.api.client.v2.model.GpuBenchmarkDatasetCompleteData;
import com.datadog.api.client.v2.model.GpuBenchmarkDatasetCompleteRequest;
import com.datadog.api.client.v2.model.GpuBenchmarkDatasetResponse;
import com.datadog.api.client.v2.model.GpuBenchmarkDatasetType;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.completeGPUBenchmarkDataset", true);
    GpuBenchmarksApi apiInstance = new GpuBenchmarksApi(defaultClient);

    GpuBenchmarkDatasetCompleteRequest body =
        new GpuBenchmarkDatasetCompleteRequest()
            .data(
                new GpuBenchmarkDatasetCompleteData()
                    .attributes(new GpuBenchmarkDatasetCompleteAttributes().partCount(3L))
                    .id(UUID.fromString("00000000-0000-0000-0000-000000000000"))
                    .type(GpuBenchmarkDatasetType.GPU_BENCHMARK_DATASETS));

    try {
      GpuBenchmarkDatasetResponse result =
          apiInstance.completeGPUBenchmarkDataset(
              UUID.fromString("00000000-0000-0000-0000-000000000000"), body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling GpuBenchmarksApi#completeGPUBenchmarkDataset");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
