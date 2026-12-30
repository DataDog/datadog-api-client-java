// Delete a rule returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.ScorecardsApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    ScorecardsApi apiInstance = new ScorecardsApi(defaultClient);

    // there is a valid "rule_in_new_scorecard" in the system
    String RULE_IN_NEW_SCORECARD_DATA_ID = System.getenv("RULE_IN_NEW_SCORECARD_DATA_ID");

    try {
      apiInstance.deleteScorecardRule(RULE_IN_NEW_SCORECARD_DATA_ID);
    } catch (ApiException e) {
      System.err.println("Exception when calling ScorecardsApi#deleteScorecardRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
