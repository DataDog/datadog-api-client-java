// List IaC custom rules returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.CodeSecurityApi;
import com.datadog.api.client.v2.model.SecurityIaCCustomRulesResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.listSecurityIaCCustomRules", true);
    CodeSecurityApi apiInstance = new CodeSecurityApi(defaultClient);

    try {
      SecurityIaCCustomRulesResponse result = apiInstance.listSecurityIaCCustomRules();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling CodeSecurityApi#listSecurityIaCCustomRules");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
