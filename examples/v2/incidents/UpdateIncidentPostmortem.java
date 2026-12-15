// Update incident postmortem returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentPostmortemResponse;
import com.datadog.api.client.v2.model.IncidentPostmortemStatus;
import com.datadog.api.client.v2.model.IncidentPostmortemType;
import com.datadog.api.client.v2.model.IncidentPostmortemUpdateAttributes;
import com.datadog.api.client.v2.model.IncidentPostmortemUpdateData;
import com.datadog.api.client.v2.model.IncidentPostmortemUpdateRequest;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateIncidentPostmortem", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    // there is a valid "incident" in the system
    String INCIDENT_DATA_ID = System.getenv("INCIDENT_DATA_ID");

    // there is a valid "incident_postmortem" in the system
    String INCIDENT_POSTMORTEM_DATA_ID = System.getenv("INCIDENT_POSTMORTEM_DATA_ID");

    IncidentPostmortemUpdateRequest body =
        new IncidentPostmortemUpdateRequest()
            .data(
                new IncidentPostmortemUpdateData()
                    .id(INCIDENT_POSTMORTEM_DATA_ID)
                    .type(IncidentPostmortemType.INCIDENT_POSTMORTEMS)
                    .attributes(
                        new IncidentPostmortemUpdateAttributes()
                            .status(IncidentPostmortemStatus.COMPLETED)));

    try {
      IncidentPostmortemResponse result =
          apiInstance.updateIncidentPostmortem(INCIDENT_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IncidentsApi#updateIncidentPostmortem");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
