// Update an API data scanner returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ApplicationSecurityApi;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerCondition;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerConditionOperator;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerConditionOptions;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerConditionParameters;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerResponse;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerTags;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerType;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerUpdateAttributes;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerUpdateData;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerUpdateRequest;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateApplicationSecurityDataScanner", true);
    ApplicationSecurityApi apiInstance = new ApplicationSecurityApi(defaultClient);

    ApplicationSecurityDataScannerUpdateRequest body =
        new ApplicationSecurityDataScannerUpdateRequest()
            .data(
                new ApplicationSecurityDataScannerUpdateData()
                    .id("2f2d5b2e-3f6a-4c8e-9a51-0b7d4c1e8f20")
                    .type(ApplicationSecurityDataScannerType.APPLICATION_SECURITY_DATA_SCANNER)
                    .attributes(
                        new ApplicationSecurityDataScannerUpdateAttributes()
                            .name("My token scanner")
                            .description("Finds API tokens in request and response parameters.")
                            .key(
                                new ApplicationSecurityDataScannerCondition()
                                    .operator(
                                        ApplicationSecurityDataScannerConditionOperator.MATCH_REGEX)
                                    .parameters(
                                        new ApplicationSecurityDataScannerConditionParameters()
                                            .regex("(?i)token")
                                            .list(Collections.singletonList("api_token"))
                                            .options(
                                                new ApplicationSecurityDataScannerConditionOptions()
                                                    .caseSensitive(false)
                                                    .minLength(8L))))
                            .value(
                                new ApplicationSecurityDataScannerCondition()
                                    .operator(
                                        ApplicationSecurityDataScannerConditionOperator.MATCH_REGEX)
                                    .parameters(
                                        new ApplicationSecurityDataScannerConditionParameters()
                                            .regex("(?i)token")
                                            .list(Collections.singletonList("api_token"))
                                            .options(
                                                new ApplicationSecurityDataScannerConditionOptions()
                                                    .caseSensitive(false)
                                                    .minLength(8L))))
                            .tags(
                                new ApplicationSecurityDataScannerTags()
                                    .category("credentials")
                                    .type("token"))
                            .isEnabled(false)));

    try {
      ApplicationSecurityDataScannerResponse result =
          apiInstance.updateApplicationSecurityDataScanner(
              "2f2d5b2e-3f6a-4c8e-9a51-0b7d4c1e8f20", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling ApplicationSecurityApi#updateApplicationSecurityDataScanner");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
