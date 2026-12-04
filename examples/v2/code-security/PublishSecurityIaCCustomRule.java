// Publish or unpublish an IaC custom rule returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.CodeSecurityApi;
import com.datadog.api.client.v2.model.SecurityIaCCustomRulePublishAttributes;
import com.datadog.api.client.v2.model.SecurityIaCCustomRulePublishData;
import com.datadog.api.client.v2.model.SecurityIaCCustomRulePublishRequest;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleResponse;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleType;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.publishSecurityIaCCustomRule", true);
    CodeSecurityApi apiInstance = new CodeSecurityApi(defaultClient);

    SecurityIaCCustomRulePublishRequest body =
        new SecurityIaCCustomRulePublishRequest()
            .data(
                new SecurityIaCCustomRulePublishData()
                    .attributes(new SecurityIaCCustomRulePublishAttributes().isPublished(true))
                    .id("custom-terraform-aws-s3-bucket-without-encryption")
                    .type(SecurityIaCCustomRuleType.IAC_CUSTOM_RULES));

    try {
      SecurityIaCCustomRuleResponse result =
          apiInstance.publishSecurityIaCCustomRule(
              "custom-terraform-aws-s3-bucket-without-encryption", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling CodeSecurityApi#publishSecurityIaCCustomRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
