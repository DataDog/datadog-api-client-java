// Start a logs patterns query returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.LogsApi;
import com.datadog.api.client.v2.model.LogsPatternsQueryOptions;
import com.datadog.api.client.v2.model.LogsPatternsQueryRequest;
import com.datadog.api.client.v2.model.LogsPatternsQueryRequestAttributes;
import com.datadog.api.client.v2.model.LogsPatternsQueryRequestData;
import com.datadog.api.client.v2.model.LogsPatternsQueryResponse;
import com.datadog.api.client.v2.model.LogsPatternsQueryType;
import com.datadog.api.client.v2.model.LogsQueryFilter;
import com.datadog.api.client.v2.model.LogsStorageTier;
import java.util.Arrays;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createLogsPatternsQuery", true);
    LogsApi apiInstance = new LogsApi(defaultClient);

    LogsPatternsQueryRequest body =
        new LogsPatternsQueryRequest()
            .data(
                new LogsPatternsQueryRequestData()
                    .type(LogsPatternsQueryType.LOGS_PATTERNS_QUERY)
                    .attributes(
                        new LogsPatternsQueryRequestAttributes()
                            .filter(
                                new LogsQueryFilter()
                                    .query("service:web-api AND @http.status_code:[200 TO 299]")
                                    .indexes(Arrays.asList("main", "web"))
                                    .from("now-15m")
                                    .to("now")
                                    .storageTier(LogsStorageTier.INDEXES))
                            .patternField("message")
                            .groupBy(Arrays.asList("service", "status"))
                            .options(
                                new LogsPatternsQueryOptions()
                                    .sampleSize(10000)
                                    .samplesPerPattern(5)
                                    .timeBuckets(10)
                                    .scaled(true)
                                    .ignoreEmptyValues(true)
                                    .timezone("UTC"))));

    try {
      LogsPatternsQueryResponse result = apiInstance.createLogsPatternsQuery(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling LogsApi#createLogsPatternsQuery");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
