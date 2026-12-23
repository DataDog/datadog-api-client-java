// Create an incident timestamp override returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.model.IncidentTimestampOverrideDataAttributesRequest;
import com.datadog.api.client.v2.model.IncidentTimestampOverrideDataRequest;
import com.datadog.api.client.v2.model.IncidentTimestampOverrideRequest;
import com.datadog.api.client.v2.model.IncidentTimestampOverrideResponse;
import com.datadog.api.client.v2.model.IncidentTimestampOverrideType;
import com.datadog.api.client.v2.model.IncidentTimestampType;
import java.time.OffsetDateTime;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createTimestampOverride", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    IncidentTimestampOverrideRequest body =
        new IncidentTimestampOverrideRequest()
            .data(
                new IncidentTimestampOverrideDataRequest()
                    .type(IncidentTimestampOverrideType.INCIDENTS_TIMESTAMP_OVERRIDES)
                    .attributes(
                        new IncidentTimestampOverrideDataAttributesRequest()
                            .timestampType(IncidentTimestampType.DETECTED)
                            .timestampValue(OffsetDateTime.parse("2024-01-01T10:00:00.000Z"))));

    try {
      IncidentTimestampOverrideResponse result =
          apiInstance.createTimestampOverride("incident_id", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling IncidentsApi#createTimestampOverride");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
