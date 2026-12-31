// Update deployment gate evaluation feedback returns "OK" response

import com.datadog.api.client.ApiClient;
import com.datadog.api.client.ApiException;
import com.datadog.api.client.v2.api.DeploymentGatesApi;
import com.datadog.api.client.v2.model.DeploymentGateFeedbackDataType;
import com.datadog.api.client.v2.model.DeploymentGateFeedbackLegacyValue;
import com.datadog.api.client.v2.model.DeploymentGateFeedbackResponse;
import com.datadog.api.client.v2.model.DeploymentGateFeedbackVerdict;
import com.datadog.api.client.v2.model.UpdateDeploymentGateEvaluationFeedbackAttributes;
import com.datadog.api.client.v2.model.UpdateDeploymentGateEvaluationFeedbackData;
import com.datadog.api.client.v2.model.UpdateDeploymentGateEvaluationFeedbackRequest;
import java.util.UUID;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = ApiClient.getDefaultApiClient();
    defaultClient.setAccessToken(System.getenv("DD_BEARER_TOKEN"));
    defaultClient.setUnstableOperationEnabled("v2.updateDeploymentGateEvaluationFeedback", true);
    DeploymentGatesApi apiInstance = new DeploymentGatesApi(defaultClient);

    UpdateDeploymentGateEvaluationFeedbackRequest body =
        new UpdateDeploymentGateEvaluationFeedbackRequest()
            .data(
                new UpdateDeploymentGateEvaluationFeedbackData()
                    .id(UUID.fromString("4e1eac85-8c51-4e88-a05d-9fac2b1d4a04"))
                    .type(DeploymentGateFeedbackDataType.DEPLOYMENT_GATE_FEEDBACK)
                    .attributes(
                        new UpdateDeploymentGateEvaluationFeedbackAttributes()
                            .verdict(DeploymentGateFeedbackVerdict.INCORRECT)
                            .feedback(DeploymentGateFeedbackLegacyValue.FALSE_POSITIVE)
                            .comment("Confirmed as a real regression after checking error logs.")));

    try {
      DeploymentGateFeedbackResponse result =
          apiInstance.updateDeploymentGateEvaluationFeedback(
              UUID.fromString("7853af70-e6bf-49d8-a6cc-1b9b50ef0537"),
              UUID.fromString("4e1eac85-8c51-4e88-a05d-9fac2b1d4a04"),
              body);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println(
          "Exception when calling DeploymentGatesApi#updateDeploymentGateEvaluationFeedback");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
