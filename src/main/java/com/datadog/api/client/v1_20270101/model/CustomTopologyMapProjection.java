/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Mappings from results to nodes.
 *
 * <p>A result is a table; each row feeds data to one node.
 *
 * <pre><code>+-----------+
 * | title     |
 * | subtitle  |
 * +-----------|
 * | values[0] |
 * | values[1] |
 * | ...       |
 * +-----------+
 * </code></pre>
 *
 * <p>Each 'dimension' of the projection is one of these slots in the node. (There is also an 'id'
 * dimension, to join nodes across requests.)
 *
 * <p>Each 'column' is the data column that feeds it.
 */
@JsonPropertyOrder({
  CustomTopologyMapProjection.JSON_PROPERTY_DIMENSIONS,
  CustomTopologyMapProjection.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CustomTopologyMapProjection {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DIMENSIONS = "dimensions";
  private List<CustomTopologyMapProjectionDimensionsItem> dimensions = new ArrayList<>();

  public static final String JSON_PROPERTY_TYPE = "type";
  private CustomTopologyMapProjectionType type;

  public CustomTopologyMapProjection() {}

  @JsonCreator
  public CustomTopologyMapProjection(
      @JsonProperty(required = true, value = JSON_PROPERTY_DIMENSIONS)
          List<CustomTopologyMapProjectionDimensionsItem> dimensions,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          CustomTopologyMapProjectionType type) {
    this.dimensions = dimensions;
    for (CustomTopologyMapProjectionDimensionsItem item : dimensions) {
      this.unparsed |= item.unparsed;
    }
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public CustomTopologyMapProjection dimensions(
      List<CustomTopologyMapProjectionDimensionsItem> dimensions) {
    this.dimensions = dimensions;
    for (CustomTopologyMapProjectionDimensionsItem item : dimensions) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public CustomTopologyMapProjection addDimensionsItem(
      CustomTopologyMapProjectionDimensionsItem dimensionsItem) {
    this.dimensions.add(dimensionsItem);
    this.unparsed |= dimensionsItem.unparsed;
    return this;
  }

  /**
   * Dimensions.
   *
   * @return dimensions
   */
  @JsonProperty(JSON_PROPERTY_DIMENSIONS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<CustomTopologyMapProjectionDimensionsItem> getDimensions() {
    return dimensions;
  }

  public void setDimensions(List<CustomTopologyMapProjectionDimensionsItem> dimensions) {
    this.dimensions = dimensions;
    if (dimensions != null) {
      for (CustomTopologyMapProjectionDimensionsItem item : dimensions) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public CustomTopologyMapProjection type(CustomTopologyMapProjectionType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Type discriminator.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public CustomTopologyMapProjectionType getType() {
    return type;
  }

  public void setType(CustomTopologyMapProjectionType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  /** Return true if this CustomTopologyMapProjection object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CustomTopologyMapProjection customTopologyMapProjection = (CustomTopologyMapProjection) o;
    return Objects.equals(this.dimensions, customTopologyMapProjection.dimensions)
        && Objects.equals(this.type, customTopologyMapProjection.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dimensions, type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CustomTopologyMapProjection {\n");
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
