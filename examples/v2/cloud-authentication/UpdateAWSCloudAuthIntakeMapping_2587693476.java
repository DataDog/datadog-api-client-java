// Update AWS intake mapping workload capabilities

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.CloudAuthenticationApi;
import com.datadog.api.client.v2.model.AWSCloudAuthIntakeMappingResponse;
import com.datadog.api.client.v2.model.AWSCloudAuthIntakeMappingType;
import com.datadog.api.client.v2.model.AWSCloudAuthIntakeMappingUpdateAttributes;
import com.datadog.api.client.v2.model.AWSCloudAuthIntakeMappingUpdateData;
import com.datadog.api.client.v2.model.AWSCloudAuthIntakeMappingUpdateRequest;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateAWSCloudAuthIntakeMapping", true);
    CloudAuthenticationApi apiInstance = new CloudAuthenticationApi(defaultClient);

    // there is a valid "aws_cloud_auth_intake_mapping" in the system
    String AWS_CLOUD_AUTH_INTAKE_MAPPING_DATA_ID =
        System.getenv("AWS_CLOUD_AUTH_INTAKE_MAPPING_DATA_ID");

    AWSCloudAuthIntakeMappingUpdateRequest body =
        new AWSCloudAuthIntakeMappingUpdateRequest()
            .data(
                new AWSCloudAuthIntakeMappingUpdateData()
                    .type(AWSCloudAuthIntakeMappingType.AWS_CLOUD_AUTH_INTAKE_MAPPING)
                    .attributes(
                        new AWSCloudAuthIntakeMappingUpdateAttributes()
                            .capabilities(Collections.singletonList("par_enrollment"))));

    try {
      AWSCloudAuthIntakeMappingResponse result =
          apiInstance.updateAWSCloudAuthIntakeMapping(AWS_CLOUD_AUTH_INTAKE_MAPPING_DATA_ID, body);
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
