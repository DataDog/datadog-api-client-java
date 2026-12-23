// Create an incident ServiceNow record returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentIntegrationMetadataResponse;
import com.datadog.api.client.v2.model.IncidentServiceNowRecordDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentServiceNowRecordDataRequest;
import com.datadog.api.client.v2.model.IncidentServiceNowRecordPromptType;
import com.datadog.api.client.v2.model.IncidentServiceNowRecordRequest;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createIncidentServiceNowRecord", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    IncidentServiceNowRecordRequest body =
        new IncidentServiceNowRecordRequest()
            .data(
                new IncidentServiceNowRecordDataRequest()
                    .type(IncidentServiceNowRecordPromptType.INCIDENT_SERVICENOW_RECORD_PROMPT)
                    .attributes(
                        new IncidentServiceNowRecordDataAttributesRequest()
                            .instanceName("my-instance")
                            .assignmentGroup("IT Support")
                            .configurationItemMapping("my-service")
                            .recordId("abc123def456")));

    try {
      IncidentIntegrationMetadataResponse result =
          apiInstance.createIncidentServiceNowRecord("incident_id", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IncidentsApi#createIncidentServiceNowRecord");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
