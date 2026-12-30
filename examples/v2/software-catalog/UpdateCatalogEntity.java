// Patch an entity returns "ACCEPTED" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.SoftwareCatalogApi;
import com.datadog.api.client.v2.model.UpdateCatalogEntityRequest;
import com.datadog.api.client.v2.model.UpdateCatalogEntityRequestMetadata;
import com.datadog.api.client.v2.model.UpdateCatalogEntityResponse;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    SoftwareCatalogApi apiInstance = new SoftwareCatalogApi(defaultClient);

    // there is a valid "entity" in the system
    String ENTITY_DATA_0_ATTRIBUTES_NAME = System.getenv("ENTITY_DATA_0_ATTRIBUTES_NAME");

    UpdateCatalogEntityRequest body =
        new UpdateCatalogEntityRequest()
            .apiVersion("v3")
            .kind("service")
            .metadata(new UpdateCatalogEntityRequestMetadata().name(ENTITY_DATA_0_ATTRIBUTES_NAME));

    try {
      UpdateCatalogEntityResponse result = apiInstance.updateCatalogEntity(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling SoftwareCatalogApi#updateCatalogEntity");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
