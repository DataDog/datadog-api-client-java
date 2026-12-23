// Create deployment gate evaluation feedback returns "Created" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.DeploymentGatesApi;
import com.datadog.api.client.v2.model.CreateDeploymentGateEvaluationFeedbackAttributes;
import com.datadog.api.client.v2.model.CreateDeploymentGateEvaluationFeedbackData;
import com.datadog.api.client.v2.model.CreateDeploymentGateEvaluationFeedbackRequest;
import com.datadog.api.client.v2.model.CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes;
import com.datadog.api.client.v2.model.DeploymentGateEvaluationFeedbackRequestDataType;
import com.datadog.api.client.v2.model.DeploymentGateFeedbackNotificationKind;
import com.datadog.api.client.v2.model.DeploymentGateFeedbackResponse;
import com.datadog.api.client.v2.model.DeploymentGateFeedbackVerdict;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.createDeploymentGateEvaluationFeedback", true);
    DeploymentGatesApi apiInstance = new DeploymentGatesApi(defaultClient);

    CreateDeploymentGateEvaluationFeedbackRequest body =
        new CreateDeploymentGateEvaluationFeedbackRequest()
            .data(
                new CreateDeploymentGateEvaluationFeedbackData()
                    .id("9f3c7e12-4a8b-4d6e-91c2-3b5a7d9e0f12")
                    .type(DeploymentGateEvaluationFeedbackRequestDataType.GATE_EVALUATION_FEEDBACK)
                    .attributes(
                        new CreateDeploymentGateEvaluationFeedbackAttributes(
                            new CreateDeploymentGateEvaluationFeedbackWithVerdictAttributes()
                                .verdict(DeploymentGateFeedbackVerdict.INCORRECT)
                                .ruleEvaluationId(
                                    UUID.fromString("2c9c8b63-6a3f-4c66-8e3b-7d8a0f9b2e02"))
                                .comment(
                                    "Monitor fired due to a planned load test rather than a"
                                        + " deployment regression.")
                                .notificationKind(
                                    DeploymentGateFeedbackNotificationKind.BLOCKING))));

    try {
      DeploymentGateFeedbackResponse result =
          apiInstance.createDeploymentGateEvaluationFeedback(
              UUID.fromString("7853af70-e6bf-49d8-a6cc-1b9b50ef0537"), body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling DeploymentGatesApi#createDeploymentGateEvaluationFeedback");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
