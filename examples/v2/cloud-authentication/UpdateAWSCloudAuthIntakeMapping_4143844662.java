// Update AWS intake mapping ARN pattern

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.CloudAuthenticationApi;
import com.datadog.api.client.v2.model.AWSCloudAuthIntakeMappingResponse;
import com.datadog.api.client.v2.model.AWSCloudAuthIntakeMappingType;
import com.datadog.api.client.v2.model.AWSCloudAuthIntakeMappingUpdateAttributes;
import com.datadog.api.client.v2.model.AWSCloudAuthIntakeMappingUpdateData;
import com.datadog.api.client.v2.model.AWSCloudAuthIntakeMappingUpdateRequest;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateAWSCloudAuthIntakeMapping", true);
    CloudAuthenticationApi apiInstance = new CloudAuthenticationApi(defaultClient);

    // there is a valid "aws_cloud_auth_intake_mapping_with_par" in the system
    String AWS_CLOUD_AUTH_INTAKE_MAPPING_WITH_PAR_DATA_ID =
        System.getenv("AWS_CLOUD_AUTH_INTAKE_MAPPING_WITH_PAR_DATA_ID");

    // there is an integrated AWS test account for WIF
    String AWS_WIF_ACCOUNT_V2_DATA_0_ATTRIBUTES_AWS_ACCOUNT_ID =
        System.getenv("AWS_WIF_ACCOUNT_V2_DATA_0_ATTRIBUTES_AWS_ACCOUNT_ID");

    AWSCloudAuthIntakeMappingUpdateRequest body =
        new AWSCloudAuthIntakeMappingUpdateRequest()
            .data(
                new AWSCloudAuthIntakeMappingUpdateData()
                    .type(AWSCloudAuthIntakeMappingType.AWS_CLOUD_AUTH_INTAKE_MAPPING)
                    .attributes(
                        new AWSCloudAuthIntakeMappingUpdateAttributes()
                            .arnPattern(
                                "arn:aws:sts::123456789012:assumed-role/DatadogAgent-updated-de20b7e944abfac3/*")));

    try {
      AWSCloudAuthIntakeMappingResponse result =
          apiInstance.updateAWSCloudAuthIntakeMapping(
              AWS_CLOUD_AUTH_INTAKE_MAPPING_WITH_PAR_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling CloudAuthenticationApi#updateAWSCloudAuthIntakeMapping");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
