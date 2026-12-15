/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.aiobservability.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Attributes for creating an Agent Observability prompt and its first version. <code>prompt_id
 * </code> and <code>template</code> are required; all other attributes are optional. If <code>
 * config</code> is omitted, the first version stores an empty object. Configuration authoring must
 * be enabled for your organization to supply <code>config</code>. Otherwise, supplying it,
 * including an empty object, returns HTTP 403.
 */
@JsonPropertyOrder({
  LLMObsCreatePromptDataAttributes.JSON_PROPERTY_CONFIG,
  LLMObsCreatePromptDataAttributes.JSON_PROPERTY_DESCRIPTION,
  LLMObsCreatePromptDataAttributes.JSON_PROPERTY_ENV_IDS,
  LLMObsCreatePromptDataAttributes.JSON_PROPERTY_LABELS,
  LLMObsCreatePromptDataAttributes.JSON_PROPERTY_PROMPT_ID,
  LLMObsCreatePromptDataAttributes.JSON_PROPERTY_TEMPLATE,
  LLMObsCreatePromptDataAttributes.JSON_PROPERTY_TITLE,
  LLMObsCreatePromptDataAttributes.JSON_PROPERTY_USER_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class LLMObsCreatePromptDataAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONFIG = "config";
  private Map<String, Object> config = null;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_ENV_IDS = "env_ids";
  private List<String> envIds = null;

  public static final String JSON_PROPERTY_LABELS = "labels";
  private List<LLMObsPromptVersionLabel> labels = null;

  public static final String JSON_PROPERTY_PROMPT_ID = "prompt_id";
  private String promptId;

  public static final String JSON_PROPERTY_TEMPLATE = "template";
  private LLMObsPromptTemplate template;

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public static final String JSON_PROPERTY_USER_VERSION = "user_version";
  private String userVersion;

  public LLMObsCreatePromptDataAttributes() {}

  @JsonCreator
  public LLMObsCreatePromptDataAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_PROMPT_ID) String promptId,
      @JsonProperty(required = true, value = JSON_PROPERTY_TEMPLATE)
          LLMObsPromptTemplate template) {
    this.promptId = promptId;
    this.template = template;
    this.unparsed |= template.unparsed;
  }

  public LLMObsCreatePromptDataAttributes config(Map<String, Object> config) {
    this.config = config;
    return this;
  }

  public LLMObsCreatePromptDataAttributes putConfigItem(String key, Object configItem) {
    if (this.config == null) {
      this.config = new HashMap<>();
    }
    this.config.put(key, configItem);
    return this;
  }

  /**
   * Versioned prompt configuration is in Preview. To request access, contact <a
   * href="https://www.datadoghq.com/support/">Datadog Support</a> or your Customer Success Manager.
   * Customer-owned configuration delivered with a prompt version. Datadog stores and returns the
   * object without interpolating it, validating provider-specific keys, or applying it to model
   * calls. Do not include secrets.
   *
   * @return config
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONFIG)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, Object> getConfig() {
    return config;
  }

  public void setConfig(Map<String, Object> config) {
    this.config = config;
  }

  public LLMObsCreatePromptDataAttributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * Optional description of the prompt.
   *
   * @return description
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public LLMObsCreatePromptDataAttributes envIds(List<String> envIds) {
    this.envIds = envIds;
    return this;
  }

  public LLMObsCreatePromptDataAttributes addEnvIdsItem(String envIdsItem) {
    if (this.envIds == null) {
      this.envIds = new ArrayList<>();
    }
    this.envIds.add(envIdsItem);
    return this;
  }

  /**
   * Optional feature-flag environment UUIDs the service attempts to enable and configure to use the
   * first version as their default after creation.
   *
   * @return envIds
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENV_IDS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getEnvIds() {
    return envIds;
  }

  public void setEnvIds(List<String> envIds) {
    this.envIds = envIds;
  }

  public LLMObsCreatePromptDataAttributes labels(List<LLMObsPromptVersionLabel> labels) {
    this.labels = labels;
    return this;
  }

  public LLMObsCreatePromptDataAttributes addLabelsItem(LLMObsPromptVersionLabel labelsItem) {
    if (this.labels == null) {
      this.labels = new ArrayList<>();
    }
    this.labels.add(labelsItem);
    this.unparsed |= !labelsItem.isValid();
    return this;
  }

  /**
   * Optional labels to attach to the first version. Do not use this attribute for new integrations.
   *
   * @return labels
   * @deprecated
   */
  @Deprecated
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LABELS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<LLMObsPromptVersionLabel> getLabels() {
    return labels;
  }

  @Deprecated
  public void setLabels(List<LLMObsPromptVersionLabel> labels) {
    this.labels = labels;
  }

  public LLMObsCreatePromptDataAttributes promptId(String promptId) {
    this.promptId = promptId;
    return this;
  }

  /**
   * Customer-provided identifier for the new prompt.
   *
   * @return promptId
   */
  @JsonProperty(JSON_PROPERTY_PROMPT_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getPromptId() {
    return promptId;
  }

  public void setPromptId(String promptId) {
    this.promptId = promptId;
  }

  public LLMObsCreatePromptDataAttributes template(LLMObsPromptTemplate template) {
    this.template = template;
    this.unparsed |= template.unparsed;
    return this;
  }

  /**
   * A text template, a list of chat messages and named message placeholders, or an authored chat
   * object. Text can include an exact prompt version with <code>{{&gt;prompt-id version=N}}</code>;
   * other text, including <code>{{&gt;...}}</code> sequences without a version, remains literal.
   * Use an authored chat object when including prompts as chat messages. <strong>Preview</strong>:
   * Prompt composition is available in Preview. To request access, contact <a
   * href="https://docs.datadoghq.com/help/">Datadog Support</a> or your Customer Success Manager.
   * Without access, inline references remain literal text and structured includes are unsupported.
   * Previously compiled prompt versions remain available for execution. <strong>Preview:</strong>
   * Message placeholders are available in Preview. To request access, contact <a
   * href="https://www.datadoghq.com/support/">Datadog Support</a> or your Customer Success Manager.
   *
   * @return template
   */
  @JsonProperty(JSON_PROPERTY_TEMPLATE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public LLMObsPromptTemplate getTemplate() {
    return template;
  }

  public void setTemplate(LLMObsPromptTemplate template) {
    this.template = template;
    if (template != null) {
      this.unparsed |= template.unparsed;
    }
  }

  public LLMObsCreatePromptDataAttributes title(String title) {
    this.title = title;
    return this;
  }

  /**
   * Optional title of the prompt.
   *
   * @return title
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TITLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public LLMObsCreatePromptDataAttributes userVersion(String userVersion) {
    this.userVersion = userVersion;
    return this;
  }

  /**
   * Optional user-supplied version identifier for the first version.
   *
   * @return userVersion
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_USER_VERSION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getUserVersion() {
    return userVersion;
  }

  public void setUserVersion(String userVersion) {
    this.userVersion = userVersion;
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
   * @return LLMObsCreatePromptDataAttributes
   */
  @JsonAnySetter
  public LLMObsCreatePromptDataAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this LLMObsCreatePromptDataAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LLMObsCreatePromptDataAttributes llmObsCreatePromptDataAttributes =
        (LLMObsCreatePromptDataAttributes) o;
    return Objects.equals(this.config, llmObsCreatePromptDataAttributes.config)
        && Objects.equals(this.description, llmObsCreatePromptDataAttributes.description)
        && Objects.equals(this.envIds, llmObsCreatePromptDataAttributes.envIds)
        && Objects.equals(this.labels, llmObsCreatePromptDataAttributes.labels)
        && Objects.equals(this.promptId, llmObsCreatePromptDataAttributes.promptId)
        && Objects.equals(this.template, llmObsCreatePromptDataAttributes.template)
        && Objects.equals(this.title, llmObsCreatePromptDataAttributes.title)
        && Objects.equals(this.userVersion, llmObsCreatePromptDataAttributes.userVersion)
        && Objects.equals(
            this.additionalProperties, llmObsCreatePromptDataAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        config,
        description,
        envIds,
        labels,
        promptId,
        template,
        title,
        userVersion,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LLMObsCreatePromptDataAttributes {\n");
    sb.append("    config: ").append(toIndentedString(config)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    envIds: ").append(toIndentedString(envIds)).append("\n");
    sb.append("    labels: ").append(toIndentedString(labels)).append("\n");
    sb.append("    promptId: ").append(toIndentedString(promptId)).append("\n");
    sb.append("    template: ").append(toIndentedString(template)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    userVersion: ").append(toIndentedString(userVersion)).append("\n");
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
