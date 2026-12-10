// Create a GPU benchmark returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.GpuBenchmarksApi;
import com.datadog.api.client.v2.model.GpuBenchmarkCreateAttributes;
import com.datadog.api.client.v2.model.GpuBenchmarkCreateData;
import com.datadog.api.client.v2.model.GpuBenchmarkCreateRequest;
import com.datadog.api.client.v2.model.GpuBenchmarkDatasetReplay;
import com.datadog.api.client.v2.model.GpuBenchmarkDeployment;
import com.datadog.api.client.v2.model.GpuBenchmarkDeploymentSource;
import com.datadog.api.client.v2.model.GpuBenchmarkDeploymentTagKey;
import com.datadog.api.client.v2.model.GpuBenchmarkDistribution;
import com.datadog.api.client.v2.model.GpuBenchmarkEndpointInput;
import com.datadog.api.client.v2.model.GpuBenchmarkGpu;
import com.datadog.api.client.v2.model.GpuBenchmarkHeaderInput;
import com.datadog.api.client.v2.model.GpuBenchmarkLocation;
import com.datadog.api.client.v2.model.GpuBenchmarkLocationType;
import com.datadog.api.client.v2.model.GpuBenchmarkResponse;
import com.datadog.api.client.v2.model.GpuBenchmarkScenario;
import com.datadog.api.client.v2.model.GpuBenchmarkScenarioContext;
import com.datadog.api.client.v2.model.GpuBenchmarkScenarioName;
import com.datadog.api.client.v2.model.GpuBenchmarkScheduleInput;
import com.datadog.api.client.v2.model.GpuBenchmarkTargets;
import com.datadog.api.client.v2.model.GpuBenchmarkType;
import com.datadog.api.client.v2.model.GpuBenchmarkWorkload;
import com.datadog.api.client.v2.model.GpuBenchmarkWorkloadDataset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createGPUBenchmark", true);
    GpuBenchmarksApi apiInstance = new GpuBenchmarksApi(defaultClient);

    GpuBenchmarkCreateRequest body =
        new GpuBenchmarkCreateRequest()
            .data(
                new GpuBenchmarkCreateData()
                    .attributes(
                        new GpuBenchmarkCreateAttributes()
                            .deployment(
                                new GpuBenchmarkDeployment()
                                    .datacenter("us-east-1")
                                    .env("prod")
                                    .name("llama-70b-vllm")
                                    .namespace("inference")
                                    .source(GpuBenchmarkDeploymentSource.VLLM)
                                    .tagKey(GpuBenchmarkDeploymentTagKey.SERVICE))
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
                                    .url("https://inference.example.com/v1"))
                            .gpu(new GpuBenchmarkGpu().count(8L).hourPriceUsd(5.5).type("B200"))
                            .location(
                                new GpuBenchmarkLocation()
                                    .orchClusterId(
                                        UUID.fromString("9f2b3c1e-6a2d-4c7e-9a1f-2b3c4d5e6f70"))
                                    .type(GpuBenchmarkLocationType.DATADOG))
                            .maxDurationSeconds(600L)
                            .name("Llama 70B on H100")
                            .schedule(
                                new GpuBenchmarkScheduleInput().cron("0 6 * * *").paused(false))
                            .tags(Arrays.asList("team:inference", "cost_center:ml-platform"))
                            .targets(new GpuBenchmarkTargets().itlMs(50.0).ttftMs(500.0))
                            .workload(
                                new GpuBenchmarkWorkload()
                                    .concurrency(8L)
                                    .dataset(
                                        new GpuBenchmarkWorkloadDataset()
                                            .datasetId(
                                                UUID.fromString(
                                                    "3f8b2c1e-6d4a-4e9b-8c7f-1a2b3c4d5e6f"))
                                            .replay(GpuBenchmarkDatasetReplay.CONCURRENCY))
                                    .datasetEntries(1000L)
                                    .forceMinTokens(false)
                                    .inputTokens(
                                        new GpuBenchmarkDistribution().mean(1024L).stddev(0L))
                                    .outputTokens(
                                        new GpuBenchmarkDistribution().mean(1024L).stddev(0L))
                                    .randomSeed(42L)
                                    .requestCount(1000L)
                                    .scenario(
                                        new GpuBenchmarkScenario()
                                            .context(GpuBenchmarkScenarioContext.CONTEXT_1M)
                                            .durationSeconds(1800L)
                                            .name(GpuBenchmarkScenarioName.AGENTX))
                                    .turns(new GpuBenchmarkDistribution().mean(1024L).stddev(0L))
                                    .warmupConcurrency(4L)
                                    .warmupRequestCount(10L)))
                    .type(GpuBenchmarkType.GPU_BENCHMARKS));

    try {
      GpuBenchmarkResponse result = apiInstance.createGPUBenchmark(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling GpuBenchmarksApi#createGPUBenchmark");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
