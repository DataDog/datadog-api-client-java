// Create an API data scanner returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ApplicationSecurityApi;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerCondition;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerConditionOperator;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerConditionOptions;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerConditionParameters;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerCreateAttributes;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerCreateData;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerCreateRequest;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerResponse;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerTags;
import com.datadog.api.client.v2.model.ApplicationSecurityDataScannerType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createApplicationSecurityDataScanner", true);
    ApplicationSecurityApi apiInstance = new ApplicationSecurityApi(defaultClient);

    ApplicationSecurityDataScannerCreateRequest body =
        new ApplicationSecurityDataScannerCreateRequest()
            .data(
                new ApplicationSecurityDataScannerCreateData()
                    .type(ApplicationSecurityDataScannerType.APPLICATION_SECURITY_DATA_SCANNER)
                    .attributes(
                        new ApplicationSecurityDataScannerCreateAttributes()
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
                                    .type("token"))));

    try {
      ApplicationSecurityDataScannerResponse result =
          apiInstance.createApplicationSecurityDataScanner(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling ApplicationSecurityApi#createApplicationSecurityDataScanner");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
