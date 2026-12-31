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
 * Projection for the DDSQL host map request. Maps dataset columns to map dimensions: <code>node
 * </code> identifies the entity, repeated <code>group</code> entries define the grouping hierarchy
 * (outermost first), and <code>fill</code>/<code>size</code> drive the tile color and size.
 */
@JsonPropertyOrder({
  HostmapProjection.JSON_PROPERTY_DIMENSIONS,
  HostmapProjection.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class HostmapProjection {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DIMENSIONS = "dimensions";
  private List<HostmapProjectionDimensionsItem> dimensions = new ArrayList<>();

  public static final String JSON_PROPERTY_TYPE = "type";
  private HostmapProjectionType type;

  public HostmapProjection() {}

  @JsonCreator
  public HostmapProjection(
      @JsonProperty(required = true, value = JSON_PROPERTY_DIMENSIONS)
          List<HostmapProjectionDimensionsItem> dimensions,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE) HostmapProjectionType type) {
    this.dimensions = dimensions;
    for (HostmapProjectionDimensionsItem item : dimensions) {
      this.unparsed |= item.unparsed;
    }
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public HostmapProjection dimensions(List<HostmapProjectionDimensionsItem> dimensions) {
    this.dimensions = dimensions;
    for (HostmapProjectionDimensionsItem item : dimensions) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public HostmapProjection addDimensionsItem(HostmapProjectionDimensionsItem dimensionsItem) {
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
  public List<HostmapProjectionDimensionsItem> getDimensions() {
    return dimensions;
  }

  public void setDimensions(List<HostmapProjectionDimensionsItem> dimensions) {
    this.dimensions = dimensions;
    if (dimensions != null) {
      for (HostmapProjectionDimensionsItem item : dimensions) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public HostmapProjection type(HostmapProjectionType type) {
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
  public HostmapProjectionType getType() {
    return type;
  }

  public void setType(HostmapProjectionType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  /** Return true if this HostmapProjection object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    HostmapProjection hostmapProjection = (HostmapProjection) o;
    return Objects.equals(this.dimensions, hostmapProjection.dimensions)
        && Objects.equals(this.type, hostmapProjection.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dimensions, type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class HostmapProjection {\n");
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
