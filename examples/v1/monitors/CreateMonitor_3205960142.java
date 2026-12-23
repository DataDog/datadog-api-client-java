// Create an APM metric monitor returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v1.api.MonitorsApi;
import com.datadog.api.client.v1.model.Monitor;
import com.datadog.api.client.v1.model.MonitorFormulaAndFunctionApmMetricDataSource;
import com.datadog.api.client.v1.model.MonitorFormulaAndFunctionApmMetricOperationMode;
import com.datadog.api.client.v1.model.MonitorFormulaAndFunctionApmMetricQueryDefinition;
import com.datadog.api.client.v1.model.MonitorFormulaAndFunctionApmMetricSpanKind;
import com.datadog.api.client.v1.model.MonitorFormulaAndFunctionApmMetricStat;
import com.datadog.api.client.v1.model.MonitorFormulaAndFunctionQueryDefinition;
import com.datadog.api.client.v1.model.MonitorOptions;
import com.datadog.api.client.v1.model.MonitorThresholds;
import com.datadog.api.client.v1.model.MonitorType;
import java.util.Arrays;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    MonitorsApi apiInstance = new MonitorsApi(defaultClient);

    Monitor body =
        new Monitor()
            .name("Example-Monitor")
            .type(MonitorType.APM_METRIC_ALERT)
            .query("""
formula("query1").rollup("avg").last("5m") > 0.5
""")
            .message("APM metric alert triggered")
            .tags(Arrays.asList("test:examplemonitor", "env:ci"))
            .options(
                new MonitorOptions()
                    .thresholds(new MonitorThresholds().critical(0.5))
                    .variables(
                        Collections.singletonList(
                            new MonitorFormulaAndFunctionQueryDefinition(
                                new MonitorFormulaAndFunctionApmMetricQueryDefinition()
                                    .name("query1")
                                    .dataSource(
                                        MonitorFormulaAndFunctionApmMetricDataSource.APM_METRICS)
                                    .stat(MonitorFormulaAndFunctionApmMetricStat.LATENCY_P95)
                                    .service("web-store")
                                    .spanKind(MonitorFormulaAndFunctionApmMetricSpanKind.SERVER)
                                    .operationMode(
                                        MonitorFormulaAndFunctionApmMetricOperationMode.UNION)
                                    .groupBy(Collections.singletonList("operation_name"))
                                    .queryFilter("env:prod")))));

    try {
      Monitor result = apiInstance.createMonitor(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling MonitorsApi#createMonitor");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
