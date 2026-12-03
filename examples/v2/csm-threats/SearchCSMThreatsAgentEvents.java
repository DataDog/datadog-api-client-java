// Search Workload Protection agent events returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.CsmThreatsApi;
import com.datadog.api.client.v2.api.CsmThreatsApi.SearchCSMThreatsAgentEventsOptionalParameters;
import com.datadog.api.client.v2.model.CSMThreatsAgentEventsQueryFilter;
import com.datadog.api.client.v2.model.CSMThreatsAgentEventsQueryOptions;
import com.datadog.api.client.v2.model.CSMThreatsAgentEventsQueryPageOptions;
import com.datadog.api.client.v2.model.CSMThreatsAgentEventsResponse;
import com.datadog.api.client.v2.model.CSMThreatsAgentEventsSearchRequest;
import com.datadog.api.client.v2.model.CSMThreatsAgentEventsSort;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    CsmThreatsApi apiInstance = new CsmThreatsApi(defaultClient);

    CSMThreatsAgentEventsSearchRequest body =
        new CSMThreatsAgentEventsSearchRequest()
            .filter(
                new CSMThreatsAgentEventsQueryFilter()
                    .from("now-15m")
                    .includeInternalEvents(false)
                    .query("@evt.name:exec")
                    .to("now"))
            .options(new CSMThreatsAgentEventsQueryOptions().timeOffset(3600L))
            .page(
                new CSMThreatsAgentEventsQueryPageOptions()
                    .cursor(
                        "eyJzdGFydEF0IjoiQVFBQUFYS2tMS3pPbm40NGV3QUFBQUJCV0V0clRFdDZVbG8zY3pCRmNsbHJiVmxDWlEifQ==")
                    .limit(25))
            .sort(CSMThreatsAgentEventsSort.TIMESTAMP_ASCENDING);

    try {
      CSMThreatsAgentEventsResponse result =
          apiInstance.searchCSMThreatsAgentEvents(
              new SearchCSMThreatsAgentEventsOptionalParameters().body(body));
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling CsmThreatsApi#searchCSMThreatsAgentEvents");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
