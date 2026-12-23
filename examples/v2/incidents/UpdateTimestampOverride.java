// Update an incident timestamp override returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentTimestampOverridePatchDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentTimestampOverridePatchDataRequest;
import com.datadog.api.client.v2.model.IncidentTimestampOverridePatchRequest;
import com.datadog.api.client.v2.model.IncidentTimestampOverrideResponse;
import com.datadog.api.client.v2.model.IncidentTimestampOverrideType;
import java.time.OffsetDateTime;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateTimestampOverride", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    IncidentTimestampOverridePatchRequest body =
        new IncidentTimestampOverridePatchRequest()
            .data(
                new IncidentTimestampOverridePatchDataRequest()
                    .id(UUID.fromString("00000000-0000-0000-0000-000000000000"))
                    .type(IncidentTimestampOverrideType.INCIDENTS_TIMESTAMP_OVERRIDES)
                    .attributes(
                        new IncidentTimestampOverridePatchDataAttributesRequest()
                            .timestampValue(OffsetDateTime.parse("2024-01-01T10:00:00.000Z"))));

    try {
      IncidentTimestampOverrideResponse result =
          apiInstance.updateTimestampOverride(
              "incident_id", UUID.fromString("9b1deb4d-3b7d-4bad-9bdd-2b0d7b3dcb6d"), body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IncidentsApi#updateTimestampOverride");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
