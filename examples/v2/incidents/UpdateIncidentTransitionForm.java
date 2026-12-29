// Update an incident transition form returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentTransitionFormPatchDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentTransitionFormPatchDataRequest;
import com.datadog.api.client.v2.model.IncidentTransitionFormPatchRequest;
import com.datadog.api.client.v2.model.IncidentTransitionFormResponse;
import com.datadog.api.client.v2.model.IncidentTransitionFormType;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateIncidentTransitionForm", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    // there is a valid "incident_transition_form" in the system
    UUID INCIDENT_TRANSITION_FORM_DATA_ID = null;
    try {
      INCIDENT_TRANSITION_FORM_DATA_ID =
          UUID.fromString(System.getenv("INCIDENT_TRANSITION_FORM_DATA_ID"));
    } catch (IllegalArgumentException e) {
      System.err.println("Error parsing UUID: " + e.getMessage());
    }

    IncidentTransitionFormPatchRequest body =
        new IncidentTransitionFormPatchRequest()
            .data(
                new IncidentTransitionFormPatchDataRequest()
                    .id(INCIDENT_TRANSITION_FORM_DATA_ID)
                    .type(IncidentTransitionFormType.TRANSITION_FORMS)
                    .attributes(new IncidentTransitionFormPatchDataAttributesRequest()));

    try {
      IncidentTransitionFormResponse result =
          apiInstance.updateIncidentTransitionForm(INCIDENT_TRANSITION_FORM_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IncidentsApi#updateIncidentTransitionForm");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
