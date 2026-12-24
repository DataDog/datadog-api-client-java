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
import java.util.Objects;

/** Scatterplot Projection Dimensions Item. */
@JsonPropertyOrder({
  ScatterplotProjectionDimensionsItem.JSON_PROPERTY_ALIAS,
  ScatterplotProjectionDimensionsItem.JSON_PROPERTY_COLUMN,
  ScatterplotProjectionDimensionsItem.JSON_PROPERTY_DIMENSION,
  ScatterplotProjectionDimensionsItem.JSON_PROPERTY_NUMBER_FORMAT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ScatterplotProjectionDimensionsItem {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ALIAS = "alias";
  private String alias;

  public static final String JSON_PROPERTY_COLUMN = "column";
  private String column;

  public static final String JSON_PROPERTY_DIMENSION = "dimension";
  private ScatterplotProjectionDimensionsItemDimension dimension;

  public static final String JSON_PROPERTY_NUMBER_FORMAT = "number_format";
  private WidgetNumberFormat numberFormat;

  public ScatterplotProjectionDimensionsItem() {}

  @JsonCreator
  public ScatterplotProjectionDimensionsItem(
      @JsonProperty(required = true, value = JSON_PROPERTY_COLUMN) String column,
      @JsonProperty(required = true, value = JSON_PROPERTY_DIMENSION)
          ScatterplotProjectionDimensionsItemDimension dimension) {
    this.column = column;
    this.dimension = dimension;
    this.unparsed |= dimension.unparsed;
  }

  public ScatterplotProjectionDimensionsItem alias(String alias) {
    this.alias = alias;
    return this;
  }

  /**
   * Optional human-readable display alias.
   *
   * @return alias
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ALIAS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getAlias() {
    return alias;
  }

  public void setAlias(String alias) {
    this.alias = alias;
  }

  public ScatterplotProjectionDimensionsItem column(String column) {
    this.column = column;
    return this;
  }

  /**
   * Column configuration.
   *
   * @return column
   */
  @JsonProperty(JSON_PROPERTY_COLUMN)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getColumn() {
    return column;
  }

  public void setColumn(String column) {
    this.column = column;
  }

  public ScatterplotProjectionDimensionsItem dimension(
      ScatterplotProjectionDimensionsItemDimension dimension) {
    this.dimension = dimension;
    this.unparsed |= dimension.unparsed;
    return this;
  }

  /**
   * Scatterplot Projection Dimensions Item Dimension.
   *
   * @return dimension
   */
  @JsonProperty(JSON_PROPERTY_DIMENSION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ScatterplotProjectionDimensionsItemDimension getDimension() {
    return dimension;
  }

  public void setDimension(ScatterplotProjectionDimensionsItemDimension dimension) {
    this.dimension = dimension;
    if (dimension != null) {
      this.unparsed |= dimension.unparsed;
    }
  }

  public ScatterplotProjectionDimensionsItem numberFormat(WidgetNumberFormat numberFormat) {
    this.numberFormat = numberFormat;
    this.unparsed |= numberFormat.unparsed;
    return this;
  }

  /**
   * Widget Number Format.
   *
   * @return numberFormat
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NUMBER_FORMAT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public WidgetNumberFormat getNumberFormat() {
    return numberFormat;
  }

  public void setNumberFormat(WidgetNumberFormat numberFormat) {
    this.numberFormat = numberFormat;
    if (numberFormat != null) {
      this.unparsed |= numberFormat.unparsed;
    }
  }

  /** Return true if this ScatterplotProjectionDimensionsItem object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ScatterplotProjectionDimensionsItem scatterplotProjectionDimensionsItem =
        (ScatterplotProjectionDimensionsItem) o;
    return Objects.equals(this.alias, scatterplotProjectionDimensionsItem.alias)
        && Objects.equals(this.column, scatterplotProjectionDimensionsItem.column)
        && Objects.equals(this.dimension, scatterplotProjectionDimensionsItem.dimension)
        && Objects.equals(this.numberFormat, scatterplotProjectionDimensionsItem.numberFormat);
  }

  @Override
  public int hashCode() {
    return Objects.hash(alias, column, dimension, numberFormat);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ScatterplotProjectionDimensionsItem {\n");
    sb.append("    alias: ").append(toIndentedString(alias)).append("\n");
    sb.append("    column: ").append(toIndentedString(column)).append("\n");
    sb.append("    dimension: ").append(toIndentedString(dimension)).append("\n");
    sb.append("    numberFormat: ").append(toIndentedString(numberFormat)).append("\n");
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
