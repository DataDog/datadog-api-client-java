// Create an incident Google Meet configuration returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentGoogleMeetConfigurationDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentGoogleMeetConfigurationDataRequest;
import com.datadog.api.client.v2.model.IncidentGoogleMeetConfigurationRelationshipsRequest;
import com.datadog.api.client.v2.model.IncidentGoogleMeetConfigurationRequest;
import com.datadog.api.client.v2.model.IncidentGoogleMeetConfigurationResponse;
import com.datadog.api.client.v2.model.IncidentGoogleMeetConfigurationType;
import com.datadog.api.client.v2.model.IncidentTypeType;
import com.datadog.api.client.v2.model.RelationshipToIncidentType;
import com.datadog.api.client.v2.model.RelationshipToIncidentTypeData;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createIncidentGoogleMeetConfiguration", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    IncidentGoogleMeetConfigurationRequest body =
        new IncidentGoogleMeetConfigurationRequest()
            .data(
                new IncidentGoogleMeetConfigurationDataRequest()
                    .type(IncidentGoogleMeetConfigurationType.GOOGLE_MEET_CONFIGURATIONS)
                    .attributes(
                        new IncidentGoogleMeetConfigurationDataAttributesRequest()
                            .allowManualMeetingCreation(true)
                            .autoSummarize(false))
                    .relationships(
                        new IncidentGoogleMeetConfigurationRelationshipsRequest()
                            .incidentType(
                                new RelationshipToIncidentType()
                                    .data(
                                        new RelationshipToIncidentTypeData()
                                            .id("00000000-0000-0000-0000-000000000000")
                                            .type(IncidentTypeType.INCIDENT_TYPES)))));

    try {
      IncidentGoogleMeetConfigurationResponse result =
          apiInstance.createIncidentGoogleMeetConfiguration(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling IncidentsApi#createIncidentGoogleMeetConfiguration");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
