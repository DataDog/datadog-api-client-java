// Create an incident transition form returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentTransitionFormDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentTransitionFormDataRequest;
import com.datadog.api.client.v2.model.IncidentTransitionFormElement;
import com.datadog.api.client.v2.model.IncidentTransitionFormElementType;
import com.datadog.api.client.v2.model.IncidentTransitionFormIncidentTypeRelationship;
import com.datadog.api.client.v2.model.IncidentTransitionFormIncidentTypeRelationshipData;
import com.datadog.api.client.v2.model.IncidentTransitionFormRelationshipsRequest;
import com.datadog.api.client.v2.model.IncidentTransitionFormRequest;
import com.datadog.api.client.v2.model.IncidentTransitionFormResponse;
import com.datadog.api.client.v2.model.IncidentTransitionFormType;
import com.datadog.api.client.v2.model.IncidentTypeType;
import java.util.Collections;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createIncidentTransitionForm", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    IncidentTransitionFormRequest body =
        new IncidentTransitionFormRequest()
            .data(
                new IncidentTransitionFormDataRequest()
                    .type(IncidentTransitionFormType.TRANSITION_FORMS)
                    .attributes(
                        new IncidentTransitionFormDataAttributesRequest()
                            .incidentState("resolved")
                            .elements(
                                Collections.singletonList(
                                    new IncidentTransitionFormElement()
                                        .elementType(
                                            IncidentTransitionFormElementType.USER_DEFINED_FIELD)
                                        .objectId("00000000-0000-0000-0000-000000000003")
                                        .required(true))))
                    .relationships(
                        new IncidentTransitionFormRelationshipsRequest()
                            .incidentType(
                                new IncidentTransitionFormIncidentTypeRelationship()
                                    .data(
                                        new IncidentTransitionFormIncidentTypeRelationshipData()
                                            .id(
                                                UUID.fromString(
                                                    "00000000-0000-0000-0000-000000000001"))
                                            .type(IncidentTypeType.INCIDENT_TYPES)))));

    try {
      IncidentTransitionFormResponse result = apiInstance.createIncidentTransitionForm(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IncidentsApi#createIncidentTransitionForm");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
