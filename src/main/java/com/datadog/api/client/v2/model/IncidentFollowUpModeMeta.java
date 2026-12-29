/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Follow-up routing information for the incident's organization. */
@JsonPropertyOrder({IncidentFollowUpModeMeta.JSON_PROPERTY_FOLLOW_UP_MODE})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IncidentFollowUpModeMeta {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FOLLOW_UP_MODE = "follow_up_mode";
  private IncidentFollowUpMode followUpMode;

  public IncidentFollowUpModeMeta followUpMode(IncidentFollowUpMode followUpMode) {
    this.followUpMode = followUpMode;
    this.unparsed |= !followUpMode.isValid();
    return this;
  }

  /**
   * The follow-up mode for the incident's organization. <code>legacy</code> means the organization
   * uses incident todos. <code>external</code> means it uses follow-up drafts and linked work
   * items.
   *
   * @return followUpMode
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FOLLOW_UP_MODE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public IncidentFollowUpMode getFollowUpMode() {
    return followUpMode;
  }

  public void setFollowUpMode(IncidentFollowUpMode followUpMode) {
    if (!followUpMode.isValid()) {
      this.unparsed = true;
    }
    this.followUpMode = followUpMode;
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
   * @return IncidentFollowUpModeMeta
   */
  @JsonAnySetter
  public IncidentFollowUpModeMeta putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IncidentFollowUpModeMeta object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IncidentFollowUpModeMeta incidentFollowUpModeMeta = (IncidentFollowUpModeMeta) o;
    return Objects.equals(this.followUpMode, incidentFollowUpModeMeta.followUpMode)
        && Objects.equals(this.additionalProperties, incidentFollowUpModeMeta.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(followUpMode, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IncidentFollowUpModeMeta {\n");
    sb.append("    followUpMode: ").append(toIndentedString(followUpMode)).append("\n");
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
