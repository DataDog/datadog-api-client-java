// Update Bits Security Analyst settings returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentGroupingAction;
import com.datadog.api.client.v2.model.SecurityAgentGroupingOnMatch;
import com.datadog.api.client.v2.model.SecurityAgentGroupingSettings;
import com.datadog.api.client.v2.model.SecurityAgentGroupingSettingsVersion;
import com.datadog.api.client.v2.model.SecurityAgentGroupingStrategy;
import com.datadog.api.client.v2.model.SecurityAgentSettingsResponse;
import com.datadog.api.client.v2.model.SecurityAgentSettingsType;
import com.datadog.api.client.v2.model.SecurityAgentSettingsUpdateAttributes;
import com.datadog.api.client.v2.model.SecurityAgentSettingsUpdateData;
import com.datadog.api.client.v2.model.SecurityAgentSettingsUpdateRequest;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateSecurityAgentSettings", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    SecurityAgentSettingsUpdateRequest body =
        new SecurityAgentSettingsUpdateRequest()
            .data(
                new SecurityAgentSettingsUpdateData()
                    .attributes(
                        new SecurityAgentSettingsUpdateAttributes()
                            .activated(true)
                            .benignNoiseThreshold(30L)
                            .filterQuery("env:prod")
                            .groupingSettings(
                                new SecurityAgentGroupingSettings()
                                    .strategies(
                                        Collections.singletonList(
                                            new SecurityAgentGroupingStrategy()
                                                .onMatch(
                                                    new SecurityAgentGroupingOnMatch()
                                                        .action(SecurityAgentGroupingAction.DEDUPE))
                                                .strategyId("strat-abc-123")))
                                    .version(SecurityAgentGroupingSettingsVersion.ONE))
                            .isStandalone(false)
                            .minFilteredPct(5)
                            .minSeverity(2))
                    .type(SecurityAgentSettingsType.SECURITY_AGENT_SETTINGS));

    try {
      SecurityAgentSettingsResponse result = apiInstance.updateSecurityAgentSettings(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling BitsSecurityAnalystApi#updateSecurityAgentSettings");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
