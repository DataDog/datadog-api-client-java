// Link a page to an incident returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentIntegrationMetadataResponse;
import com.datadog.api.client.v2.model.IncidentOnCallPageDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentOnCallPageDataRequest;
import com.datadog.api.client.v2.model.IncidentOnCallPageLinkRequest;
import com.datadog.api.client.v2.model.IncidentOnCallPageTarget;
import com.datadog.api.client.v2.model.IncidentOnCallPageType;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.linkPageToIncident", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    IncidentOnCallPageLinkRequest body =
        new IncidentOnCallPageLinkRequest()
            .data(
                new IncidentOnCallPageDataRequest()
                    .id("PAGE-12345")
                    .type(IncidentOnCallPageType.PAGE)
                    .attributes(
                        new IncidentOnCallPageDataAttributesRequest()
                            .key("PAGE-12345")
                            .teamId("team-abc-123")
                            .pageTarget(
                                new IncidentOnCallPageTarget()
                                    .type("team_handle")
                                    .identifier("my-oncall-team"))));

    try {
      IncidentIntegrationMetadataResponse result =
          apiInstance.linkPageToIncident("incident_id", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IncidentsApi#linkPageToIncident");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
