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

/** Heatgrid Gradient Config Gradient. */
@JsonPropertyOrder({
  HeatgridGradientConfigGradient.JSON_PROPERTY_MODE,
  HeatgridGradientConfigGradient.JSON_PROPERTY_SOURCE,
  HeatgridGradientConfigGradient.JSON_PROPERTY_STOPS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class HeatgridGradientConfigGradient {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_MODE = "mode";
  private HeatgridGradientMode mode;

  public static final String JSON_PROPERTY_SOURCE = "source";
  private HeatgridColorSourceCustom source;

  public static final String JSON_PROPERTY_STOPS = "stops";
  private List<HeatgridStop> stops = new ArrayList<>();

  public HeatgridGradientConfigGradient() {}

  @JsonCreator
  public HeatgridGradientConfigGradient(
      @JsonProperty(required = true, value = JSON_PROPERTY_MODE) HeatgridGradientMode mode,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE) HeatgridColorSourceCustom source,
      @JsonProperty(required = true, value = JSON_PROPERTY_STOPS) List<HeatgridStop> stops) {
    this.mode = mode;
    this.unparsed |= !mode.isValid();
    this.source = source;
    this.unparsed |= !source.isValid();
    this.stops = stops;
    for (HeatgridStop item : stops) {
      this.unparsed |= item.unparsed;
    }
  }

  public HeatgridGradientConfigGradient mode(HeatgridGradientMode mode) {
    this.mode = mode;
    this.unparsed |= !mode.isValid();
    return this;
  }

  /**
   * Gradient color mode discriminator for heatgrids.
   *
   * @return mode
   */
  @JsonProperty(JSON_PROPERTY_MODE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public HeatgridGradientMode getMode() {
    return mode;
  }

  public void setMode(HeatgridGradientMode mode) {
    if (!mode.isValid()) {
      this.unparsed = true;
    }
    this.mode = mode;
  }

  public HeatgridGradientConfigGradient source(HeatgridColorSourceCustom source) {
    this.source = source;
    this.unparsed |= !source.isValid();
    return this;
  }

  /**
   * Custom color source discriminator for heatgrids.
   *
   * @return source
   */
  @JsonProperty(JSON_PROPERTY_SOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public HeatgridColorSourceCustom getSource() {
    return source;
  }

  public void setSource(HeatgridColorSourceCustom source) {
    if (!source.isValid()) {
      this.unparsed = true;
    }
    this.source = source;
  }

  public HeatgridGradientConfigGradient stops(List<HeatgridStop> stops) {
    this.stops = stops;
    for (HeatgridStop item : stops) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public HeatgridGradientConfigGradient addStopsItem(HeatgridStop stopsItem) {
    this.stops.add(stopsItem);
    this.unparsed |= stopsItem.unparsed;
    return this;
  }

  /**
   * Stops.
   *
   * @return stops
   */
  @JsonProperty(JSON_PROPERTY_STOPS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<HeatgridStop> getStops() {
    return stops;
  }

  public void setStops(List<HeatgridStop> stops) {
    this.stops = stops;
    if (stops != null) {
      for (HeatgridStop item : stops) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  /** Return true if this HeatgridGradientConfigGradient object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    HeatgridGradientConfigGradient heatgridGradientConfigGradient =
        (HeatgridGradientConfigGradient) o;
    return Objects.equals(this.mode, heatgridGradientConfigGradient.mode)
        && Objects.equals(this.source, heatgridGradientConfigGradient.source)
        && Objects.equals(this.stops, heatgridGradientConfigGradient.stops);
  }

  @Override
  public int hashCode() {
    return Objects.hash(mode, source, stops);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class HeatgridGradientConfigGradient {\n");
    sb.append("    mode: ").append(toIndentedString(mode)).append("\n");
    sb.append("    source: ").append(toIndentedString(source)).append("\n");
    sb.append("    stops: ").append(toIndentedString(stops)).append("\n");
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
