/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Settings configured on the Azure OpenAI integration account. */
@JsonPropertyOrder({
  AzureOpenAIIntegrationAccountSettingsResponse.JSON_PROPERTY_DEPLOYMENT_ID,
  AzureOpenAIIntegrationAccountSettingsResponse.JSON_PROPERTY_MODEL_VERSION,
  AzureOpenAIIntegrationAccountSettingsResponse.JSON_PROPERTY_RESOURCE_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class AzureOpenAIIntegrationAccountSettingsResponse {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DEPLOYMENT_ID = "deployment_id";
  private String deploymentId;

  public static final String JSON_PROPERTY_MODEL_VERSION = "model_version";
  private String modelVersion;

  public static final String JSON_PROPERTY_RESOURCE_ID = "resource_id";
  private String resourceId;

  public AzureOpenAIIntegrationAccountSettingsResponse() {}

  @JsonCreator
  public AzureOpenAIIntegrationAccountSettingsResponse(
      @JsonProperty(required = true, value = JSON_PROPERTY_DEPLOYMENT_ID) String deploymentId,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODEL_VERSION) String modelVersion,
      @JsonProperty(required = true, value = JSON_PROPERTY_RESOURCE_ID) String resourceId) {
    this.deploymentId = deploymentId;
    this.modelVersion = modelVersion;
    this.resourceId = resourceId;
  }

  public AzureOpenAIIntegrationAccountSettingsResponse deploymentId(String deploymentId) {
    this.deploymentId = deploymentId;
    return this;
  }

  /**
   * Name of the Azure OpenAI model deployment that Datadog calls for evaluations. The deployed
   * model must support structured output.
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

  public AzureOpenAIIntegrationAccountSettingsResponse modelVersion(String modelVersion) {
    this.modelVersion = modelVersion;
    return this;
  }

  /**
   * Azure OpenAI API version used, as in the <code>api-version</code> query parameter of the
   * deployment's Target URI.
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

  public AzureOpenAIIntegrationAccountSettingsResponse resourceId(String resourceId) {
    this.resourceId = resourceId;
    return this;
  }

  /**
   * Name of the Azure OpenAI resource, as in <code>https://&lt;resource-name&gt;.openai.azure.com
   * </code>.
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

  /**
   * A container for additional, undeclared properties. This is a holder for any undeclared
   * properties as specified with the 'additionalProperties' keyword in the OAS document.
   */
  private Map<String, Object> additionalProperties;

  /**
   * Set the additional (undeclared) property with the specified name and value. If the property
   * does not already exist, create it otherwise replace it.
   *
   * @param key The arbitrary key to set
   * @param value The associated value
   * @return AzureOpenAIIntegrationAccountSettingsResponse
   */
  @JsonAnySetter
  public AzureOpenAIIntegrationAccountSettingsResponse putAdditionalProperty(
      String key, Object value) {
    if (this.additionalProperties == null) {
      this.additionalProperties = new HashMap<String, Object>();
    }
    this.additionalProperties.put(key, value);
    return this;
  }

  /**
   * Return the additional (undeclared) property.
   *
   * @return The additional properties
   */
  @JsonAnyGetter
  public Map<String, Object> getAdditionalProperties() {
    return additionalProperties;
  }

  /**
   * Return the additional (undeclared) property with the specified name.
   *
   * @param key The arbitrary key to get
   * @return The specific additional property for the given key
   */
  public Object getAdditionalProperty(String key) {
    if (this.additionalProperties == null) {
      return null;
    }
    return this.additionalProperties.get(key);
  }

  /** Return true if this AzureOpenAIIntegrationAccountSettingsResponse object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AzureOpenAIIntegrationAccountSettingsResponse azureOpenAiIntegrationAccountSettingsResponse =
        (AzureOpenAIIntegrationAccountSettingsResponse) o;
    return Objects.equals(
            this.deploymentId, azureOpenAiIntegrationAccountSettingsResponse.deploymentId)
        && Objects.equals(
            this.modelVersion, azureOpenAiIntegrationAccountSettingsResponse.modelVersion)
        && Objects.equals(this.resourceId, azureOpenAiIntegrationAccountSettingsResponse.resourceId)
        && Objects.equals(
            this.additionalProperties,
            azureOpenAiIntegrationAccountSettingsResponse.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(deploymentId, modelVersion, resourceId, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AzureOpenAIIntegrationAccountSettingsResponse {\n");
    sb.append("    deploymentId: ").append(toIndentedString(deploymentId)).append("\n");
    sb.append("    modelVersion: ").append(toIndentedString(modelVersion)).append("\n");
    sb.append("    resourceId: ").append(toIndentedString(resourceId)).append("\n");
    sb.append("    additionalProperties: ")
        .append(toIndentedString(additionalProperties))
        .append("\n");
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
