// Create a page from an incident returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentCreatePageFromIncidentDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentCreatePageFromIncidentDataRequest;
import com.datadog.api.client.v2.model.IncidentCreatePageFromIncidentRequest;
import com.datadog.api.client.v2.model.IncidentCreatePageFromIncidentType;
import com.datadog.api.client.v2.model.IncidentPageRoleReference;
import com.datadog.api.client.v2.model.IncidentPageRoleType;
import com.datadog.api.client.v2.model.IncidentPageTarget;
import com.datadog.api.client.v2.model.IncidentPageTargetType;
import com.datadog.api.client.v2.model.IncidentPageUUIDResponse;
import java.util.Arrays;
import java.util.Collections;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createPageFromIncident", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    IncidentCreatePageFromIncidentRequest body =
        new IncidentCreatePageFromIncidentRequest()
            .data(
                new IncidentCreatePageFromIncidentDataRequest()
                    .type(IncidentCreatePageFromIncidentType.PAGE)
                    .attributes(
                        new IncidentCreatePageFromIncidentDataAttributesRequest()
                            .incidentPublicId("12345")
                            .title("Production outage - SEV-1")
                            .description("A critical incident affecting production systems.")
                            .services(Arrays.asList("web-store", "checkout"))
                            .tags(Collections.singletonList("env:prod"))
                            .target(
                                new IncidentPageTarget()
                                    .type(IncidentPageTargetType.TEAM_UUID)
                                    .identifier("my-team-handle"))
                            .role(
                                new IncidentPageRoleReference()
                                    .type(IncidentPageRoleType.INCIDENT_USER_DEFINED_ROLES)
                                    .id(UUID.fromString("00000000-0000-0000-0000-000000000000")))));

    try {
      IncidentPageUUIDResponse result = apiInstance.createPageFromIncident("incident_id", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IncidentsApi#createPageFromIncident");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
