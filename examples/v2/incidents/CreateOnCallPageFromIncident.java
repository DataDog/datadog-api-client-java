// Create an on-call page from an incident returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentCreateOnCallPageDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentCreateOnCallPageDataRequest;
import com.datadog.api.client.v2.model.IncidentCreateOnCallPageRequest;
import com.datadog.api.client.v2.model.IncidentCreatePageFromIncidentType;
import com.datadog.api.client.v2.model.IncidentPageRoleReference;
import com.datadog.api.client.v2.model.IncidentPageRoleType;
import com.datadog.api.client.v2.model.IncidentPageTarget;
import com.datadog.api.client.v2.model.IncidentPageTargetType;
import com.datadog.api.client.v2.model.IncidentPageUUIDResponse;
import java.util.Collections;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createOnCallPageFromIncident", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    IncidentCreateOnCallPageRequest body =
        new IncidentCreateOnCallPageRequest()
            .data(
                new IncidentCreateOnCallPageDataRequest()
                    .type(IncidentCreatePageFromIncidentType.PAGE)
                    .attributes(
                        new IncidentCreateOnCallPageDataAttributesRequest()
                            .title("Production outage - SEV-1")
                            .description("A critical incident affecting production systems.")
                            .services(Collections.singletonList("web-store"))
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
      IncidentPageUUIDResponse result =
          apiInstance.createOnCallPageFromIncident("incident_id", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IncidentsApi#createOnCallPageFromIncident");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
