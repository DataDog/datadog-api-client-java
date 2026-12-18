// Create a custom pricing rule returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.AgentObservabilityApi;
import com.datadog.api.client.v2.model.LLMObsCustomPricingRuleCreateAttributes;
import com.datadog.api.client.v2.model.LLMObsCustomPricingRuleCreateData;
import com.datadog.api.client.v2.model.LLMObsCustomPricingRuleCreateRequest;
import com.datadog.api.client.v2.model.LLMObsCustomPricingRuleKind;
import com.datadog.api.client.v2.model.LLMObsCustomPricingRuleResponse;
import com.datadog.api.client.v2.model.LLMObsCustomPricingRuleType;
import com.datadog.api.client.v2.model.LLMObsCustomPricingServiceTier;
import com.datadog.api.client.v2.model.LLMObsCustomPricingTier;
import java.util.Collections;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createLLMObsCustomPricingRule", true);
    AgentObservabilityApi apiInstance = new AgentObservabilityApi(defaultClient);

    LLMObsCustomPricingRuleCreateRequest body =
        new LLMObsCustomPricingRuleCreateRequest()
            .data(
                new LLMObsCustomPricingRuleCreateData()
                    .attributes(
                        new LLMObsCustomPricingRuleCreateAttributes()
                            .appliesToTools(false)
                            .cacheAudioReadMtok(null)
                            .cacheImageReadMtok(null)
                            .cacheReadInputMtok(0.25)
                            .cacheWriteMtok(null)
                            .extraTiers(
                                Collections.singletonList(
                                    new LLMObsCustomPricingTier()
                                        .cacheAudioReadMtok(0.5)
                                        .cacheImageReadMtok(0.5)
                                        .cacheReadInputMtok(0.5)
                                        .cacheWriteMtok(3.75)
                                        .inputAudioMtok(40.0)
                                        .inputImageMtok(5.0)
                                        .minInputTokens(200000L)
                                        .nonCachedInputMtok(5.0)
                                        .outputAudioMtok(80.0)
                                        .outputImageMtok(40.0)
                                        .outputMtok(22.5)
                                        .storageSearchKcall(2.5)
                                        .webSearchKcall(10.0)))
                            .inputAudioMtok(null)
                            .inputImageMtok(null)
                            .modelId("gpt-4o")
                            .modelMatch(null)
                            .multiplier(null)
                            .nonCachedInputMtok(2.0)
                            .outputAudioMtok(null)
                            .outputImageMtok(null)
                            .outputMtok(8.0)
                            .providerId("openai")
                            .ruleType(LLMObsCustomPricingRuleKind.CUSTOM_CATALOG_RATES)
                            .serviceTier(LLMObsCustomPricingServiceTier.STANDARD)
                            .storageSearchKcall(null)
                            .webSearchKcall(null))
                    .type(LLMObsCustomPricingRuleType.CUSTOM_PRICING_RULES));

    try {
      LLMObsCustomPricingRuleResponse result = apiInstance.createLLMObsCustomPricingRule(body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling AgentObservabilityApi#createLLMObsCustomPricingRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
