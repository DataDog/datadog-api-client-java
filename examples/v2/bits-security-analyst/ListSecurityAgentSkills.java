// List skills returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi.ListSecurityAgentSkillsOptionalParameters;
import com.datadog.api.client.v2.model.SecurityAgentSkillListResponse;
import com.datadog.api.client.v2.model.SecurityAgentSkillStatus;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createSecurityAgentSkill", true);
    defaultClient.setUnstableOperationEnabled("v2.listSecurityAgentSkills", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    try {
      SecurityAgentSkillListResponse result =
          apiInstance.listSecurityAgentSkills(
              new ListSecurityAgentSkillsOptionalParameters()
                  .filterStatus(SecurityAgentSkillStatus.DISABLED)
                  .pageSize(50L));
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling BitsSecurityAnalystApi#listSecurityAgentSkills");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
