/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;

/**
 * Settings for updating the Azure OpenAI integration account. Only the provided fields are changed.
 */
@JsonPropertyOrder({
  AzureOpenAIIntegrationAccountSettingsUpdate.JSON_PROPERTY_DEPLOYMENT_ID,
  AzureOpenAIIntegrationAccountSettingsUpdate.JSON_PROPERTY_MODEL_VERSION,
  AzureOpenAIIntegrationAccountSettingsUpdate.JSON_PROPERTY_RESOURCE_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class AzureOpenAIIntegrationAccountSettingsUpdate {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DEPLOYMENT_ID = "deployment_id";
  private String deploymentId;

  public static final String JSON_PROPERTY_MODEL_VERSION = "model_version";
  private String modelVersion;

  public static final String JSON_PROPERTY_RESOURCE_ID = "resource_id";
  private String resourceId;

  public AzureOpenAIIntegrationAccountSettingsUpdate deploymentId(String deploymentId) {
    this.deploymentId = deploymentId;
    return this;
  }

  /**
   * Name of the Azure OpenAI model deployment that Datadog calls for evaluations, as set when you
   * deployed the model. The deployed model must support structured output.
   *
   * @return deploymentId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DEPLOYMENT_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDeploymentId() {
    return deploymentId;
  }

  public void setDeploymentId(String deploymentId) {
    this.deploymentId = deploymentId;
  }

  public AzureOpenAIIntegrationAccountSettingsUpdate modelVersion(String modelVersion) {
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
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MODEL_VERSION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getModelVersion() {
    return modelVersion;
  }

  public void setModelVersion(String modelVersion) {
    this.modelVersion = modelVersion;
  }

  public AzureOpenAIIntegrationAccountSettingsUpdate resourceId(String resourceId) {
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
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RESOURCE_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getResourceId() {
    return resourceId;
  }

  public void setResourceId(String resourceId) {
    this.resourceId = resourceId;
  }

  /** Return true if this AzureOpenAIIntegrationAccountSettingsUpdate object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AzureOpenAIIntegrationAccountSettingsUpdate azureOpenAiIntegrationAccountSettingsUpdate =
        (AzureOpenAIIntegrationAccountSettingsUpdate) o;
    return Objects.equals(
            this.deploymentId, azureOpenAiIntegrationAccountSettingsUpdate.deploymentId)
        && Objects.equals(
            this.modelVersion, azureOpenAiIntegrationAccountSettingsUpdate.modelVersion)
        && Objects.equals(this.resourceId, azureOpenAiIntegrationAccountSettingsUpdate.resourceId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(deploymentId, modelVersion, resourceId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AzureOpenAIIntegrationAccountSettingsUpdate {\n");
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
