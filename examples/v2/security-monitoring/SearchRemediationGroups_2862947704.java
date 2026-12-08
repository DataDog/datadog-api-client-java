// Search remediation groups filtered by status and assignee returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.SecurityMonitoringApi;
import com.datadog.api.client.v2.api.SecurityMonitoringApi.SearchRemediationGroupsOptionalParameters;
import com.datadog.api.client.v2.model.RemediationGroupStatus;
import com.datadog.api.client.v2.model.SearchRemediationGroupsResponse;
import java.util.Arrays;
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
                  .filterStatus(
                      Arrays.asList(RemediationGroupStatus.TRIAGE, RemediationGroupStatus.OPEN))
                  .filterAssigneeId(Collections.singletonList("unassigned")));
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
