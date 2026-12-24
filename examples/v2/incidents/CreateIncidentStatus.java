// Create an incident status returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentStatusCategory;
import com.datadog.api.client.v2.model.IncidentStatusColor;
import com.datadog.api.client.v2.model.IncidentStatusDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentStatusDataRequest;
import com.datadog.api.client.v2.model.IncidentStatusIncidentTypeRelationship;
import com.datadog.api.client.v2.model.IncidentStatusIncidentTypeRelationshipData;
import com.datadog.api.client.v2.model.IncidentStatusRelationshipsRequest;
import com.datadog.api.client.v2.model.IncidentStatusRequest;
import com.datadog.api.client.v2.model.IncidentStatusResponse;
import com.datadog.api.client.v2.model.IncidentStatusType;
import com.datadog.api.client.v2.model.IncidentTypeType;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createIncidentStatus", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    // there is a valid "incident_type" in the system
    String INCIDENT_TYPE_DATA_ID = System.getenv("INCIDENT_TYPE_DATA_ID");

    IncidentStatusRequest body =
        new IncidentStatusRequest()
            .data(
                new IncidentStatusDataRequest()
                    .type(IncidentStatusType.INCIDENT_STATUSES)
                    .attributes(
                        new IncidentStatusDataAttributesRequest()
                            .name("Example-Incident")
                            .description("The team is investigating the cause of the incident.")
                            .color(IncidentStatusColor.RED)
                            .category(IncidentStatusCategory.LIVE)
                            .isDefault(false)
                            .enabled(true))
                    .relationships(
                        new IncidentStatusRelationshipsRequest()
                            .incidentType(
                                new IncidentStatusIncidentTypeRelationship()
                                    .data(
                                        new IncidentStatusIncidentTypeRelationshipData()
                                            .id(INCIDENT_TYPE_DATA_ID)
                                            .type(IncidentTypeType.INCIDENT_TYPES)))));

    try {
      IncidentStatusResponse result = apiInstance.createIncidentStatus(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IncidentsApi#createIncidentStatus");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
