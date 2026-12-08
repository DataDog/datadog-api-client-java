// Search remediation groups filtered by host and container vulnerabilities returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.SecurityMonitoringApi;
import com.datadog.api.client.v2.api.SecurityMonitoringApi.SearchRemediationGroupsOptionalParameters;
import com.datadog.api.client.v2.model.RemediationGroupFindingType;
import com.datadog.api.client.v2.model.SearchRemediationGroupsResponse;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.searchRemediationGroups", true);
    SecurityMonitoringApi apiInstance = new SecurityMonitoringApi(defaultClient);

    try {
      SearchRemediationGroupsResponse result =
          apiInstance.searchRemediationGroups(
              new SearchRemediationGroupsOptionalParameters()
                  .filterFindingType(
                      Collections.singletonList(
                          RemediationGroupFindingType.HOST_AND_CONTAINER_VULNERABILITY)));
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling SecurityMonitoringApi#searchRemediationGroups");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
