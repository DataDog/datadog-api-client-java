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
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Read-only. Where an entry Bits Security Analyst learned came from. <code>null</code> for entries
 * saved by users and when the source cannot be resolved.
 */
@JsonPropertyOrder({
  SecurityAgentSituationalKnowledgeSource.JSON_PROPERTY_LABEL,
  SecurityAgentSituationalKnowledgeSource.JSON_PROPERTY_OBSERVED_AT,
  SecurityAgentSituationalKnowledgeSource.JSON_PROPERTY_PLATFORM_TYPE,
  SecurityAgentSituationalKnowledgeSource.JSON_PROPERTY_URL
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentSituationalKnowledgeSource {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_LABEL = "label";
  private String label;

  public static final String JSON_PROPERTY_OBSERVED_AT = "observed_at";
  private OffsetDateTime observedAt;

  public static final String JSON_PROPERTY_PLATFORM_TYPE = "platform_type";
  private String platformType;

  public static final String JSON_PROPERTY_URL = "url";
  private String url;

  public SecurityAgentSituationalKnowledgeSource() {}

  @JsonCreator
  public SecurityAgentSituationalKnowledgeSource(
      @JsonProperty(required = true, value = JSON_PROPERTY_LABEL) String label,
      @JsonProperty(required = true, value = JSON_PROPERTY_OBSERVED_AT) OffsetDateTime observedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_PLATFORM_TYPE) String platformType,
      @JsonProperty(required = true, value = JSON_PROPERTY_URL) String url) {
    this.label = label;
    if (label != null) {}
    this.observedAt = observedAt;
    if (observedAt != null) {}
    this.platformType = platformType;
    this.url = url;
    if (url != null) {}
  }

  public SecurityAgentSituationalKnowledgeSource label(String label) {
    this.label = label;
    if (label != null) {}
    return this;
  }

  /**
   * The name of the source item.
   *
   * @return label
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LABEL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getLabel() {
    return label;
  }

  public void setLabel(String label) {
    this.label = label;
  }

  public SecurityAgentSituationalKnowledgeSource observedAt(OffsetDateTime observedAt) {
    this.observedAt = observedAt;
    if (observedAt != null) {}
    return this;
  }

  /**
   * When the source item was closed.
   *
   * @return observedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OBSERVED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getObservedAt() {
    return observedAt;
  }

  public void setObservedAt(OffsetDateTime observedAt) {
    this.observedAt = observedAt;
  }

  public SecurityAgentSituationalKnowledgeSource platformType(String platformType) {
    this.platformType = platformType;
    return this;
  }

  /**
   * The platform the entry was learned from. New values can appear without notice.
   *
   * @return platformType
   */
  @JsonProperty(JSON_PROPERTY_PLATFORM_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getPlatformType() {
    return platformType;
  }

  public void setPlatformType(String platformType) {
    this.platformType = platformType;
  }

  public SecurityAgentSituationalKnowledgeSource url(String url) {
    this.url = url;
    if (url != null) {}
    return this;
  }

  /**
   * A relative link to the source item in Datadog.
   *
   * @return url
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_URL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getUrl() {
    return url;
  }

  public void setUrl(String url) {
    this.url = url;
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
   * @return SecurityAgentSituationalKnowledgeSource
   */
  @JsonAnySetter
  public SecurityAgentSituationalKnowledgeSource putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityAgentSituationalKnowledgeSource object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentSituationalKnowledgeSource securityAgentSituationalKnowledgeSource =
        (SecurityAgentSituationalKnowledgeSource) o;
    return Objects.equals(this.label, securityAgentSituationalKnowledgeSource.label)
        && Objects.equals(this.observedAt, securityAgentSituationalKnowledgeSource.observedAt)
        && Objects.equals(this.platformType, securityAgentSituationalKnowledgeSource.platformType)
        && Objects.equals(this.url, securityAgentSituationalKnowledgeSource.url)
        && Objects.equals(
            this.additionalProperties,
            securityAgentSituationalKnowledgeSource.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(label, observedAt, platformType, url, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentSituationalKnowledgeSource {\n");
    sb.append("    label: ").append(toIndentedString(label)).append("\n");
    sb.append("    observedAt: ").append(toIndentedString(observedAt)).append("\n");
    sb.append("    platformType: ").append(toIndentedString(platformType)).append("\n");
    sb.append("    url: ").append(toIndentedString(url)).append("\n");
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
