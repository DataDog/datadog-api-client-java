// Create an incident Google Chat configuration returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentGoogleChatConfigurationDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentGoogleChatConfigurationDataRequest;
import com.datadog.api.client.v2.model.IncidentGoogleChatConfigurationRelationshipsRequest;
import com.datadog.api.client.v2.model.IncidentGoogleChatConfigurationRequest;
import com.datadog.api.client.v2.model.IncidentGoogleChatConfigurationResponse;
import com.datadog.api.client.v2.model.IncidentGoogleChatConfigurationType;
import com.datadog.api.client.v2.model.IncidentTypeType;
import com.datadog.api.client.v2.model.RelationshipToIncidentType;
import com.datadog.api.client.v2.model.RelationshipToIncidentTypeData;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createIncidentGoogleChatConfiguration", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    IncidentGoogleChatConfigurationRequest body =
        new IncidentGoogleChatConfigurationRequest()
            .data(
                new IncidentGoogleChatConfigurationDataRequest()
                    .type(IncidentGoogleChatConfigurationType.GOOGLE_CHAT_CONFIGURATIONS)
                    .attributes(
                        new IncidentGoogleChatConfigurationDataAttributesRequest()
                            .domainId("my-domain")
                            .spaceNameTemplate("{{incident.title}}")
                            .spaceTimeZone("America/New_York")
                            .spaceTargetAudienceId("123456789"))
                    .relationships(
                        new IncidentGoogleChatConfigurationRelationshipsRequest()
                            .incidentType(
                                new RelationshipToIncidentType()
                                    .data(
                                        new RelationshipToIncidentTypeData()
                                            .id("00000000-0000-0000-0000-000000000000")
                                            .type(IncidentTypeType.INCIDENT_TYPES)))));

    try {
      IncidentGoogleChatConfigurationResponse result =
          apiInstance.createIncidentGoogleChatConfiguration(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling IncidentsApi#createIncidentGoogleChatConfiguration");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
