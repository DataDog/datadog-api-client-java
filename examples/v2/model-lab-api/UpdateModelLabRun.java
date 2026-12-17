// Update a Model Lab run returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ModelLabApiApi;
import com.datadog.api.client.v2.model.ModelLabRunResponse;
import com.datadog.api.client.v2.model.ModelLabRunType;
import com.datadog.api.client.v2.model.ModelLabRunUpdateDataAttributesRequest;
import com.datadog.api.client.v2.model.ModelLabRunUpdateDataRequest;
import com.datadog.api.client.v2.model.ModelLabRunUpdateRequest;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateModelLabRun", true);
    ModelLabApiApi apiInstance = new ModelLabApiApi(defaultClient);

    ModelLabRunUpdateRequest body =
        new ModelLabRunUpdateRequest()
            .data(
                new ModelLabRunUpdateDataRequest()
                    .id("42")
                    .type(ModelLabRunType.RUNS)
                    .attributes(
                        new ModelLabRunUpdateDataAttributesRequest().name("llama-8b sweep 3")));

    try {
      ModelLabRunResponse result = apiInstance.updateModelLabRun(42L, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ModelLabApiApi#updateModelLabRun");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
