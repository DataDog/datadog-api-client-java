// Update an IaC custom rule returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.CodeSecurityApi;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleCategory;
import com.datadog.api.client.v2.model.SecurityIaCCustomRulePlatform;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleResponse;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleSeverity;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleType;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleUpdateAttributes;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleUpdateData;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleUpdateRequest;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateSecurityIaCCustomRule", true);
    CodeSecurityApi apiInstance = new CodeSecurityApi(defaultClient);

    SecurityIaCCustomRuleUpdateRequest body =
        new SecurityIaCCustomRuleUpdateRequest()
            .data(
                new SecurityIaCCustomRuleUpdateData()
                    .attributes(
                        new SecurityIaCCustomRuleUpdateAttributes()
                            .category(SecurityIaCCustomRuleCategory.ENCRYPTION)
                            .cweId("CWE-311")
                            .description("S3 buckets must encrypt data at rest.")
                            .isPublished(true)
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
      SecurityIaCCustomRuleResponse result =
          apiInstance.updateSecurityIaCCustomRule(
              "custom-terraform-aws-s3-bucket-without-encryption", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling CodeSecurityApi#updateSecurityIaCCustomRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
