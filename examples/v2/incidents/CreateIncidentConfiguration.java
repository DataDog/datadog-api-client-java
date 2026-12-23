// Create an incident configuration returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentConfigurationDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentConfigurationDataRequest;
import com.datadog.api.client.v2.model.IncidentConfigurationRequest;
import com.datadog.api.client.v2.model.IncidentConfigurationResponse;
import com.datadog.api.client.v2.model.IncidentConfigurationType;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createIncidentConfiguration", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    IncidentConfigurationRequest body =
        new IncidentConfigurationRequest()
            .data(
                new IncidentConfigurationDataRequest()
                    .type(IncidentConfigurationType.INCIDENTS_CONFIGURATIONS)
                    .attributes(
                        new IncidentConfigurationDataAttributesRequest()
                            .includeInSearch(true)
                            .includeInAnalytics(true)
                            .executeIntegrations(true)
                            .executeNotificationRules(true)));

    try {
      IncidentConfigurationResponse result =
          apiInstance.createIncidentConfiguration("incident_id", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IncidentsApi#createIncidentConfiguration");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
