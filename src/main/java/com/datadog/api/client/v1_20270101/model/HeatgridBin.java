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

/** Heatgrid Bin. */
@JsonPropertyOrder({
  HeatgridBin.JSON_PROPERTY_COLOR,
  HeatgridBin.JSON_PROPERTY_LABEL,
  HeatgridBin.JSON_PROPERTY_LOWER_BOUND
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class HeatgridBin {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COLOR = "color";
  private HeatgridColor color;

  public static final String JSON_PROPERTY_LABEL = "label";
  private String label;

  public static final String JSON_PROPERTY_LOWER_BOUND = "lower_bound";
  private Double lowerBound;

  public HeatgridBin() {}

  @JsonCreator
  public HeatgridBin(
      @JsonProperty(required = true, value = JSON_PROPERTY_COLOR) HeatgridColor color) {
    this.color = color;
    this.unparsed |= color.unparsed;
  }

  public HeatgridBin color(HeatgridColor color) {
    this.color = color;
    this.unparsed |= color.unparsed;
    return this;
  }

  /**
   * A color string, or two color strings for the light and dark themes, in that order.
   *
   * @return color
   */
  @JsonProperty(JSON_PROPERTY_COLOR)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public HeatgridColor getColor() {
    return color;
  }

  public void setColor(HeatgridColor color) {
    this.color = color;
    if (color != null) {
      this.unparsed |= color.unparsed;
    }
  }

  public HeatgridBin label(String label) {
    this.label = label;
    return this;
  }

  /**
   * User-facing name for this bin, shown in the cell tooltip. Custom source only.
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

  public HeatgridBin lowerBound(Double lowerBound) {
    this.lowerBound = lowerBound;
    return this;
  }

  /**
   * Inclusive lower threshold for this bin's value range. Optional — if omitted, the renderer
   * auto-distributes the threshold across the data range. Always omitted on bins[0], whose lower
   * bound is effectively negative infinity (it catches all values below bins[1].lower_bound).
   *
   * @return lowerBound
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LOWER_BOUND)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getLowerBound() {
    return lowerBound;
  }

  public void setLowerBound(Double lowerBound) {
    this.lowerBound = lowerBound;
  }

  /** Return true if this HeatgridBin object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    HeatgridBin heatgridBin = (HeatgridBin) o;
    return Objects.equals(this.color, heatgridBin.color)
        && Objects.equals(this.label, heatgridBin.label)
        && Objects.equals(this.lowerBound, heatgridBin.lowerBound);
  }

  @Override
  public int hashCode() {
    return Objects.hash(color, label, lowerBound);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class HeatgridBin {\n");
    sb.append("    color: ").append(toIndentedString(color)).append("\n");
    sb.append("    label: ").append(toIndentedString(label)).append("\n");
    sb.append("    lowerBound: ").append(toIndentedString(lowerBound)).append("\n");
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
