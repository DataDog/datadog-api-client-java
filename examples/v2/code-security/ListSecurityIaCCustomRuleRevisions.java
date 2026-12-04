// List the revisions of an IaC custom rule returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.CodeSecurityApi;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleRevisionsResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.listSecurityIaCCustomRuleRevisions", true);
    CodeSecurityApi apiInstance = new CodeSecurityApi(defaultClient);

    try {
      SecurityIaCCustomRuleRevisionsResponse result =
          apiInstance.listSecurityIaCCustomRuleRevisions(
              "custom-terraform-aws-s3-bucket-without-encryption");
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling CodeSecurityApi#listSecurityIaCCustomRuleRevisions");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
