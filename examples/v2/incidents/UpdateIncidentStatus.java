// Update an incident status returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentStatusColor;
import com.datadog.api.client.v2.model.IncidentStatusPatchDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentStatusPatchDataRequest;
import com.datadog.api.client.v2.model.IncidentStatusPatchRequest;
import com.datadog.api.client.v2.model.IncidentStatusResponse;
import com.datadog.api.client.v2.model.IncidentStatusType;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateIncidentStatus", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    // there is a valid "incident_status" in the system
    UUID INCIDENT_STATUS_DATA_ID = null;
    try {
      INCIDENT_STATUS_DATA_ID = UUID.fromString(System.getenv("INCIDENT_STATUS_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    IncidentStatusPatchRequest body =
        new IncidentStatusPatchRequest()
            .data(
                new IncidentStatusPatchDataRequest()
                    .id(INCIDENT_STATUS_DATA_ID)
                    .type(IncidentStatusType.INCIDENT_STATUSES)
                    .attributes(
                        new IncidentStatusPatchDataAttributesRequest()
                            .description("The team is investigating the cause of the incident.")
                            .color(IncidentStatusColor.ORANGE)
                            .ordinal("1.5")
                            .enabled(true)));

    try {
      IncidentStatusResponse result =
          apiInstance.updateIncidentStatus(INCIDENT_STATUS_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IncidentsApi#updateIncidentStatus");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
