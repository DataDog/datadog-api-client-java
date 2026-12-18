// Update an On-Call configuration policy returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.OnCallApi;
import com.datadog.api.client.v2.model.ConfigurationPolicyChannel;
import com.datadog.api.client.v2.model.ConfigurationPolicyPolicyType;
import com.datadog.api.client.v2.model.ConfigurationPolicyRequestAttributes;
import com.datadog.api.client.v2.model.ConfigurationPolicyRequestRelationships;
import com.datadog.api.client.v2.model.ConfigurationPolicyResponse;
import com.datadog.api.client.v2.model.ConfigurationPolicyScope;
import com.datadog.api.client.v2.model.ConfigurationPolicyType;
import com.datadog.api.client.v2.model.ConfigurationPolicyUpdateRequest;
import com.datadog.api.client.v2.model.ConfigurationPolicyUpdateRequestData;
import com.datadog.api.client.v2.model.ConfigurationPolicyUrgency;
import com.datadog.api.client.v2.model.DataRelationshipsTeams;
import com.datadog.api.client.v2.model.DataRelationshipsTeamsDataItems;
import com.datadog.api.client.v2.model.DataRelationshipsTeamsDataItemsType;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateOnCallConfigurationPolicy", true);
    OnCallApi apiInstance = new OnCallApi(defaultClient);

    ConfigurationPolicyUpdateRequest body =
        new ConfigurationPolicyUpdateRequest()
            .data(
                new ConfigurationPolicyUpdateRequestData()
                    .attributes(
                        new ConfigurationPolicyRequestAttributes()
                            .enabled(true)
                            .enforced(true)
                            .policyType(ConfigurationPolicyPolicyType.NOTIFICATION_PROFILE)
                            .scope(
                                new ConfigurationPolicyScope()
                                    .channel(ConfigurationPolicyChannel.PUSH)
                                    .maxDelayMinutes(5L)
                                    .urgency(ConfigurationPolicyUrgency.HIGH)))
                    .id("3f2c9c3e-5f5b-4c8f-9a5e-2f0e7b0d1a11")
                    .relationships(
                        new ConfigurationPolicyRequestRelationships()
                            .teams(
                                new DataRelationshipsTeams()
                                    .data(
                                        Collections.singletonList(
                                            new DataRelationshipsTeamsDataItems()
                                                .id("00000000-da3a-0000-0000-000000000000")
                                                .type(DataRelationshipsTeamsDataItemsType.TEAMS)))))
                    .type(ConfigurationPolicyType.CONFIGURATION_POLICIES));

    try {
      ConfigurationPolicyResponse result =
          apiInstance.updateOnCallConfigurationPolicy("3f2c9c3e-5f5b-4c8f-9a5e-2f0e7b0d1a11", body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling OnCallApi#updateOnCallConfigurationPolicy");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
