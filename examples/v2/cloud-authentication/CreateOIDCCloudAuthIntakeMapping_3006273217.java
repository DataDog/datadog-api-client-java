// Create a Custom OIDC intake mapping with workload capabilities

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.CloudAuthenticationApi;
import com.datadog.api.client.v2.model.OIDCCloudAuthClaimMatchMode;
import com.datadog.api.client.v2.model.OIDCCloudAuthClaimMatcherCreate;
import com.datadog.api.client.v2.model.OIDCCloudAuthIntakeMappingCreateAttributes;
import com.datadog.api.client.v2.model.OIDCCloudAuthIntakeMappingCreateData;
import com.datadog.api.client.v2.model.OIDCCloudAuthIntakeMappingCreateRequest;
import com.datadog.api.client.v2.model.OIDCCloudAuthIntakeMappingResponse;
import com.datadog.api.client.v2.model.OIDCCloudAuthIntakeMappingType;
import java.util.Collections;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createOIDCCloudAuthIntakeMapping", true);
    CloudAuthenticationApi apiInstance = new CloudAuthenticationApi(defaultClient);

    // there is a valid "oidc_cloud_auth_provider" in the system
    UUID OIDC_CLOUD_AUTH_PROVIDER_DATA_ID = null;
    try {
      OIDC_CLOUD_AUTH_PROVIDER_DATA_ID =
          UUID.fromString(System.getenv("OIDC_CLOUD_AUTH_PROVIDER_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    OIDCCloudAuthIntakeMappingCreateRequest body =
        new OIDCCloudAuthIntakeMappingCreateRequest()
            .data(
                new OIDCCloudAuthIntakeMappingCreateData()
                    .type(OIDCCloudAuthIntakeMappingType.CUSTOM_OIDC_INTAKE_MAPPING)
                    .attributes(
                        new OIDCCloudAuthIntakeMappingCreateAttributes()
                            .providerId(OIDC_CLOUD_AUTH_PROVIDER_DATA_ID)
                            .claimMatchers(
                                Collections.singletonList(
                                    new OIDCCloudAuthClaimMatcherCreate()
                                        .claim("sub")
                                        .mode(OIDCCloudAuthClaimMatchMode.EXACT)
                                        .values(
                                            Collections.singletonList(
                                                "system:serviceaccount:agents:example-par-agent"))))
                            .capabilities(Collections.singletonList("par_enrollment"))));

    try {
      OIDCCloudAuthIntakeMappingResponse result =
          apiInstance.createOIDCCloudAuthIntakeMapping(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling CloudAuthenticationApi#createOIDCCloudAuthIntakeMapping");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
