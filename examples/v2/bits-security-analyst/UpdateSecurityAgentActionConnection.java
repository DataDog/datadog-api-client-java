// Set an action connection binding returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentActionConnectionResponse;
import com.datadog.api.client.v2.model.SecurityAgentActionConnectionType;
import com.datadog.api.client.v2.model.SecurityAgentActionConnectionUpdateAttributes;
import com.datadog.api.client.v2.model.SecurityAgentActionConnectionUpdateData;
import com.datadog.api.client.v2.model.SecurityAgentActionConnectionUpdateRequest;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateSecurityAgentActionConnection", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    SecurityAgentActionConnectionUpdateRequest body =
        new SecurityAgentActionConnectionUpdateRequest()
            .data(
                new SecurityAgentActionConnectionUpdateData()
                    .attributes(
                        new SecurityAgentActionConnectionUpdateAttributes()
                            .connectionId(UUID.fromString("3f2504e0-4f89-11d3-9a0c-0305e82c3301")))
                    .type(SecurityAgentActionConnectionType.ACTION_CONNECTION_BINDING));

    try {
      SecurityAgentActionConnectionResponse result =
          apiInstance.updateSecurityAgentActionConnection("urlscan", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling BitsSecurityAnalystApi#updateSecurityAgentActionConnection");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
