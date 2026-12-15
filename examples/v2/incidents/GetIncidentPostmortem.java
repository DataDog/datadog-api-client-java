// Get incident postmortem returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.api.IncidentsApi.GetIncidentPostmortemOptionalParameters;
import com.datadog.api.client.v2.model.IncidentPostmortemRelatedObject;
import com.datadog.api.client.v2.model.IncidentPostmortemResponse;
import java.util.Arrays;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.getIncidentPostmortem", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    // there is a valid "incident" in the system
    String INCIDENT_DATA_ID = System.getenv("INCIDENT_DATA_ID");

    try {
      IncidentPostmortemResponse result =
          apiInstance.getIncidentPostmortem(
              INCIDENT_DATA_ID,
              new GetIncidentPostmortemOptionalParameters()
                  .include(
                      Arrays.asList(
                          IncidentPostmortemRelatedObject.INCIDENT,
                          IncidentPostmortemRelatedObject.LAST_MODIFIED_BY_USER)));
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IncidentsApi#getIncidentPostmortem");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
