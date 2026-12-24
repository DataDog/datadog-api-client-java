// Import incident user-defined field values returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.IncidentsApi;
import com.datadog.api.client.v2.api.IncidentsApi.ImportIncidentUserDefinedFieldValuesOptionalParameters;
import com.datadog.api.client.v2.model.IncidentUserDefinedFieldResponse;
import java.io.File;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.importIncidentUserDefinedFieldValues", true);
    IncidentsApi apiInstance = new IncidentsApi(defaultClient);

    try {
      IncidentUserDefinedFieldResponse result =
          apiInstance.importIncidentUserDefinedFieldValues(
              "00000000-0000-0000-0000-000000000000",
              new File("incident-user-defined-field-values.csv"),
              new ImportIncidentUserDefinedFieldValuesOptionalParameters().columnName("service"));
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling IncidentsApi#importIncidentUserDefinedFieldValues");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
