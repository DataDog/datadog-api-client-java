// Update an AWS cloud authentication intake mapping returns "OK" response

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

    AWSCloudAuthIntakeMappingUpdateRequest body =
        new AWSCloudAuthIntakeMappingUpdateRequest()
            .data(
                new AWSCloudAuthIntakeMappingUpdateData()
                    .attributes(
                        new AWSCloudAuthIntakeMappingUpdateAttributes()
                            .arnPattern("arn:aws:sts::123456789012:assumed-role/DatadogAgentRole/*")
                            .capabilities(Collections.singletonList("par_enrollment")))
                    .id("c5c758c6-18c2-4484-ae3f-46b84128404a")
                    .type(AWSCloudAuthIntakeMappingType.AWS_CLOUD_AUTH_INTAKE_MAPPING));

    try {
      AWSCloudAuthIntakeMappingResponse result =
          apiInstance.updateAWSCloudAuthIntakeMapping("d6d869d7-29d3-5595-bf40-57c95235cf5b", body);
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
