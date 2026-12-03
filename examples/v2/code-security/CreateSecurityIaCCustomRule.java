// Create an IaC custom rule returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.CodeSecurityApi;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleCategory;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleCreateAttributes;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleCreateData;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleCreateRequest;
import com.datadog.api.client.v2.model.SecurityIaCCustomRulePlatform;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleResponse;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleSeverity;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleType;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createSecurityIaCCustomRule", true);
    CodeSecurityApi apiInstance = new CodeSecurityApi(defaultClient);

    SecurityIaCCustomRuleCreateRequest body =
        new SecurityIaCCustomRuleCreateRequest()
            .data(
                new SecurityIaCCustomRuleCreateData()
                    .attributes(
                        new SecurityIaCCustomRuleCreateAttributes()
                            .category(SecurityIaCCustomRuleCategory.ENCRYPTION)
                            .cweId("CWE-311")
                            .description("S3 buckets must encrypt data at rest.")
                            .name("S3 bucket without encryption")
                            .platform(SecurityIaCCustomRulePlatform.TERRAFORM)
                            .provider("aws")
                            .regoQuery(
                                """
package datadog

DatadogPolicy contains result if {
	some i, doc in input.document
	some type, resources in doc.resource
	some name, resource in resources
	type == "aws_s3_bucket"
	not resource.server_side_encryption_configuration
	result := {
		"documentId": doc.id,
		"resourceType": type,
		"resourceName": name,
		"searchKey": sprintf("resource.%s.%s", [type, name]),
	}
}
""")
                            .sampleFile(
                                """
resource "aws_s3_bucket" "my_bucket" {
  bucket = "my-bucket"
}
""")
                            .severity(SecurityIaCCustomRuleSeverity.HIGH))
                    .id("custom-terraform-aws-s3-bucket-without-encryption")
                    .type(SecurityIaCCustomRuleType.IAC_CUSTOM_RULES));

    try {
      SecurityIaCCustomRuleResponse result = apiInstance.createSecurityIaCCustomRule(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling CodeSecurityApi#createSecurityIaCCustomRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
