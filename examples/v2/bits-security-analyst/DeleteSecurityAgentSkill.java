// Delete a skill returns "No Content" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createSecurityAgentSkill", true);
    defaultClient.setUnstableOperationEnabled("v2.deleteSecurityAgentSkill", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    // there is a valid "skill" in the system
    String SKILL_DATA_ID = System.getenv("SKILL_DATA_ID");

    try {
      apiInstance.deleteSecurityAgentSkill(SKILL_DATA_ID);
    } catch (ApiException e) {
      System.err.println("Exception when calling BitsSecurityAnalystApi#deleteSecurityAgentSkill");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
