// Update a user-defined signal grouping strategy returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.SecurityMonitoringApi;
import com.datadog.api.client.v2.model.SignalGroupingRelatedSignals;
import com.datadog.api.client.v2.model.SignalGroupingSignalSelection;
import com.datadog.api.client.v2.model.SignalGroupingStrategiesType;
import com.datadog.api.client.v2.model.SignalGroupingStrategyResponse;
import com.datadog.api.client.v2.model.SignalGroupingStrategySpec;
import com.datadog.api.client.v2.model.SignalGroupingStrategySpecKeyPart;
import com.datadog.api.client.v2.model.SignalGroupingStrategyUpdateAttributes;
import com.datadog.api.client.v2.model.SignalGroupingStrategyUpdateData;
import com.datadog.api.client.v2.model.SignalGroupingStrategyUpdateRequest;
import com.datadog.api.client.v2.model.SignalGroupingUserDefinedStrategyType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateSignalGroupingStrategy", true);
    SecurityMonitoringApi apiInstance = new SecurityMonitoringApi(defaultClient);

    // there is a valid "signal_grouping_strategy" in the system
    Long SIGNAL_GROUPING_STRATEGY_DATA_ATTRIBUTES_VERSION =
        Long.parseLong(System.getenv("SIGNAL_GROUPING_STRATEGY_DATA_ATTRIBUTES_VERSION"));
    String SIGNAL_GROUPING_STRATEGY_DATA_ID = System.getenv("SIGNAL_GROUPING_STRATEGY_DATA_ID");

    SignalGroupingStrategyUpdateRequest body =
        new SignalGroupingStrategyUpdateRequest()
            .data(
                new SignalGroupingStrategyUpdateData()
                    .attributes(
                        new SignalGroupingStrategyUpdateAttributes()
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
                            .strategyType(SignalGroupingUserDefinedStrategyType.USER_DEFINED)
                            .version(SIGNAL_GROUPING_STRATEGY_DATA_ATTRIBUTES_VERSION))
                    .id(SIGNAL_GROUPING_STRATEGY_DATA_ID)
                    .type(SignalGroupingStrategiesType.SIGNAL_GROUPING_STRATEGIES));

    try {
      SignalGroupingStrategyResponse result =
          apiInstance.updateSignalGroupingStrategy(SIGNAL_GROUPING_STRATEGY_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling SecurityMonitoringApi#updateSignalGroupingStrategy");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
