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
import org.openapitools.jackson.nullable.JsonNullable;

/**
 * Read-only provenance information for a learned situational knowledge entry, or <code>null</code>
 * for manually authored entries.
 */
@JsonPropertyOrder({
  SecurityAgentKnowledgeProvenance.JSON_PROPERTY_CASE_KEY,
  SecurityAgentKnowledgeProvenance.JSON_PROPERTY_CASE_PATH,
  SecurityAgentKnowledgeProvenance.JSON_PROPERTY_SOURCE_ID,
  SecurityAgentKnowledgeProvenance.JSON_PROPERTY_SOURCE_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentKnowledgeProvenance {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CASE_KEY = "case_key";
  private JsonNullable<String> caseKey = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_CASE_PATH = "case_path";
  private JsonNullable<String> casePath = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_SOURCE_ID = "source_id";
  private JsonNullable<String> sourceId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_SOURCE_TYPE = "source_type";
  private String sourceType;

  public SecurityAgentKnowledgeProvenance() {}

  @JsonCreator
  public SecurityAgentKnowledgeProvenance(
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE_TYPE) String sourceType) {
    this.sourceType = sourceType;
  }

  public SecurityAgentKnowledgeProvenance caseKey(String caseKey) {
    this.caseKey = JsonNullable.<String>of(caseKey);
    return this;
  }

  /**
   * Human-readable key or label of the originating case, if applicable.
   *
   * @return caseKey
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getCaseKey() {
    return caseKey.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CASE_KEY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getCaseKey_JsonNullable() {
    return caseKey;
  }

  @JsonProperty(JSON_PROPERTY_CASE_KEY)
  public void setCaseKey_JsonNullable(JsonNullable<String> caseKey) {
    this.caseKey = caseKey;
  }

  public void setCaseKey(String caseKey) {
    this.caseKey = JsonNullable.<String>of(caseKey);
  }

  public SecurityAgentKnowledgeProvenance casePath(String casePath) {
    this.casePath = JsonNullable.<String>of(casePath);
    return this;
  }

  /**
   * Relative Datadog URL path to the originating case, if applicable.
   *
   * @return casePath
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getCasePath() {
    return casePath.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_CASE_PATH)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getCasePath_JsonNullable() {
    return casePath;
  }

  @JsonProperty(JSON_PROPERTY_CASE_PATH)
  public void setCasePath_JsonNullable(JsonNullable<String> casePath) {
    this.casePath = casePath;
  }

  public void setCasePath(String casePath) {
    this.casePath = JsonNullable.<String>of(casePath);
  }

  public SecurityAgentKnowledgeProvenance sourceId(String sourceId) {
    this.sourceId = JsonNullable.<String>of(sourceId);
    return this;
  }

  /**
   * Identifier of the learning run or source item, if available.
   *
   * @return sourceId
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getSourceId() {
    return sourceId.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_SOURCE_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getSourceId_JsonNullable() {
    return sourceId;
  }

  @JsonProperty(JSON_PROPERTY_SOURCE_ID)
  public void setSourceId_JsonNullable(JsonNullable<String> sourceId) {
    this.sourceId = sourceId;
  }

  public void setSourceId(String sourceId) {
    this.sourceId = JsonNullable.<String>of(sourceId);
  }

  public SecurityAgentKnowledgeProvenance sourceType(String sourceType) {
    this.sourceType = sourceType;
    return this;
  }

  /**
   * Origin of the learned entry. Always <code>analyst_learning</code>.
   *
   * @return sourceType
   */
  @JsonProperty(JSON_PROPERTY_SOURCE_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getSourceType() {
    return sourceType;
  }

  public void setSourceType(String sourceType) {
    this.sourceType = sourceType;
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
   * @return SecurityAgentKnowledgeProvenance
   */
  @JsonAnySetter
  public SecurityAgentKnowledgeProvenance putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityAgentKnowledgeProvenance object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentKnowledgeProvenance securityAgentKnowledgeProvenance =
        (SecurityAgentKnowledgeProvenance) o;
    return Objects.equals(this.caseKey, securityAgentKnowledgeProvenance.caseKey)
        && Objects.equals(this.casePath, securityAgentKnowledgeProvenance.casePath)
        && Objects.equals(this.sourceId, securityAgentKnowledgeProvenance.sourceId)
        && Objects.equals(this.sourceType, securityAgentKnowledgeProvenance.sourceType)
        && Objects.equals(
            this.additionalProperties, securityAgentKnowledgeProvenance.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(caseKey, casePath, sourceId, sourceType, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentKnowledgeProvenance {\n");
    sb.append("    caseKey: ").append(toIndentedString(caseKey)).append("\n");
    sb.append("    casePath: ").append(toIndentedString(casePath)).append("\n");
    sb.append("    sourceId: ").append(toIndentedString(sourceId)).append("\n");
    sb.append("    sourceType: ").append(toIndentedString(sourceType)).append("\n");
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
