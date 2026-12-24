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

/** Connection list metadata. Counts are returned directly in metadata, without a page wrapper. */
@JsonPropertyOrder({
  ActionPlatformConnectionsMeta.JSON_PROPERTY_INTEGRATION_COUNTS,
  ActionPlatformConnectionsMeta.JSON_PROPERTY_TOTAL,
  ActionPlatformConnectionsMeta.JSON_PROPERTY_TOTAL_FILTERED
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ActionPlatformConnectionsMeta {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_INTEGRATION_COUNTS = "integration_counts";
  private List<ActionPlatformIntegrationCount> integrationCounts = new ArrayList<>();

  public static final String JSON_PROPERTY_TOTAL = "total";
  private Long total;

  public static final String JSON_PROPERTY_TOTAL_FILTERED = "total_filtered";
  private Long totalFiltered;

  public ActionPlatformConnectionsMeta() {}

  @JsonCreator
  public ActionPlatformConnectionsMeta(
      @JsonProperty(required = true, value = JSON_PROPERTY_INTEGRATION_COUNTS)
          List<ActionPlatformIntegrationCount> integrationCounts,
      @JsonProperty(required = true, value = JSON_PROPERTY_TOTAL) Long total,
      @JsonProperty(required = true, value = JSON_PROPERTY_TOTAL_FILTERED) Long totalFiltered) {
    this.integrationCounts = integrationCounts;
    if (integrationCounts != null) {
      for (ActionPlatformIntegrationCount item : integrationCounts) {
        this.unparsed |= item.unparsed;
      }
    }
    this.total = total;
    this.totalFiltered = totalFiltered;
  }

  public ActionPlatformConnectionsMeta integrationCounts(
      List<ActionPlatformIntegrationCount> integrationCounts) {
    this.integrationCounts = integrationCounts;
    for (ActionPlatformIntegrationCount item : integrationCounts) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public ActionPlatformConnectionsMeta addIntegrationCountsItem(
      ActionPlatformIntegrationCount integrationCountsItem) {
    this.integrationCounts.add(integrationCountsItem);
    this.unparsed |= integrationCountsItem.unparsed;
    return this;
  }

  /**
   * Counts by integration.
   *
   * @return integrationCounts
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INTEGRATION_COUNTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<ActionPlatformIntegrationCount> getIntegrationCounts() {
    return integrationCounts;
  }

  public void setIntegrationCounts(List<ActionPlatformIntegrationCount> integrationCounts) {
    this.integrationCounts = integrationCounts;
    if (integrationCounts != null) {
      for (ActionPlatformIntegrationCount item : integrationCounts) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ActionPlatformConnectionsMeta total(Long total) {
    this.total = total;
    return this;
  }

  /**
   * Total number of connections.
   *
   * @return total
   */
  @JsonProperty(JSON_PROPERTY_TOTAL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getTotal() {
    return total;
  }

  public void setTotal(Long total) {
    this.total = total;
  }

  public ActionPlatformConnectionsMeta totalFiltered(Long totalFiltered) {
    this.totalFiltered = totalFiltered;
    return this;
  }

  /**
   * Number of filtered connections.
   *
   * @return totalFiltered
   */
  @JsonProperty(JSON_PROPERTY_TOTAL_FILTERED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getTotalFiltered() {
    return totalFiltered;
  }

  public void setTotalFiltered(Long totalFiltered) {
    this.totalFiltered = totalFiltered;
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
   * @return ActionPlatformConnectionsMeta
   */
  @JsonAnySetter
  public ActionPlatformConnectionsMeta putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ActionPlatformConnectionsMeta object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ActionPlatformConnectionsMeta actionPlatformConnectionsMeta = (ActionPlatformConnectionsMeta) o;
    return Objects.equals(this.integrationCounts, actionPlatformConnectionsMeta.integrationCounts)
        && Objects.equals(this.total, actionPlatformConnectionsMeta.total)
        && Objects.equals(this.totalFiltered, actionPlatformConnectionsMeta.totalFiltered)
        && Objects.equals(
            this.additionalProperties, actionPlatformConnectionsMeta.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(integrationCounts, total, totalFiltered, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ActionPlatformConnectionsMeta {\n");
    sb.append("    integrationCounts: ").append(toIndentedString(integrationCounts)).append("\n");
    sb.append("    total: ").append(toIndentedString(total)).append("\n");
    sb.append("    totalFiltered: ").append(toIndentedString(totalFiltered)).append("\n");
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
