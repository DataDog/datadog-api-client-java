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
import java.util.UUID;
import org.openapitools.jackson.nullable.JsonNullable;

/** Attributes of an external tool action connection binding. */
@JsonPropertyOrder({
  SecurityAgentActionConnectionAttributes.JSON_PROPERTY_CONNECTION_ID,
  SecurityAgentActionConnectionAttributes.JSON_PROPERTY_CREATED_AT,
  SecurityAgentActionConnectionAttributes.JSON_PROPERTY_LAST_USE,
  SecurityAgentActionConnectionAttributes.JSON_PROPERTY_UPDATED_AT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SecurityAgentActionConnectionAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONNECTION_ID = "connection_id";
  private UUID connectionId;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_LAST_USE = "last_use";
  private JsonNullable<OffsetDateTime> lastUse = JsonNullable.<OffsetDateTime>undefined();

  public static final String JSON_PROPERTY_UPDATED_AT = "updated_at";
  private OffsetDateTime updatedAt;

  public SecurityAgentActionConnectionAttributes() {}

  @JsonCreator
  public SecurityAgentActionConnectionAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CONNECTION_ID) UUID connectionId) {
    this.connectionId = connectionId;
  }

  public SecurityAgentActionConnectionAttributes connectionId(UUID connectionId) {
    this.connectionId = connectionId;
    return this;
  }

  /**
   * Workflow Automation action connection UUID bound to this external source.
   *
   * @return connectionId
   */
  @JsonProperty(JSON_PROPERTY_CONNECTION_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getConnectionId() {
    return connectionId;
  }

  public void setConnectionId(UUID connectionId) {
    this.connectionId = connectionId;
  }

  /**
   * Timestamp when this binding was created.
   *
   * @return createdAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  /**
   * Timestamp when Bits Security Analyst last invoked this connection, or <code>null</code> if
   * never used.
   *
   * @return lastUse
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public OffsetDateTime getLastUse() {

    if (lastUse == null) {
      lastUse = JsonNullable.<OffsetDateTime>undefined();
    }
    return lastUse.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_LAST_USE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<OffsetDateTime> getLastUse_JsonNullable() {
    return lastUse;
  }

  @JsonProperty(JSON_PROPERTY_LAST_USE)
  private void setLastUse_JsonNullable(JsonNullable<OffsetDateTime> lastUse) {
    this.lastUse = lastUse;
  }

  /**
   * Timestamp when this binding was last updated.
   *
   * @return updatedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UPDATED_AT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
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
   * @return SecurityAgentActionConnectionAttributes
   */
  @JsonAnySetter
  public SecurityAgentActionConnectionAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this SecurityAgentActionConnectionAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SecurityAgentActionConnectionAttributes securityAgentActionConnectionAttributes =
        (SecurityAgentActionConnectionAttributes) o;
    return Objects.equals(this.connectionId, securityAgentActionConnectionAttributes.connectionId)
        && Objects.equals(this.createdAt, securityAgentActionConnectionAttributes.createdAt)
        && Objects.equals(this.lastUse, securityAgentActionConnectionAttributes.lastUse)
        && Objects.equals(this.updatedAt, securityAgentActionConnectionAttributes.updatedAt)
        && Objects.equals(
            this.additionalProperties,
            securityAgentActionConnectionAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(connectionId, createdAt, lastUse, updatedAt, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SecurityAgentActionConnectionAttributes {\n");
    sb.append("    connectionId: ").append(toIndentedString(connectionId)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    lastUse: ").append(toIndentedString(lastUse)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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
