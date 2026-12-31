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
 * The split graph widget allows you to create repeating units of a graph - one for each value in a
 * group (for example: one per service)
 */
@JsonPropertyOrder({
  SplitGraphWidgetDefinition.JSON_PROPERTY_DESCRIPTION,
  SplitGraphWidgetDefinition.JSON_PROPERTY_HAS_UNIFORM_Y_AXES,
  SplitGraphWidgetDefinition.JSON_PROPERTY_NOTES,
  SplitGraphWidgetDefinition.JSON_PROPERTY_SIZE,
  SplitGraphWidgetDefinition.JSON_PROPERTY_SOURCE_WIDGET_DEFINITION,
  SplitGraphWidgetDefinition.JSON_PROPERTY_SPLIT_CONFIG,
  SplitGraphWidgetDefinition.JSON_PROPERTY_TIME,
  SplitGraphWidgetDefinition.JSON_PROPERTY_TITLE,
  SplitGraphWidgetDefinition.JSON_PROPERTY_TITLE_ALIGN,
  SplitGraphWidgetDefinition.JSON_PROPERTY_TITLE_SIZE,
  SplitGraphWidgetDefinition.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class SplitGraphWidgetDefinition {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_HAS_UNIFORM_Y_AXES = "has_uniform_y_axes";
  private Boolean hasUniformYAxes;

  public static final String JSON_PROPERTY_NOTES = "notes";
  private String notes;

  public static final String JSON_PROPERTY_SIZE = "size";
  private FORMSIZES size;

  public static final String JSON_PROPERTY_SOURCE_WIDGET_DEFINITION = "source_widget_definition";
  private SplitGraphWidgetDefinitionSourceWidgetDefinition sourceWidgetDefinition;

  public static final String JSON_PROPERTY_SPLIT_CONFIG = "split_config";
  private SplitConfig splitConfig;

  public static final String JSON_PROPERTY_TIME = "time";
  private WidgetTime time;

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public static final String JSON_PROPERTY_TITLE_ALIGN = "title_align";
  private WidgetTextAlign titleAlign;

  public static final String JSON_PROPERTY_TITLE_SIZE = "title_size";
  private String titleSize;

  public static final String JSON_PROPERTY_TYPE = "type";
  private SplitGraphWidgetDefinitionType type;

  public SplitGraphWidgetDefinition() {}

  @JsonCreator
  public SplitGraphWidgetDefinition(
      @JsonProperty(required = true, value = JSON_PROPERTY_SIZE) FORMSIZES size,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE_WIDGET_DEFINITION)
          SplitGraphWidgetDefinitionSourceWidgetDefinition sourceWidgetDefinition,
      @JsonProperty(required = true, value = JSON_PROPERTY_SPLIT_CONFIG) SplitConfig splitConfig,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          SplitGraphWidgetDefinitionType type) {
    this.size = size;
    this.unparsed |= !size.isValid();
    this.sourceWidgetDefinition = sourceWidgetDefinition;
    this.unparsed |= sourceWidgetDefinition.unparsed;
    this.splitConfig = splitConfig;
    this.unparsed |= splitConfig.unparsed;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public SplitGraphWidgetDefinition description(String description) {
    this.description = description;
    return this;
  }

  /**
   * The description of the widget.
   *
   * @return description
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public SplitGraphWidgetDefinition hasUniformYAxes(Boolean hasUniformYAxes) {
    this.hasUniformYAxes = hasUniformYAxes;
    return this;
  }

  /**
   * Has uniform y axes.
   *
   * @return hasUniformYAxes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_HAS_UNIFORM_Y_AXES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getHasUniformYAxes() {
    return hasUniformYAxes;
  }

  public void setHasUniformYAxes(Boolean hasUniformYAxes) {
    this.hasUniformYAxes = hasUniformYAxes;
  }

  public SplitGraphWidgetDefinition notes(String notes) {
    this.notes = notes;
    return this;
  }

  /**
   * Optional free-form notes associated with the widget.
   *
   * @return notes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NOTES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getNotes() {
    return notes;
  }

  public void setNotes(String notes) {
    this.notes = notes;
  }

  public SplitGraphWidgetDefinition size(FORMSIZES size) {
    this.size = size;
    this.unparsed |= !size.isValid();
    return this;
  }

  /**
   * FORMSIZES.
   *
   * @return size
   */
  @JsonProperty(JSON_PROPERTY_SIZE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public FORMSIZES getSize() {
    return size;
  }

  public void setSize(FORMSIZES size) {
    if (!size.isValid()) {
      this.unparsed = true;
    }
    this.size = size;
  }

  public SplitGraphWidgetDefinition sourceWidgetDefinition(
      SplitGraphWidgetDefinitionSourceWidgetDefinition sourceWidgetDefinition) {
    this.sourceWidgetDefinition = sourceWidgetDefinition;
    this.unparsed |= sourceWidgetDefinition.unparsed;
    return this;
  }

  /**
   * Definition of the widget to split across multiple graphs.
   *
   * @return sourceWidgetDefinition
   */
  @JsonProperty(JSON_PROPERTY_SOURCE_WIDGET_DEFINITION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SplitGraphWidgetDefinitionSourceWidgetDefinition getSourceWidgetDefinition() {
    return sourceWidgetDefinition;
  }

  public void setSourceWidgetDefinition(
      SplitGraphWidgetDefinitionSourceWidgetDefinition sourceWidgetDefinition) {
    this.sourceWidgetDefinition = sourceWidgetDefinition;
    if (sourceWidgetDefinition != null) {
      this.unparsed |= sourceWidgetDefinition.unparsed;
    }
  }

  public SplitGraphWidgetDefinition splitConfig(SplitConfig splitConfig) {
    this.splitConfig = splitConfig;
    this.unparsed |= splitConfig.unparsed;
    return this;
  }

  /**
   * Split Config.
   *
   * @return splitConfig
   */
  @JsonProperty(JSON_PROPERTY_SPLIT_CONFIG)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SplitConfig getSplitConfig() {
    return splitConfig;
  }

  public void setSplitConfig(SplitConfig splitConfig) {
    this.splitConfig = splitConfig;
    if (splitConfig != null) {
      this.unparsed |= splitConfig.unparsed;
    }
  }

  public SplitGraphWidgetDefinition time(WidgetTime time) {
    this.time = time;
    this.unparsed |= time.unparsed;
    return this;
  }

  /**
   * Widget Time.
   *
   * @return time
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TIME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public WidgetTime getTime() {
    return time;
  }

  public void setTime(WidgetTime time) {
    this.time = time;
    if (time != null) {
      this.unparsed |= time.unparsed;
    }
  }

  public SplitGraphWidgetDefinition title(String title) {
    this.title = title;
    return this;
  }

  /**
   * Title of the widget.
   *
   * @return title
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TITLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public SplitGraphWidgetDefinition titleAlign(WidgetTextAlign titleAlign) {
    this.titleAlign = titleAlign;
    this.unparsed |= !titleAlign.isValid();
    return this;
  }

  /**
   * Widget Text Align.
   *
   * @return titleAlign
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TITLE_ALIGN)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public WidgetTextAlign getTitleAlign() {
    return titleAlign;
  }

  public void setTitleAlign(WidgetTextAlign titleAlign) {
    if (!titleAlign.isValid()) {
      this.unparsed = true;
    }
    this.titleAlign = titleAlign;
  }

  public SplitGraphWidgetDefinition titleSize(String titleSize) {
    this.titleSize = titleSize;
    return this;
  }

  /**
   * Size of the title.
   *
   * @return titleSize
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TITLE_SIZE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTitleSize() {
    return titleSize;
  }

  public void setTitleSize(String titleSize) {
    this.titleSize = titleSize;
  }

  public SplitGraphWidgetDefinition type(SplitGraphWidgetDefinitionType type) {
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
  public SplitGraphWidgetDefinitionType getType() {
    return type;
  }

  public void setType(SplitGraphWidgetDefinitionType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  /** Return true if this SplitGraphWidgetDefinition object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SplitGraphWidgetDefinition splitGraphWidgetDefinition = (SplitGraphWidgetDefinition) o;
    return Objects.equals(this.description, splitGraphWidgetDefinition.description)
        && Objects.equals(this.hasUniformYAxes, splitGraphWidgetDefinition.hasUniformYAxes)
        && Objects.equals(this.notes, splitGraphWidgetDefinition.notes)
        && Objects.equals(this.size, splitGraphWidgetDefinition.size)
        && Objects.equals(
            this.sourceWidgetDefinition, splitGraphWidgetDefinition.sourceWidgetDefinition)
        && Objects.equals(this.splitConfig, splitGraphWidgetDefinition.splitConfig)
        && Objects.equals(this.time, splitGraphWidgetDefinition.time)
        && Objects.equals(this.title, splitGraphWidgetDefinition.title)
        && Objects.equals(this.titleAlign, splitGraphWidgetDefinition.titleAlign)
        && Objects.equals(this.titleSize, splitGraphWidgetDefinition.titleSize)
        && Objects.equals(this.type, splitGraphWidgetDefinition.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        description,
        hasUniformYAxes,
        notes,
        size,
        sourceWidgetDefinition,
        splitConfig,
        time,
        title,
        titleAlign,
        titleSize,
        type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SplitGraphWidgetDefinition {\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    hasUniformYAxes: ").append(toIndentedString(hasUniformYAxes)).append("\n");
    sb.append("    notes: ").append(toIndentedString(notes)).append("\n");
    sb.append("    size: ").append(toIndentedString(size)).append("\n");
    sb.append("    sourceWidgetDefinition: ")
        .append(toIndentedString(sourceWidgetDefinition))
        .append("\n");
    sb.append("    splitConfig: ").append(toIndentedString(splitConfig)).append("\n");
    sb.append("    time: ").append(toIndentedString(time)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    titleAlign: ").append(toIndentedString(titleAlign)).append("\n");
    sb.append("    titleSize: ").append(toIndentedString(titleSize)).append("\n");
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
