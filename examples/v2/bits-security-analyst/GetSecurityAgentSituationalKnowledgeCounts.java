// Count situational knowledge entries returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeCountsResponse;
import com.datadog.api.client.v2.model.SecurityAgentSituationalKnowledgeGroupBy;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled(
        "v2.getSecurityAgentSituationalKnowledgeCounts", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    try {
      SecurityAgentSituationalKnowledgeCountsResponse result =
          apiInstance.getSecurityAgentSituationalKnowledgeCounts(
              Collections.singletonList(SecurityAgentSituationalKnowledgeGroupBy.STATUS));
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling"
              + " BitsSecurityAnalystApi#getSecurityAgentSituationalKnowledgeCounts");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
