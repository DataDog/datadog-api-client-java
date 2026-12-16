// Update a skill returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentSkillResponse;
import com.datadog.api.client.v2.model.SecurityAgentSkillStatus;
import com.datadog.api.client.v2.model.SecurityAgentSkillType;
import com.datadog.api.client.v2.model.SecurityAgentSkillUpdateAttributes;
import com.datadog.api.client.v2.model.SecurityAgentSkillUpdateData;
import com.datadog.api.client.v2.model.SecurityAgentSkillUpdateRequest;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createSecurityAgentSkill", true);
    defaultClient.setUnstableOperationEnabled("v2.updateSecurityAgentSkill", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    // there is a valid "skill" in the system
    String SKILL_DATA_ATTRIBUTES_NAME = System.getenv("SKILL_DATA_ATTRIBUTES_NAME");
    String SKILL_DATA_ID = System.getenv("SKILL_DATA_ID");

    SecurityAgentSkillUpdateRequest body =
        new SecurityAgentSkillUpdateRequest()
            .data(
                new SecurityAgentSkillUpdateData()
                    .id(SKILL_DATA_ID)
                    .type(SecurityAgentSkillType.SKILLS)
                    .attributes(
                        new SecurityAgentSkillUpdateAttributes()
                            .name(SKILL_DATA_ATTRIBUTES_NAME)
                            .content(
                                """
1. Check the user's recent VPN logins.
2. Check the device posture.
3. Ask the user to confirm the login. Example-Bits-Security-Analyst
""")
                            .tags(Collections.singletonList("source:okta"))
                            .status(SecurityAgentSkillStatus.DISABLED)));

    try {
      SecurityAgentSkillResponse result = apiInstance.updateSecurityAgentSkill(SKILL_DATA_ID, body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling BitsSecurityAnalystApi#updateSecurityAgentSkill");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
