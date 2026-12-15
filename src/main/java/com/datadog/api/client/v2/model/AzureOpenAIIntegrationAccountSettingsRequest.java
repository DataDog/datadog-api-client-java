/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;

/** Settings for creating the Azure OpenAI integration account. */
@JsonPropertyOrder({
  AzureOpenAIIntegrationAccountSettingsRequest.JSON_PROPERTY_DEPLOYMENT_ID,
  AzureOpenAIIntegrationAccountSettingsRequest.JSON_PROPERTY_MODEL_VERSION,
  AzureOpenAIIntegrationAccountSettingsRequest.JSON_PROPERTY_RESOURCE_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class AzureOpenAIIntegrationAccountSettingsRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DEPLOYMENT_ID = "deployment_id";
  private String deploymentId;

  public static final String JSON_PROPERTY_MODEL_VERSION = "model_version";
  private String modelVersion;

  public static final String JSON_PROPERTY_RESOURCE_ID = "resource_id";
  private String resourceId;

  public AzureOpenAIIntegrationAccountSettingsRequest() {}

  @JsonCreator
  public AzureOpenAIIntegrationAccountSettingsRequest(
      @JsonProperty(required = true, value = JSON_PROPERTY_DEPLOYMENT_ID) String deploymentId,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODEL_VERSION) String modelVersion,
      @JsonProperty(required = true, value = JSON_PROPERTY_RESOURCE_ID) String resourceId) {
    this.deploymentId = deploymentId;
    this.modelVersion = modelVersion;
    this.resourceId = resourceId;
  }

  public AzureOpenAIIntegrationAccountSettingsRequest deploymentId(String deploymentId) {
    this.deploymentId = deploymentId;
    return this;
  }

  /**
   * Name of the Azure OpenAI model deployment that Datadog calls for evaluations, as set when you
   * deployed the model. The deployed model must support structured output.
   *
   * @return deploymentId
   */
  @JsonProperty(JSON_PROPERTY_DEPLOYMENT_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDeploymentId() {
    return deploymentId;
  }

  public void setDeploymentId(String deploymentId) {
    this.deploymentId = deploymentId;
  }

  public AzureOpenAIIntegrationAccountSettingsRequest modelVersion(String modelVersion) {
    this.modelVersion = modelVersion;
    return this;
  }

  /**
   * Azure OpenAI API version to use, as in the <code>api-version</code> query parameter of the
   * deployment's Target URI. LLM Observability evaluations require structured output, which Azure
   * OpenAI supports from API version <code>2024-08-01-preview</code>.
   *
   * @return modelVersion
   */
  @JsonProperty(JSON_PROPERTY_MODEL_VERSION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getModelVersion() {
    return modelVersion;
  }

  public void setModelVersion(String modelVersion) {
    this.modelVersion = modelVersion;
  }

  public AzureOpenAIIntegrationAccountSettingsRequest resourceId(String resourceId) {
    this.resourceId = resourceId;
    return this;
  }

  /**
   * Name of the Azure OpenAI resource, as in <code>https://&lt;resource-name&gt;.openai.azure.com
   * </code>. Only letters, digits, and hyphens are allowed. Any other value is rejected with a
   * <code>422</code> response.
   *
   * @return resourceId
   */
  @JsonProperty(JSON_PROPERTY_RESOURCE_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getResourceId() {
    return resourceId;
  }

  public void setResourceId(String resourceId) {
    this.resourceId = resourceId;
  }

  /** Return true if this AzureOpenAIIntegrationAccountSettingsRequest object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AzureOpenAIIntegrationAccountSettingsRequest azureOpenAiIntegrationAccountSettingsRequest =
        (AzureOpenAIIntegrationAccountSettingsRequest) o;
    return Objects.equals(
            this.deploymentId, azureOpenAiIntegrationAccountSettingsRequest.deploymentId)
        && Objects.equals(
            this.modelVersion, azureOpenAiIntegrationAccountSettingsRequest.modelVersion)
        && Objects.equals(this.resourceId, azureOpenAiIntegrationAccountSettingsRequest.resourceId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(deploymentId, modelVersion, resourceId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AzureOpenAIIntegrationAccountSettingsRequest {\n");
    sb.append("    deploymentId: ").append(toIndentedString(deploymentId)).append("\n");
    sb.append("    modelVersion: ").append(toIndentedString(modelVersion)).append("\n");
    sb.append("    resourceId: ").append(toIndentedString(resourceId)).append("\n");
    sb.append('}');
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}
