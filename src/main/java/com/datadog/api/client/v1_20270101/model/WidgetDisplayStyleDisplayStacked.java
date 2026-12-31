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

/** Widget Display Style Display Stacked. */
@JsonPropertyOrder({
  WidgetDisplayStyleDisplayStacked.JSON_PROPERTY_LEGEND,
  WidgetDisplayStyleDisplayStacked.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class WidgetDisplayStyleDisplayStacked {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_LEGEND = "legend";
  private WidgetDisplayStyleDisplayStackedLegend legend;

  public static final String JSON_PROPERTY_TYPE = "type";
  private WidgetDisplayStyleDisplayStackedType type;

  public WidgetDisplayStyleDisplayStacked() {}

  @JsonCreator
  public WidgetDisplayStyleDisplayStacked(
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          WidgetDisplayStyleDisplayStackedType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public WidgetDisplayStyleDisplayStacked legend(WidgetDisplayStyleDisplayStackedLegend legend) {
    this.legend = legend;
    this.unparsed |= !legend.isValid();
    return this;
  }

  /**
   * Widget Display Style Display Stacked Legend.
   *
   * @return legend
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LEGEND)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public WidgetDisplayStyleDisplayStackedLegend getLegend() {
    return legend;
  }

  public void setLegend(WidgetDisplayStyleDisplayStackedLegend legend) {
    if (!legend.isValid()) {
      this.unparsed = true;
    }
    this.legend = legend;
  }

  public WidgetDisplayStyleDisplayStacked type(WidgetDisplayStyleDisplayStackedType type) {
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
  public WidgetDisplayStyleDisplayStackedType getType() {
    return type;
  }

  public void setType(WidgetDisplayStyleDisplayStackedType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  /** Return true if this WidgetDisplayStyleDisplayStacked object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    WidgetDisplayStyleDisplayStacked widgetDisplayStyleDisplayStacked =
        (WidgetDisplayStyleDisplayStacked) o;
    return Objects.equals(this.legend, widgetDisplayStyleDisplayStacked.legend)
        && Objects.equals(this.type, widgetDisplayStyleDisplayStacked.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(legend, type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class WidgetDisplayStyleDisplayStacked {\n");
    sb.append("    legend: ").append(toIndentedString(legend)).append("\n");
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
