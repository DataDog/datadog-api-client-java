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

/**
 * A rule that formats values according to where they fall on a range or scale
 *
 * <p>For example, can be used to implement a color scale whose shade is based on the data value's
 * position along the scale
 */
@JsonPropertyOrder({
  RangeFormattingRule.JSON_PROPERTY_MAX,
  RangeFormattingRule.JSON_PROPERTY_MIN,
  RangeFormattingRule.JSON_PROPERTY_PALETTE,
  RangeFormattingRule.JSON_PROPERTY_REVERSE,
  RangeFormattingRule.JSON_PROPERTY_SCALE,
  RangeFormattingRule.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RangeFormattingRule {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_MAX = "max";
  private Double max;

  public static final String JSON_PROPERTY_MIN = "min";
  private Double min;

  public static final String JSON_PROPERTY_PALETTE = "palette";
  private RangePalette palette;

  public static final String JSON_PROPERTY_REVERSE = "reverse";
  private Boolean reverse;

  public static final String JSON_PROPERTY_SCALE = "scale";
  private ScaleType scale;

  public static final String JSON_PROPERTY_TYPE = "type";
  private RangeFormattingRuleType type;

  public RangeFormattingRule() {}

  @JsonCreator
  public RangeFormattingRule(
      @JsonProperty(required = true, value = JSON_PROPERTY_PALETTE) RangePalette palette,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE) RangeFormattingRuleType type) {
    this.palette = palette;
    this.unparsed |= !palette.isValid();
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public RangeFormattingRule max(Double max) {
    this.max = max;
    return this;
  }

  /**
   * Max.
   *
   * @return max
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MAX)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getMax() {
    return max;
  }

  public void setMax(Double max) {
    this.max = max;
  }

  public RangeFormattingRule min(Double min) {
    this.min = min;
    return this;
  }

  /**
   * Min.
   *
   * @return min
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MIN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getMin() {
    return min;
  }

  public void setMin(Double min) {
    this.min = min;
  }

  public RangeFormattingRule palette(RangePalette palette) {
    this.palette = palette;
    this.unparsed |= !palette.isValid();
    return this;
  }

  /**
   * Range Palette.
   *
   * @return palette
   */
  @JsonProperty(JSON_PROPERTY_PALETTE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public RangePalette getPalette() {
    return palette;
  }

  public void setPalette(RangePalette palette) {
    if (!palette.isValid()) {
      this.unparsed = true;
    }
    this.palette = palette;
  }

  public RangeFormattingRule reverse(Boolean reverse) {
    this.reverse = reverse;
    return this;
  }

  /**
   * Whether to reverse the color palette scale, making high values get mapped to the low end of the
   * scale
   *
   * @return reverse
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REVERSE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getReverse() {
    return reverse;
  }

  public void setReverse(Boolean reverse) {
    this.reverse = reverse;
  }

  public RangeFormattingRule scale(ScaleType scale) {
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

  public RangeFormattingRule type(RangeFormattingRuleType type) {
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
  public RangeFormattingRuleType getType() {
    return type;
  }

  public void setType(RangeFormattingRuleType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  /** Return true if this RangeFormattingRule object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RangeFormattingRule rangeFormattingRule = (RangeFormattingRule) o;
    return Objects.equals(this.max, rangeFormattingRule.max)
        && Objects.equals(this.min, rangeFormattingRule.min)
        && Objects.equals(this.palette, rangeFormattingRule.palette)
        && Objects.equals(this.reverse, rangeFormattingRule.reverse)
        && Objects.equals(this.scale, rangeFormattingRule.scale)
        && Objects.equals(this.type, rangeFormattingRule.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(max, min, palette, reverse, scale, type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RangeFormattingRule {\n");
    sb.append("    max: ").append(toIndentedString(max)).append("\n");
    sb.append("    min: ").append(toIndentedString(min)).append("\n");
    sb.append("    palette: ").append(toIndentedString(palette)).append("\n");
    sb.append("    reverse: ").append(toIndentedString(reverse)).append("\n");
    sb.append("    scale: ").append(toIndentedString(scale)).append("\n");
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
