// Create a saved filter accepts an empty creation type

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.FeatureFlagsApi;
import com.datadog.api.client.v2.model.CreateSavedFilterAttributes;
import com.datadog.api.client.v2.model.CreateSavedFilterCreationType;
import com.datadog.api.client.v2.model.CreateSavedFilterData;
import com.datadog.api.client.v2.model.CreateSavedFilterRequest;
import com.datadog.api.client.v2.model.SavedFilterConditionOperator;
import com.datadog.api.client.v2.model.SavedFilterConditionRequest;
import com.datadog.api.client.v2.model.SavedFilterDataType;
import com.datadog.api.client.v2.model.SavedFilterResponse;
import com.datadog.api.client.v2.model.SavedFilterTargetingRuleRequest;
import java.util.Arrays;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    FeatureFlagsApi apiInstance = new FeatureFlagsApi(defaultClient);

    CreateSavedFilterRequest body =
        new CreateSavedFilterRequest()
            .data(
                new CreateSavedFilterData()
                    .type(SavedFilterDataType.SAVED_FILTERS)
                    .attributes(
                        new CreateSavedFilterAttributes()
                            .name("Test create saved filter Example-Feature-Flag")
                            .targetingRules(
                                Collections.singletonList(
                                    new SavedFilterTargetingRuleRequest()
                                        .conditions(
                                            Collections.singletonList(
                                                new SavedFilterConditionRequest()
                                                    .operator(SavedFilterConditionOperator.ONE_OF)
                                                    .attribute(
                                                        "test_saved_filter_example-feature-flag")
                                                    .value(
                                                        Arrays.asList(
                                                            "test-user-1", "test-user-2"))))))
                            .creationType(CreateSavedFilterCreationType.DEFAULT)));

    try {
      SavedFilterResponse result = apiInstance.createSavedFilter(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling FeatureFlagsApi#createSavedFilter");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
