// Declare a run's endpoint configuration returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.GpuBenchmarksApi;
import com.datadog.api.client.v2.model.GpuBenchmarkConfigGroupRole;
import com.datadog.api.client.v2.model.GpuBenchmarkEndpointConfigAttributes;
import com.datadog.api.client.v2.model.GpuBenchmarkEndpointConfigData;
import com.datadog.api.client.v2.model.GpuBenchmarkEndpointConfigGroup;
import com.datadog.api.client.v2.model.GpuBenchmarkEndpointConfigRequest;
import com.datadog.api.client.v2.model.GpuBenchmarkEndpointConfigSetting;
import com.datadog.api.client.v2.model.GpuBenchmarkEndpointConfigSource;
import com.datadog.api.client.v2.model.GpuBenchmarkEndpointConfigType;
import com.datadog.api.client.v2.model.GpuBenchmarkInferenceEngine;
import com.datadog.api.client.v2.model.GpuBenchmarkRunResponse;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.declareGPUBenchmarkRunEndpointConfig", true);
    GpuBenchmarksApi apiInstance = new GpuBenchmarksApi(defaultClient);

    GpuBenchmarkEndpointConfigRequest body =
        new GpuBenchmarkEndpointConfigRequest()
            .data(
                new GpuBenchmarkEndpointConfigData()
                    .attributes(
                        new GpuBenchmarkEndpointConfigAttributes()
                            .capturedAt(OffsetDateTime.parse("2026-11-23T15:00:00Z"))
                            .engine(GpuBenchmarkInferenceEngine.VLLM)
                            .engineVersion("a6a8c560")
                            .groups(
                                Collections.singletonList(
                                    new GpuBenchmarkEndpointConfigGroup()
                                        .blockSize(16)
                                        .dataParallel(1)
                                        .expertParallel(1)
                                        .gpuMemoryUtilization(0.9)
                                        .gpuModel("NVIDIA H100 80GB HBM3")
                                        .gpusPerReplica(8)
                                        .image("vllm/vllm-openai:v0.6.3")
                                        .instanceType("p5.48xlarge")
                                        .kvCacheDtype("fp8")
                                        .kvCacheSizeTokens(1048576L)
                                        .kvOffloading("lmcache")
                                        .maxBatchedTokens(8192)
                                        .maxModelLen(131072)
                                        .maxNumSeqs(256)
                                        .pipelineParallel(1)
                                        .prefixCaching(true)
                                        .quantization("fp8")
                                        .replicas(2)
                                        .role(GpuBenchmarkConfigGroupRole.AGGREGATED)
                                        .settings(
                                            Collections.singletonList(
                                                new GpuBenchmarkEndpointConfigSetting()
                                                    .name("engine.hicache_size")
                                                    .value("120")))
                                        .speculativeDecoding("eagle")
                                        .tensorParallel(8)))
                            .model("datadog/scout-1.0")
                            .source(GpuBenchmarkEndpointConfigSource.BASETEN_API))
                    .id(UUID.fromString("0c1d2e3f-4a5b-4c6d-8e7f-a0b1c2d3e4f5"))
                    .type(GpuBenchmarkEndpointConfigType.GPU_BENCHMARK_ENDPOINT_CONFIGS));

    try {
      GpuBenchmarkRunResponse result =
          apiInstance.declareGPUBenchmarkRunEndpointConfig(
              UUID.fromString("0c1d2e3f-4a5b-4c6d-8e7f-a0b1c2d3e4f5"), body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling GpuBenchmarksApi#declareGPUBenchmarkRunEndpointConfig");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
