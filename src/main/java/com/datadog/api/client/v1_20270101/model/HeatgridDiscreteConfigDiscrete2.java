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

/** Heatgrid Discrete Config Discrete2. */
@JsonPropertyOrder({
  HeatgridDiscreteConfigDiscrete2.JSON_PROPERTY_MODE,
  HeatgridDiscreteConfigDiscrete2.JSON_PROPERTY_PRESET_NAME,
  HeatgridDiscreteConfigDiscrete2.JSON_PROPERTY_SOURCE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class HeatgridDiscreteConfigDiscrete2 {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_MODE = "mode";
  private HeatgridDiscreteMode mode;

  public static final String JSON_PROPERTY_PRESET_NAME = "preset_name";
  private HeatgridPresetName presetName;

  public static final String JSON_PROPERTY_SOURCE = "source";
  private HeatgridColorSourcePreset source;

  public HeatgridDiscreteConfigDiscrete2() {}

  @JsonCreator
  public HeatgridDiscreteConfigDiscrete2(
      @JsonProperty(required = true, value = JSON_PROPERTY_MODE) HeatgridDiscreteMode mode,
      @JsonProperty(required = true, value = JSON_PROPERTY_PRESET_NAME)
          HeatgridPresetName presetName,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE)
          HeatgridColorSourcePreset source) {
    this.mode = mode;
    this.unparsed |= !mode.isValid();
    this.presetName = presetName;
    this.unparsed |= !presetName.isValid();
    this.source = source;
    this.unparsed |= !source.isValid();
  }

  public HeatgridDiscreteConfigDiscrete2 mode(HeatgridDiscreteMode mode) {
    this.mode = mode;
    this.unparsed |= !mode.isValid();
    return this;
  }

  /**
   * Discrete color mode discriminator for heatgrids.
   *
   * @return mode
   */
  @JsonProperty(JSON_PROPERTY_MODE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public HeatgridDiscreteMode getMode() {
    return mode;
  }

  public void setMode(HeatgridDiscreteMode mode) {
    if (!mode.isValid()) {
      this.unparsed = true;
    }
    this.mode = mode;
  }

  public HeatgridDiscreteConfigDiscrete2 presetName(HeatgridPresetName presetName) {
    this.presetName = presetName;
    this.unparsed |= !presetName.isValid();
    return this;
  }

  /**
   * Heatgrid Preset Name.
   *
   * @return presetName
   */
  @JsonProperty(JSON_PROPERTY_PRESET_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public HeatgridPresetName getPresetName() {
    return presetName;
  }

  public void setPresetName(HeatgridPresetName presetName) {
    if (!presetName.isValid()) {
      this.unparsed = true;
    }
    this.presetName = presetName;
  }

  public HeatgridDiscreteConfigDiscrete2 source(HeatgridColorSourcePreset source) {
    this.source = source;
    this.unparsed |= !source.isValid();
    return this;
  }

  /**
   * Preset color source discriminator for heatgrids.
   *
   * @return source
   */
  @JsonProperty(JSON_PROPERTY_SOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public HeatgridColorSourcePreset getSource() {
    return source;
  }

  public void setSource(HeatgridColorSourcePreset source) {
    if (!source.isValid()) {
      this.unparsed = true;
    }
    this.source = source;
  }

  /** Return true if this HeatgridDiscreteConfigDiscrete2 object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    HeatgridDiscreteConfigDiscrete2 heatgridDiscreteConfigDiscrete2 =
        (HeatgridDiscreteConfigDiscrete2) o;
    return Objects.equals(this.mode, heatgridDiscreteConfigDiscrete2.mode)
        && Objects.equals(this.presetName, heatgridDiscreteConfigDiscrete2.presetName)
        && Objects.equals(this.source, heatgridDiscreteConfigDiscrete2.source);
  }

  @Override
  public int hashCode() {
    return Objects.hash(mode, presetName, source);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class HeatgridDiscreteConfigDiscrete2 {\n");
    sb.append("    mode: ").append(toIndentedString(mode)).append("\n");
    sb.append("    presetName: ").append(toIndentedString(presetName)).append("\n");
    sb.append("    source: ").append(toIndentedString(source)).append("\n");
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
