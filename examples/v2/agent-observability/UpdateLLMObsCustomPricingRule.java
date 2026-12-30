// Update a custom pricing rule returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.AgentObservabilityApi;
import com.datadog.api.client.v2.model.LLMObsCustomPricingRuleKind;
import com.datadog.api.client.v2.model.LLMObsCustomPricingRuleResponse;
import com.datadog.api.client.v2.model.LLMObsCustomPricingRuleType;
import com.datadog.api.client.v2.model.LLMObsCustomPricingRuleUpdateAttributes;
import com.datadog.api.client.v2.model.LLMObsCustomPricingRuleUpdateData;
import com.datadog.api.client.v2.model.LLMObsCustomPricingRuleUpdateRequest;
import com.datadog.api.client.v2.model.LLMObsCustomPricingServiceTier;
import com.datadog.api.client.v2.model.LLMObsCustomPricingTier;
import java.util.Collections;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateLLMObsCustomPricingRule", true);
    AgentObservabilityApi apiInstance = new AgentObservabilityApi(defaultClient);

    LLMObsCustomPricingRuleUpdateRequest body =
        new LLMObsCustomPricingRuleUpdateRequest()
            .data(
                new LLMObsCustomPricingRuleUpdateData()
                    .attributes(
                        new LLMObsCustomPricingRuleUpdateAttributes()
                            .appliesToTools(null)
                            .cacheAudioReadMtok(null)
                            .cacheImageReadMtok(null)
                            .cacheReadInputMtok(null)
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
                            .nonCachedInputMtok(null)
                            .outputAudioMtok(null)
                            .outputImageMtok(null)
                            .outputMtok(3.0)
                            .providerId("openai")
                            .ruleType(LLMObsCustomPricingRuleKind.CUSTOM_CATALOG_RATES)
                            .serviceTier(LLMObsCustomPricingServiceTier.STANDARD)
                            .storageSearchKcall(null)
                            .webSearchKcall(null))
                    .type(LLMObsCustomPricingRuleType.CUSTOM_PRICING_RULES));

    try {
      LLMObsCustomPricingRuleResponse result =
          apiInstance.updateLLMObsCustomPricingRule(
              UUID.fromString("3fd6b5e0-8910-4b1c-a7d0-5b84de329012"), body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling AgentObservabilityApi#updateLLMObsCustomPricingRule");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
