// Create a skill returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentSkillCreateAttributes;
import com.datadog.api.client.v2.model.SecurityAgentSkillCreateData;
import com.datadog.api.client.v2.model.SecurityAgentSkillCreateRequest;
import com.datadog.api.client.v2.model.SecurityAgentSkillResponse;
import com.datadog.api.client.v2.model.SecurityAgentSkillStatus;
import com.datadog.api.client.v2.model.SecurityAgentSkillType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createSecurityAgentSkill", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    SecurityAgentSkillCreateRequest body =
        new SecurityAgentSkillCreateRequest()
            .data(
                new SecurityAgentSkillCreateData()
                    .type(SecurityAgentSkillType.SKILLS)
                    .attributes(
                        new SecurityAgentSkillCreateAttributes()
                            .name("Example-Bits-Security-Analyst")
                            .content(
                                """
1. Check the user's recent VPN logins.
2. Ask the user to confirm the login. Example-Bits-Security-Analyst
""")
                            .tags(Collections.singletonList("source:okta"))
                            .status(SecurityAgentSkillStatus.DISABLED)));

    try {
      SecurityAgentSkillResponse result = apiInstance.createSecurityAgentSkill(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling BitsSecurityAnalystApi#createSecurityAgentSkill");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
