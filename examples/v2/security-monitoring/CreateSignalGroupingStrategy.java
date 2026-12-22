// Create a user-defined signal grouping strategy returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.SecurityMonitoringApi;
import com.datadog.api.client.v2.model.SignalGroupingRelatedSignals;
import com.datadog.api.client.v2.model.SignalGroupingSignalSelection;
import com.datadog.api.client.v2.model.SignalGroupingStrategiesType;
import com.datadog.api.client.v2.model.SignalGroupingStrategyCreateAttributes;
import com.datadog.api.client.v2.model.SignalGroupingStrategyCreateData;
import com.datadog.api.client.v2.model.SignalGroupingStrategyCreateRequest;
import com.datadog.api.client.v2.model.SignalGroupingStrategyResponse;
import com.datadog.api.client.v2.model.SignalGroupingStrategySpec;
import com.datadog.api.client.v2.model.SignalGroupingStrategySpecKeyPart;
import com.datadog.api.client.v2.model.SignalGroupingUserDefinedStrategyType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createSignalGroupingStrategy", true);
    SecurityMonitoringApi apiInstance = new SecurityMonitoringApi(defaultClient);

    SignalGroupingStrategyCreateRequest body =
        new SignalGroupingStrategyCreateRequest()
            .data(
                new SignalGroupingStrategyCreateData()
                    .attributes(
                        new SignalGroupingStrategyCreateAttributes()
                            .description("Groups security signals about the same user.")
                            .name("Example-Security-Monitoring")
                            .spec(
                                new SignalGroupingStrategySpec()
                                    .condition("user")
                                    .keyParts(
                                        Collections.singletonList(
                                            new SignalGroupingStrategySpecKeyPart()
                                                .name("user")
                                                .sourceAttributes(
                                                    Collections.singletonList("@usr.id"))))
                                    .related(
                                        new SignalGroupingRelatedSignals()
                                            .lookback(86400L)
                                            .query("*"))
                                    .triggering(
                                        new SignalGroupingSignalSelection()
                                            .query("@workflow.rule.type:log_detection")))
                            .strategyType(SignalGroupingUserDefinedStrategyType.USER_DEFINED))
                    .type(SignalGroupingStrategiesType.SIGNAL_GROUPING_STRATEGIES));

    try {
      SignalGroupingStrategyResponse result = apiInstance.createSignalGroupingStrategy(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling SecurityMonitoringApi#createSignalGroupingStrategy");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
