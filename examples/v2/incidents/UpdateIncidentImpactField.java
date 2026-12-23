// Update an incident impact field returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentImpactFieldChoice;
import com.datadog.api.client.v2.model.IncidentImpactFieldDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentImpactFieldDataRequest;
import com.datadog.api.client.v2.model.IncidentImpactFieldRelationshipsRequest;
import com.datadog.api.client.v2.model.IncidentImpactFieldRequest;
import com.datadog.api.client.v2.model.IncidentImpactFieldResponse;
import com.datadog.api.client.v2.model.IncidentImpactFieldType;
import com.datadog.api.client.v2.model.IncidentImpactFieldValueType;
import com.datadog.api.client.v2.model.IncidentTypeType;
import com.datadog.api.client.v2.model.RelationshipToIncidentType;
import com.datadog.api.client.v2.model.RelationshipToIncidentTypeData;
import java.util.Collections;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateIncidentImpactField", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    IncidentImpactFieldRequest body =
        new IncidentImpactFieldRequest()
            .data(
                new IncidentImpactFieldDataRequest()
                    .type(IncidentImpactFieldType.IMPACT_FIELDS)
                    .attributes(
                        new IncidentImpactFieldDataAttributesRequest()
                            .name("customer_impact_scope")
                            .displayName("Customer Impact Scope")
                            .fieldType(IncidentImpactFieldValueType.DROPDOWN)
                            .tagKey("env")
                            .fieldChoices(
                                Collections.singletonList(
                                    new IncidentImpactFieldChoice()
                                        .value("critical")
                                        .displayName("Critical")
                                        .description("Affects all customers"))))
                    .relationships(
                        new IncidentImpactFieldRelationshipsRequest()
                            .incidentType(
                                new RelationshipToIncidentType()
                                    .data(
                                        new RelationshipToIncidentTypeData()
                                            .id("00000000-0000-0000-0000-000000000000")
                                            .type(IncidentTypeType.INCIDENT_TYPES)))));

    try {
      IncidentImpactFieldResponse result =
          apiInstance.updateIncidentImpactField(
              UUID.fromString("9b1deb4d-3b7d-4bad-9bdd-2b0d7b3dcb6d"), body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IncidentsApi#updateIncidentImpactField");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
