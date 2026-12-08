// Create an AWS execution policy with scope and account target returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ExecutionPolicyApi;
import com.datadog.api.client.v2.model.ExecutionPolicyAWSScope;
import com.datadog.api.client.v2.model.ExecutionPolicyAWSScopeRule;
import com.datadog.api.client.v2.model.ExecutionPolicyActionPattern;
import com.datadog.api.client.v2.model.ExecutionPolicyCreateRequest;
import com.datadog.api.client.v2.model.ExecutionPolicyCreateRequestData;
import com.datadog.api.client.v2.model.ExecutionPolicyEffect;
import com.datadog.api.client.v2.model.ExecutionPolicyIntegration;
import com.datadog.api.client.v2.model.ExecutionPolicyResponse;
import com.datadog.api.client.v2.model.ExecutionPolicyScope;
import com.datadog.api.client.v2.model.ExecutionPolicyTarget;
import com.datadog.api.client.v2.model.ExecutionPolicyType;
import com.datadog.api.client.v2.model.ExecutionPolicyWriteAttributes;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createExecutionPolicy", true);
    ExecutionPolicyApi apiInstance = new ExecutionPolicyApi(defaultClient);

    ExecutionPolicyCreateRequest body =
        new ExecutionPolicyCreateRequest()
            .data(
                new ExecutionPolicyCreateRequestData()
                    .type(ExecutionPolicyType.EXECUTION_POLICY)
                    .attributes(
                        new ExecutionPolicyWriteAttributes()
                            .name("Cassette AWS Execution Policy exampleexecutionpolicy")
                            .effect(ExecutionPolicyEffect.DENY)
                            .actionPattern(
                                new ExecutionPolicyActionPattern()
                                    .integration(ExecutionPolicyIntegration.INTEGRATION_AWS)
                                    .actionFqns(
                                        Collections.singletonList(
                                            "com.datadoghq.aws.s3.listS3Buckets")))
                            .scope(
                                new ExecutionPolicyScope()
                                    .aws(
                                        new ExecutionPolicyAWSScope()
                                            .rules(
                                                Collections.singletonList(
                                                    new ExecutionPolicyAWSScopeRule()
                                                        .targetRegions(
                                                            Collections.singletonList(
                                                                "us-east-1"))))))
                            .targets(
                                Collections.singletonList(
                                    new ExecutionPolicyTarget()
                                        .name("Test AWS account")
                                        .agentTags(
                                            Collections.singletonList(
                                                "aws_integration_id:34d69378-e778-4bfc-a513-4c8b49ca2676"))))));

    try {
      ExecutionPolicyResponse result = apiInstance.createExecutionPolicy(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ExecutionPolicyApi#createExecutionPolicy");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
