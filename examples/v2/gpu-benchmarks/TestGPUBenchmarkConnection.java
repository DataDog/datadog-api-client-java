// Test the connection to an endpoint returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.GpuBenchmarksApi;
import com.datadog.api.client.v2.model.GpuBenchmarkConnectionTestCreateAttributes;
import com.datadog.api.client.v2.model.GpuBenchmarkConnectionTestCreateData;
import com.datadog.api.client.v2.model.GpuBenchmarkConnectionTestRequest;
import com.datadog.api.client.v2.model.GpuBenchmarkConnectionTestResponse;
import com.datadog.api.client.v2.model.GpuBenchmarkConnectionTestType;
import com.datadog.api.client.v2.model.GpuBenchmarkEndpointInput;
import com.datadog.api.client.v2.model.GpuBenchmarkHeaderInput;
import java.util.Collections;
import java.util.Map;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.testGPUBenchmarkConnection", true);
    GpuBenchmarksApi apiInstance = new GpuBenchmarksApi(defaultClient);

    GpuBenchmarkConnectionTestRequest body =
        new GpuBenchmarkConnectionTestRequest()
            .data(
                new GpuBenchmarkConnectionTestCreateData()
                    .attributes(
                        new GpuBenchmarkConnectionTestCreateAttributes()
                            .endpoint(
                                new GpuBenchmarkEndpointInput()
                                    .extraBody(
                                        Map.ofEntries(
                                            Map.entry("temperature", "0"), Map.entry("top_p", "1")))
                                    .headers(
                                        Collections.singletonList(
                                            new GpuBenchmarkHeaderInput()
                                                .name("Authorization")
                                                .value("Bearer <token>")))
                                    .model("meta-llama/Llama-3.1-8B-Instruct")
                                    .serverMetricsUrls(
                                        Collections.singletonList(
                                            "http://llama-70b-vllm-worker.inference.svc:8000/metrics"))
                                    .streaming(true)
                                    .url("https://inference.example.com/v1")))
                    .type(GpuBenchmarkConnectionTestType.GPU_BENCHMARK_CONNECTION_TESTS));

    try {
      GpuBenchmarkConnectionTestResponse result = apiInstance.testGPUBenchmarkConnection(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling GpuBenchmarksApi#testGPUBenchmarkConnection");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
