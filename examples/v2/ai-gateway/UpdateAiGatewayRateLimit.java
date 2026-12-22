// Update an AI Gateway rate limit returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.AiGatewayApi;
import com.datadog.api.client.v2.model.AiGatewayRateLimitMode;
import com.datadog.api.client.v2.model.AiGatewayRateLimitResponse;
import com.datadog.api.client.v2.model.AiGatewayRateLimitType;
import com.datadog.api.client.v2.model.AiGatewayRateLimitUpdateAttributes;
import com.datadog.api.client.v2.model.AiGatewayRateLimitUpdateData;
import com.datadog.api.client.v2.model.AiGatewayRateLimitUpdateRequest;
import com.datadog.api.client.v2.model.AiGatewayRateLimitWindowLimit;
import com.datadog.api.client.v2.model.AiGatewayRateLimitWindowLimitMetric;
import com.datadog.api.client.v2.model.AiGatewayRateLimitWindowLimitWindow;
import java.util.Arrays;
import java.util.Collections;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateAiGatewayRateLimit", true);
    AiGatewayApi apiInstance = new AiGatewayApi(defaultClient);

    AiGatewayRateLimitUpdateRequest body =
        new AiGatewayRateLimitUpdateRequest()
            .data(
                new AiGatewayRateLimitUpdateData()
                    .attributes(
                        new AiGatewayRateLimitUpdateAttributes()
                            .costMicrocentsPerMinute(null)
                            .inputTokensPerMinute(null)
                            .mode(AiGatewayRateLimitMode.ALERT)
                            .monitorTags(Arrays.asList("team:ml-platform", "env:prod"))
                            .outputTokensPerMinute(null)
                            .requestsPerMinute(null)
                            .tags(null)
                            .teamId(null)
                            .userId(null)
                            .windowLimits(
                                Collections.singletonList(
                                    new AiGatewayRateLimitWindowLimit()
                                        .amount(2000000000L)
                                        .metric(AiGatewayRateLimitWindowLimitMetric.COST)
                                        .window(
                                            AiGatewayRateLimitWindowLimitWindow
                                                .TWENTY_FOUR_HOURS))))
                    .id(UUID.fromString("11111111-1111-1111-1111-111111111111"))
                    .type(AiGatewayRateLimitType.RATE_LIMITS));

    try {
      AiGatewayRateLimitResponse result =
          apiInstance.updateAiGatewayRateLimit(
              UUID.fromString("33333333-3333-3333-3333-333333333333"), body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling AiGatewayApi#updateAiGatewayRateLimit");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
