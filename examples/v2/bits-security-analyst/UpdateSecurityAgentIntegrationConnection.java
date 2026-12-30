// Set an integration connection returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentIntegrationConnectionAttributes;
import com.datadog.api.client.v2.model.SecurityAgentIntegrationConnectionData;
import com.datadog.api.client.v2.model.SecurityAgentIntegrationConnectionResponse;
import com.datadog.api.client.v2.model.SecurityAgentIntegrationConnectionType;
import com.datadog.api.client.v2.model.SecurityAgentIntegrationConnectionUpdateRequest;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    // there is a valid "action_connection" in the system
    String ACTION_CONNECTION_DATA_ID = System.getenv("ACTION_CONNECTION_DATA_ID");

    SecurityAgentIntegrationConnectionUpdateRequest body =
        new SecurityAgentIntegrationConnectionUpdateRequest()
            .data(
                new SecurityAgentIntegrationConnectionData()
                    .id("aws")
                    .type(SecurityAgentIntegrationConnectionType.INTEGRATION_CONNECTIONS)
                    .attributes(
                        new SecurityAgentIntegrationConnectionAttributes()
                            .connectionId(ACTION_CONNECTION_DATA_ID)));

    try {
      SecurityAgentIntegrationConnectionResponse result =
          apiInstance.updateSecurityAgentIntegrationConnection("aws", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling BitsSecurityAnalystApi#updateSecurityAgentIntegrationConnection");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
