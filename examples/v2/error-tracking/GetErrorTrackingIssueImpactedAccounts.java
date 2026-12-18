// Get the accounts affected by an issue returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ErrorTrackingApi;
import com.datadog.api.client.v2.api.ErrorTrackingApi.GetErrorTrackingIssueImpactedAccountsOptionalParameters;
import com.datadog.api.client.v2.model.IssueImpactedAccountsResponse;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.getErrorTrackingIssueImpactedAccounts", true);
    ErrorTrackingApi apiInstance = new ErrorTrackingApi(defaultClient);

    // there is a valid "issue" in the system
    String ISSUE_ID = System.getenv("ISSUE_ID");

    try {
      IssueImpactedAccountsResponse result =
          apiInstance.getErrorTrackingIssueImpactedAccounts(
              ISSUE_ID,
              1635333071000L,
              1636629071000L,
              new GetErrorTrackingIssueImpactedAccountsOptionalParameters()
                  .filterSegmentNames(Collections.singletonList("VIP Customers")));
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling ErrorTrackingApi#getErrorTrackingIssueImpactedAccounts");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
