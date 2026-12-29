// Validate a notification rule change returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.OnCallApi;
import com.datadog.api.client.v2.model.ConfigurationPolicyPolicyType;
import com.datadog.api.client.v2.model.ConfigurationPolicyValidationChannelType;
import com.datadog.api.client.v2.model.ConfigurationPolicyValidationNotificationRule;
import com.datadog.api.client.v2.model.ConfigurationPolicyValidationRequest;
import com.datadog.api.client.v2.model.ConfigurationPolicyValidationRequestAttributes;
import com.datadog.api.client.v2.model.ConfigurationPolicyValidationRequestData;
import com.datadog.api.client.v2.model.ConfigurationPolicyValidationResponse;
import com.datadog.api.client.v2.model.ConfigurationPolicyValidationType;
import com.datadog.api.client.v2.model.OnCallNotificationRuleCategory;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.validateOnCallConfigurationPolicies", true);
    OnCallApi apiInstance = new OnCallApi(defaultClient);

    ConfigurationPolicyValidationRequest body =
        new ConfigurationPolicyValidationRequest()
            .data(
                new ConfigurationPolicyValidationRequestData()
                    .attributes(
                        new ConfigurationPolicyValidationRequestAttributes()
                            .notificationRule(
                                new ConfigurationPolicyValidationNotificationRule()
                                    .category(OnCallNotificationRuleCategory.HIGH_URGENCY)
                                    .channelType(ConfigurationPolicyValidationChannelType.EMAIL)
                                    .delayMinutes(15L))
                            .notificationRuleId("1562fab3-a8c2-49e2-8f3a-28dcda2405e2")
                            .policyType(ConfigurationPolicyPolicyType.NOTIFICATION_PROFILE))
                    .type(ConfigurationPolicyValidationType.CONFIGURATION_POLICY_VALIDATIONS));

    try {
      ConfigurationPolicyValidationResponse result =
          apiInstance.validateOnCallConfigurationPolicies(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling OnCallApi#validateOnCallConfigurationPolicies");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
