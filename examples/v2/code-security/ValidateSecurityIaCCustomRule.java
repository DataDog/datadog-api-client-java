// Validate an IaC custom rule returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.CodeSecurityApi;
import com.datadog.api.client.v2.model.SecurityIaCCustomRulePlatform;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleValidationRequest;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleValidationRequestAttributes;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleValidationRequestData;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleValidationRequestType;
import com.datadog.api.client.v2.model.SecurityIaCCustomRuleValidationResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.validateSecurityIaCCustomRule", true);
    CodeSecurityApi apiInstance = new CodeSecurityApi(defaultClient);

    SecurityIaCCustomRuleValidationRequest body =
        new SecurityIaCCustomRuleValidationRequest()
            .data(
                new SecurityIaCCustomRuleValidationRequestData()
                    .attributes(
                        new SecurityIaCCustomRuleValidationRequestAttributes()
                            .platform(SecurityIaCCustomRulePlatform.TERRAFORM)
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
"""))
                    .type(
                        SecurityIaCCustomRuleValidationRequestType
                            .IAC_CUSTOM_RULE_VALIDATION_REQUEST));

    try {
      SecurityIaCCustomRuleValidationResponse result =
          apiInstance.validateSecurityIaCCustomRule(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling CodeSecurityApi#validateSecurityIaCCustomRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
