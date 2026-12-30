// Update the Bits Security Analyst settings returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentMinimumSeverity;
import com.datadog.api.client.v2.model.SecurityAgentSettingsResponse;
import com.datadog.api.client.v2.model.SecurityAgentSettingsType;
import com.datadog.api.client.v2.model.SecurityAgentSettingsUpdateAttributes;
import com.datadog.api.client.v2.model.SecurityAgentSettingsUpdateData;
import com.datadog.api.client.v2.model.SecurityAgentSettingsUpdateRequest;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    SecurityAgentSettingsUpdateRequest body =
        new SecurityAgentSettingsUpdateRequest()
            .data(
                new SecurityAgentSettingsUpdateData()
                    .type(SecurityAgentSettingsType.SETTINGS)
                    .attributes(
                        new SecurityAgentSettingsUpdateAttributes()
                            .minimumSeverity(SecurityAgentMinimumSeverity.MEDIUM)
                            .queryFilter("source:cloudtrail")));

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
