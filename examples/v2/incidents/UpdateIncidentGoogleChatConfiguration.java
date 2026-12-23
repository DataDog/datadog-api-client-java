// Update an incident Google Chat configuration returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentGoogleChatConfigurationPatchDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentGoogleChatConfigurationPatchDataRequest;
import com.datadog.api.client.v2.model.IncidentGoogleChatConfigurationPatchRequest;
import com.datadog.api.client.v2.model.IncidentGoogleChatConfigurationResponse;
import com.datadog.api.client.v2.model.IncidentGoogleChatConfigurationType;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateIncidentGoogleChatConfiguration", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    IncidentGoogleChatConfigurationPatchRequest body =
        new IncidentGoogleChatConfigurationPatchRequest()
            .data(
                new IncidentGoogleChatConfigurationPatchDataRequest()
                    .id(UUID.fromString("00000000-0000-0000-0000-000000000000"))
                    .type(IncidentGoogleChatConfigurationType.GOOGLE_CHAT_CONFIGURATIONS)
                    .attributes(
                        new IncidentGoogleChatConfigurationPatchDataAttributesRequest()
                            .domainId("my-domain")
                            .spaceNameTemplate("{{incident.title}}")
                            .spaceTimeZone("America/New_York")
                            .spaceTargetAudienceId("123456789")));

    try {
      IncidentGoogleChatConfigurationResponse result =
          apiInstance.updateIncidentGoogleChatConfiguration(
              UUID.fromString("9b1deb4d-3b7d-4bad-9bdd-2b0d7b3dcb6d"), body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling IncidentsApi#updateIncidentGoogleChatConfiguration");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
