// Update an incident configuration returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentConfigurationPatchDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentConfigurationPatchDataRequest;
import com.datadog.api.client.v2.model.IncidentConfigurationPatchRequest;
import com.datadog.api.client.v2.model.IncidentConfigurationResponse;
import com.datadog.api.client.v2.model.IncidentConfigurationType;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateIncidentConfiguration", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    IncidentConfigurationPatchRequest body =
        new IncidentConfigurationPatchRequest()
            .data(
                new IncidentConfigurationPatchDataRequest()
                    .id(UUID.fromString("00000000-0000-0000-0000-000000000000"))
                    .type(IncidentConfigurationType.INCIDENTS_CONFIGURATIONS)
                    .attributes(
                        new IncidentConfigurationPatchDataAttributesRequest()
                            .includeInSearch(true)
                            .includeInAnalytics(true)
                            .executeIntegrations(true)
                            .executeNotificationRules(true)));

    try {
      IncidentConfigurationResponse result =
          apiInstance.updateIncidentConfiguration("incident_id", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IncidentsApi#updateIncidentConfiguration");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
