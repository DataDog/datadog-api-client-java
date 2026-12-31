/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;

/** Y-axis controls for the widget. */
@JsonPropertyOrder({
  HeatMapWidgetDefinitionYaxis.JSON_PROPERTY_INCLUDE_ZERO,
  HeatMapWidgetDefinitionYaxis.JSON_PROPERTY_LABEL,
  HeatMapWidgetDefinitionYaxis.JSON_PROPERTY_MAX,
  HeatMapWidgetDefinitionYaxis.JSON_PROPERTY_MIN,
  HeatMapWidgetDefinitionYaxis.JSON_PROPERTY_NUM_BUCKETS,
  HeatMapWidgetDefinitionYaxis.JSON_PROPERTY_SCALE,
  HeatMapWidgetDefinitionYaxis.JSON_PROPERTY_SHOW_UNIT
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class HeatMapWidgetDefinitionYaxis {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_INCLUDE_ZERO = "include_zero";
  private Boolean includeZero;

  public static final String JSON_PROPERTY_LABEL = "label";
  private String label;

  public static final String JSON_PROPERTY_MAX = "max";
  private String max;

  public static final String JSON_PROPERTY_MIN = "min";
  private String min;

  public static final String JSON_PROPERTY_NUM_BUCKETS = "num_buckets";
  private Double numBuckets;

  public static final String JSON_PROPERTY_SCALE = "scale";
  private ScaleType scale;

  public static final String JSON_PROPERTY_SHOW_UNIT = "show_unit";
  private Boolean showUnit;

  public HeatMapWidgetDefinitionYaxis includeZero(Boolean includeZero) {
    this.includeZero = includeZero;
    return this;
  }

  /**
   * Include zero on the axis.
   *
   * @return includeZero
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INCLUDE_ZERO)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getIncludeZero() {
    return includeZero;
  }

  public void setIncludeZero(Boolean includeZero) {
    this.includeZero = includeZero;
  }

  public HeatMapWidgetDefinitionYaxis label(String label) {
    this.label = label;
    return this;
  }

  /**
   * The label of the axis to display on the graph. Only usable on Scatterplot Widgets.
   *
   * @return label
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LABEL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getLabel() {
    return label;
  }

  public void setLabel(String label) {
    this.label = label;
  }

  public HeatMapWidgetDefinitionYaxis max(String max) {
    this.max = max;
    return this;
  }

  /**
   * Specifies maximum numeric value to show on the axis. Defaults to <code>auto</code>.
   *
   * @return max
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MAX)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getMax() {
    return max;
  }

  public void setMax(String max) {
    this.max = max;
  }

  public HeatMapWidgetDefinitionYaxis min(String min) {
    this.min = min;
    return this;
  }

  /**
   * Specifies minimum numeric value to show on the axis. Defaults to <code>auto</code>.
   *
   * @return min
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MIN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getMin() {
    return min;
  }

  public void setMin(String min) {
    this.min = min;
  }

  public HeatMapWidgetDefinitionYaxis numBuckets(Double numBuckets) {
    this.numBuckets = numBuckets;
    return this;
  }

  /**
   * Num buckets.
   *
   * @return numBuckets
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NUM_BUCKETS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getNumBuckets() {
    return numBuckets;
  }

  public void setNumBuckets(Double numBuckets) {
    this.numBuckets = numBuckets;
  }

  public HeatMapWidgetDefinitionYaxis scale(ScaleType scale) {
    this.scale = scale;
    this.unparsed |= !scale.isValid();
    return this;
  }

  /**
   * Scale Type.
   *
   * @return scale
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SCALE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ScaleType getScale() {
    return scale;
  }

  public void setScale(ScaleType scale) {
    if (!scale.isValid()) {
      this.unparsed = true;
    }
    this.scale = scale;
  }

  public HeatMapWidgetDefinitionYaxis showUnit(Boolean showUnit) {
    this.showUnit = showUnit;
    return this;
  }

  /**
   * Whether to display the unit.
   *
   * @return showUnit
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SHOW_UNIT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getShowUnit() {
    return showUnit;
  }

  public void setShowUnit(Boolean showUnit) {
    this.showUnit = showUnit;
  }

  /** Return true if this HeatMapWidgetDefinitionYaxis object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    HeatMapWidgetDefinitionYaxis heatMapWidgetDefinitionYaxis = (HeatMapWidgetDefinitionYaxis) o;
    return Objects.equals(this.includeZero, heatMapWidgetDefinitionYaxis.includeZero)
        && Objects.equals(this.label, heatMapWidgetDefinitionYaxis.label)
        && Objects.equals(this.max, heatMapWidgetDefinitionYaxis.max)
        && Objects.equals(this.min, heatMapWidgetDefinitionYaxis.min)
        && Objects.equals(this.numBuckets, heatMapWidgetDefinitionYaxis.numBuckets)
        && Objects.equals(this.scale, heatMapWidgetDefinitionYaxis.scale)
        && Objects.equals(this.showUnit, heatMapWidgetDefinitionYaxis.showUnit);
  }

  @Override
  public int hashCode() {
    return Objects.hash(includeZero, label, max, min, numBuckets, scale, showUnit);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class HeatMapWidgetDefinitionYaxis {\n");
    sb.append("    includeZero: ").append(toIndentedString(includeZero)).append("\n");
    sb.append("    label: ").append(toIndentedString(label)).append("\n");
    sb.append("    max: ").append(toIndentedString(max)).append("\n");
    sb.append("    min: ").append(toIndentedString(min)).append("\n");
    sb.append("    numBuckets: ").append(toIndentedString(numBuckets)).append("\n");
    sb.append("    scale: ").append(toIndentedString(scale)).append("\n");
    sb.append("    showUnit: ").append(toIndentedString(showUnit)).append("\n");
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
