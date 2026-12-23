// Create an incident rule returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentRuleCondition;
import com.datadog.api.client.v2.model.IncidentRuleDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentRuleDataRequest;
import com.datadog.api.client.v2.model.IncidentRuleExecutionType;
import com.datadog.api.client.v2.model.IncidentRuleQueryCondition;
import com.datadog.api.client.v2.model.IncidentRuleRequest;
import com.datadog.api.client.v2.model.IncidentRuleResponse;
import com.datadog.api.client.v2.model.IncidentRuleTaskIDType;
import com.datadog.api.client.v2.model.IncidentRuleTriggerType;
import com.datadog.api.client.v2.model.IncidentRuleType;
import java.util.Arrays;
import java.util.Collections;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createIncidentRule", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    IncidentRuleRequest body =
        new IncidentRuleRequest()
            .data(
                new IncidentRuleDataRequest()
                    .type(IncidentRuleType.INCIDENT_RULES)
                    .attributes(
                        new IncidentRuleDataAttributesRequest()
                            .executionType(IncidentRuleExecutionType.SINGLE_EXECUTION)
                            .conditionTableType(1L)
                            .condition(
                                new IncidentRuleQueryCondition()
                                    .rawQuery("severity:SEV-1")
                                    .normalizedQuery("severity:SEV-1"))
                            .conditions(
                                Collections.singletonList(
                                    new IncidentRuleCondition()
                                        .field("severity")
                                        .values(Arrays.asList("SEV-1", "SEV-2"))))
                            .matchAnyCondition(false)
                            .taskId(IncidentRuleTaskIDType.NOTIFY_INCIDENT_HANDLES_JOB)
                            .taskPayload("{}")
                            .enabled(true)
                            .incidentTypeUuid(
                                UUID.fromString("00000000-0000-0000-0000-000000000000"))
                            .trigger(IncidentRuleTriggerType.INCIDENT_CREATED_TRIGGER)));

    try {
      IncidentRuleResponse result = apiInstance.createIncidentRule(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IncidentsApi#createIncidentRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
