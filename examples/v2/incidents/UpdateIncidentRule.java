// Update an incident rule returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentRuleCondition;
import com.datadog.api.client.v2.model.IncidentRulePatchDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentRulePatchDataRequest;
import com.datadog.api.client.v2.model.IncidentRulePatchRequest;
import com.datadog.api.client.v2.model.IncidentRuleQueryCondition;
import com.datadog.api.client.v2.model.IncidentRuleResponse;
import com.datadog.api.client.v2.model.IncidentRuleTriggerType;
import com.datadog.api.client.v2.model.IncidentRuleType;
import java.util.Arrays;
import java.util.Collections;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateIncidentRule", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    IncidentRulePatchRequest body =
        new IncidentRulePatchRequest()
            .data(
                new IncidentRulePatchDataRequest()
                    .id(UUID.fromString("00000000-0000-0000-0000-000000000000"))
                    .type(IncidentRuleType.INCIDENT_RULES)
                    .attributes(
                        new IncidentRulePatchDataAttributesRequest()
                            .condition(
                                new IncidentRuleQueryCondition()
                                    .rawQuery("severity:SEV-1")
                                    .normalizedQuery("severity:SEV-1"))
                            .conditions(
                                Collections.singletonList(
                                    new IncidentRuleCondition()
                                        .field("severity")
                                        .values(Arrays.asList("SEV-1", "SEV-2"))))
                            .taskPayload("{}")
                            .enabled(true)
                            .trigger(IncidentRuleTriggerType.INCIDENT_CREATED_TRIGGER)));

    try {
      IncidentRuleResponse result =
          apiInstance.updateIncidentRule(
              UUID.fromString("9b1deb4d-3b7d-4bad-9bdd-2b0d7b3dcb6d"), body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IncidentsApi#updateIncidentRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
