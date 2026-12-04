// Delete an IaC custom rule returns "No Content" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.CodeSecurityApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.deleteSecurityIaCCustomRule", true);
    CodeSecurityApi apiInstance = new CodeSecurityApi(defaultClient);

    try {
      apiInstance.deleteSecurityIaCCustomRule("custom-terraform-aws-s3-bucket-without-encryption");
    } catch (ApiException e) {
      System.err.println("Exception when calling CodeSecurityApi#deleteSecurityIaCCustomRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
