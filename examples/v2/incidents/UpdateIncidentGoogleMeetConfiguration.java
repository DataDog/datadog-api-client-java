// Update an incident Google Meet configuration returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentGoogleMeetConfigurationPatchDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentGoogleMeetConfigurationPatchDataRequest;
import com.datadog.api.client.v2.model.IncidentGoogleMeetConfigurationPatchRequest;
import com.datadog.api.client.v2.model.IncidentGoogleMeetConfigurationResponse;
import com.datadog.api.client.v2.model.IncidentGoogleMeetConfigurationType;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateIncidentGoogleMeetConfiguration", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    IncidentGoogleMeetConfigurationPatchRequest body =
        new IncidentGoogleMeetConfigurationPatchRequest()
            .data(
                new IncidentGoogleMeetConfigurationPatchDataRequest()
                    .id(UUID.fromString("00000000-0000-0000-0000-000000000000"))
                    .type(IncidentGoogleMeetConfigurationType.GOOGLE_MEET_CONFIGURATIONS)
                    .attributes(
                        new IncidentGoogleMeetConfigurationPatchDataAttributesRequest()
                            .allowManualMeetingCreation(true)
                            .autoSummarize(false)));

    try {
      IncidentGoogleMeetConfigurationResponse result =
          apiInstance.updateIncidentGoogleMeetConfiguration(
              UUID.fromString("9b1deb4d-3b7d-4bad-9bdd-2b0d7b3dcb6d"), body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling IncidentsApi#updateIncidentGoogleMeetConfiguration");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
