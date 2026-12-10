// Bulk update detection rule activations returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentRuleActivationBulkItem;
import com.datadog.api.client.v2.model.SecurityAgentRuleActivationsBulkUpdateAttributes;
import com.datadog.api.client.v2.model.SecurityAgentRuleActivationsBulkUpdateData;
import com.datadog.api.client.v2.model.SecurityAgentRuleActivationsBulkUpdateRequest;
import com.datadog.api.client.v2.model.SecurityAgentRuleActivationsBulkUpdateResponse;
import com.datadog.api.client.v2.model.SecurityAgentRuleActivationsBulkUpdateType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateSecurityAgentRuleActivations", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    SecurityAgentRuleActivationsBulkUpdateRequest body =
        new SecurityAgentRuleActivationsBulkUpdateRequest()
            .data(
                new SecurityAgentRuleActivationsBulkUpdateData()
                    .attributes(
                        new SecurityAgentRuleActivationsBulkUpdateAttributes()
                            .rules(
                                Collections.singletonList(
                                    new SecurityAgentRuleActivationBulkItem()
                                        .enabled(true)
                                        .ruleId("abc-def-ghi"))))
                    .type(SecurityAgentRuleActivationsBulkUpdateType.RULE_ACTIVATIONS_BULK_UPDATE));

    try {
      SecurityAgentRuleActivationsBulkUpdateResponse result =
          apiInstance.updateSecurityAgentRuleActivations(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling BitsSecurityAnalystApi#updateSecurityAgentRuleActivations");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
