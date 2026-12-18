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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** Complete ordered list of active managed selective holdout UUIDs. */
@JsonPropertyOrder({
  ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes.JSON_PROPERTY_HOLDOUT_IDS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_HOLDOUT_IDS = "holdout_ids";
  private List<UUID> holdoutIds = new ArrayList<>();

  public ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes() {}

  @JsonCreator
  public ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_HOLDOUT_IDS) List<UUID> holdoutIds) {
    this.holdoutIds = holdoutIds;
  }

  public ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes holdoutIds(
      List<UUID> holdoutIds) {
    this.holdoutIds = holdoutIds;
    return this;
  }

  public ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes addHoldoutIdsItem(
      UUID holdoutIdsItem) {
    this.holdoutIds.add(holdoutIdsItem);
    return this;
  }

  /**
   * Non-empty ordered list of distinct managed selective holdout UUIDs.
   *
   * @return holdoutIds
   */
  @JsonProperty(JSON_PROPERTY_HOLDOUT_IDS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<UUID> getHoldoutIds() {
    return holdoutIds;
  }

  public void setHoldoutIds(List<UUID> holdoutIds) {
    this.holdoutIds = holdoutIds;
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
   * @return ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes
   */
  @JsonAnySetter
  public ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes putAdditionalProperty(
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

  /**
   * Return true if this ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes object is
   * equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes
        experimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes =
            (ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes) o;
    return Objects.equals(
            this.holdoutIds,
            experimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes.holdoutIds)
        && Objects.equals(
            this.additionalProperties,
            experimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(holdoutIds, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ExperimentsUpdateExperimentHoldoutOrderV2RequestDataAttributes {\n");
    sb.append("    holdoutIds: ").append(toIndentedString(holdoutIds)).append("\n");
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
