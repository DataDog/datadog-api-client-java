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

/** Visual style configuration for bar chart and toplist widgets. */
@JsonPropertyOrder({
  WidgetDisplayStyle.JSON_PROPERTY_DISPLAY,
  WidgetDisplayStyle.JSON_PROPERTY_PALETTE,
  WidgetDisplayStyle.JSON_PROPERTY_SCALING
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class WidgetDisplayStyle {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DISPLAY = "display";
  private WidgetDisplayStyleDisplay display;

  public static final String JSON_PROPERTY_PALETTE = "palette";
  private String palette;

  public static final String JSON_PROPERTY_SCALING = "scaling";
  private WidgetDisplayStyleScaling scaling;

  public WidgetDisplayStyle display(WidgetDisplayStyleDisplay display) {
    this.display = display;
    this.unparsed |= display.unparsed;
    return this;
  }

  /**
   * Widget Display Style Display.
   *
   * @return display
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DISPLAY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public WidgetDisplayStyleDisplay getDisplay() {
    return display;
  }

  public void setDisplay(WidgetDisplayStyleDisplay display) {
    this.display = display;
    if (display != null) {
      this.unparsed |= display.unparsed;
    }
  }

  public WidgetDisplayStyle palette(String palette) {
    this.palette = palette;
    return this;
  }

  /**
   * Palette.
   *
   * @return palette
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PALETTE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getPalette() {
    return palette;
  }

  public void setPalette(String palette) {
    this.palette = palette;
  }

  public WidgetDisplayStyle scaling(WidgetDisplayStyleScaling scaling) {
    this.scaling = scaling;
    this.unparsed |= !scaling.isValid();
    return this;
  }

  /**
   * Widget Display Style Scaling.
   *
   * @return scaling
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SCALING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public WidgetDisplayStyleScaling getScaling() {
    return scaling;
  }

  public void setScaling(WidgetDisplayStyleScaling scaling) {
    if (!scaling.isValid()) {
      this.unparsed = true;
    }
    this.scaling = scaling;
  }

  /** Return true if this WidgetDisplayStyle object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    WidgetDisplayStyle widgetDisplayStyle = (WidgetDisplayStyle) o;
    return Objects.equals(this.display, widgetDisplayStyle.display)
        && Objects.equals(this.palette, widgetDisplayStyle.palette)
        && Objects.equals(this.scaling, widgetDisplayStyle.scaling);
  }

  @Override
  public int hashCode() {
    return Objects.hash(display, palette, scaling);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class WidgetDisplayStyle {\n");
    sb.append("    display: ").append(toIndentedString(display)).append("\n");
    sb.append("    palette: ").append(toIndentedString(palette)).append("\n");
    sb.append("    scaling: ").append(toIndentedString(scaling)).append("\n");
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
