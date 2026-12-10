// Validate AWS managed policy returns "AWS managed policy validation result" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.AwsIntegrationApi;
import com.datadog.api.client.v2.model.AWSManagedPolicyValidationRequest;
import com.datadog.api.client.v2.model.AWSManagedPolicyValidationRequestAttributes;
import com.datadog.api.client.v2.model.AWSManagedPolicyValidationRequestData;
import com.datadog.api.client.v2.model.AWSManagedPolicyValidationResponse;
import com.datadog.api.client.v2.model.AWSManagedPolicyValidationType;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.validateAWSManagedPolicy", true);
    AwsIntegrationApi apiInstance = new AwsIntegrationApi(defaultClient);

    AWSManagedPolicyValidationRequest body =
        new AWSManagedPolicyValidationRequest()
            .data(
                new AWSManagedPolicyValidationRequestData()
                    .attributes(
                        new AWSManagedPolicyValidationRequestAttributes()
                            .accountId("123456789012")
                            .managedPolicyName("SecurityAudit"))
                    .type(AWSManagedPolicyValidationType.MANAGED_POLICY_VALIDATION));

    try {
      AWSManagedPolicyValidationResponse result = apiInstance.validateAWSManagedPolicy(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling AwsIntegrationApi#validateAWSManagedPolicy");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
