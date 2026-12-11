/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.dashboards.v1.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Mapping from result columns to node fields. Each result row feeds one node. */
@JsonPropertyOrder({
  TopologyRequestCustomProjection.JSON_PROPERTY_DIMENSIONS,
  TopologyRequestCustomProjection.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class TopologyRequestCustomProjection {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DIMENSIONS = "dimensions";
  private List<TopologyRequestCustomProjectionDimension> dimensions = new ArrayList<>();

  public static final String JSON_PROPERTY_TYPE = "type";
  private TopologyRequestCustomProjectionType type =
      TopologyRequestCustomProjectionType.CUSTOM_TOPOLOGY_MAP_NODE;

  public TopologyRequestCustomProjection() {}

  @JsonCreator
  public TopologyRequestCustomProjection(
      @JsonProperty(required = true, value = JSON_PROPERTY_DIMENSIONS)
          List<TopologyRequestCustomProjectionDimension> dimensions,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          TopologyRequestCustomProjectionType type) {
    this.dimensions = dimensions;
    for (TopologyRequestCustomProjectionDimension item : dimensions) {
      this.unparsed |= item.unparsed;
    }
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public TopologyRequestCustomProjection dimensions(
      List<TopologyRequestCustomProjectionDimension> dimensions) {
    this.dimensions = dimensions;
    for (TopologyRequestCustomProjectionDimension item : dimensions) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public TopologyRequestCustomProjection addDimensionsItem(
      TopologyRequestCustomProjectionDimension dimensionsItem) {
    this.dimensions.add(dimensionsItem);
    this.unparsed |= dimensionsItem.unparsed;
    return this;
  }

  /**
   * List of mappings from a result column to a node field. Each <code>dimension</code> must be
   * unique.
   *
   * @return dimensions
   */
  @JsonProperty(JSON_PROPERTY_DIMENSIONS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<TopologyRequestCustomProjectionDimension> getDimensions() {
    return dimensions;
  }

  public void setDimensions(List<TopologyRequestCustomProjectionDimension> dimensions) {
    this.dimensions = dimensions;
    if (dimensions != null) {
      for (TopologyRequestCustomProjectionDimension item : dimensions) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public TopologyRequestCustomProjection type(TopologyRequestCustomProjectionType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Projection type. Each result row is a node.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TopologyRequestCustomProjectionType getType() {
    return type;
  }

  public void setType(TopologyRequestCustomProjectionType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  /** Return true if this TopologyRequestCustomProjection object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TopologyRequestCustomProjection topologyRequestCustomProjection =
        (TopologyRequestCustomProjection) o;
    return Objects.equals(this.dimensions, topologyRequestCustomProjection.dimensions)
        && Objects.equals(this.type, topologyRequestCustomProjection.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dimensions, type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TopologyRequestCustomProjection {\n");
    sb.append("    dimensions: ").append(toIndentedString(dimensions)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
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
