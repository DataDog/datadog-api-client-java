// Update the global knowledge returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.BitsSecurityAnalystApi;
import com.datadog.api.client.v2.model.SecurityAgentGlobalKnowledgeResponse;
import com.datadog.api.client.v2.model.SecurityAgentGlobalKnowledgeType;
import com.datadog.api.client.v2.model.SecurityAgentGlobalKnowledgeUpdateAttributes;
import com.datadog.api.client.v2.model.SecurityAgentGlobalKnowledgeUpdateData;
import com.datadog.api.client.v2.model.SecurityAgentGlobalKnowledgeUpdateRequest;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateSecurityAgentGlobalKnowledge", true);
    BitsSecurityAnalystApi apiInstance = new BitsSecurityAnalystApi(defaultClient);

    SecurityAgentGlobalKnowledgeUpdateRequest body =
        new SecurityAgentGlobalKnowledgeUpdateRequest()
            .data(
                new SecurityAgentGlobalKnowledgeUpdateData()
                    .attributes(
                        new SecurityAgentGlobalKnowledgeUpdateAttributes()
                            .content(
                                "Production runs in AWS us-east-1. The security team is on call in"
                                    + " the sec-oncall Slack channel."))
                    .type(SecurityAgentGlobalKnowledgeType.BITS_AI_ANALYST_GLOBAL_KNOWLEDGE));

    try {
      SecurityAgentGlobalKnowledgeResponse result =
          apiInstance.updateSecurityAgentGlobalKnowledge(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling BitsSecurityAnalystApi#updateSecurityAgentGlobalKnowledge");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
