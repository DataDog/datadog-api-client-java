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
 * The embedded app widget displays an App Builder app on a dashboard. Exactly one of <code>app_id
 * </code> or <code>template_id</code> must be provided; they cannot be provided together.
 */
@JsonPropertyOrder({
  EmbeddedAppWidgetDefinitionAppId.JSON_PROPERTY_APP_ID,
  EmbeddedAppWidgetDefinitionAppId.JSON_PROPERTY_DESCRIPTION,
  EmbeddedAppWidgetDefinitionAppId.JSON_PROPERTY_INPUTS,
  EmbeddedAppWidgetDefinitionAppId.JSON_PROPERTY_NOTES,
  EmbeddedAppWidgetDefinitionAppId.JSON_PROPERTY_TIME,
  EmbeddedAppWidgetDefinitionAppId.JSON_PROPERTY_TITLE,
  EmbeddedAppWidgetDefinitionAppId.JSON_PROPERTY_TITLE_ALIGN,
  EmbeddedAppWidgetDefinitionAppId.JSON_PROPERTY_TITLE_SIZE,
  EmbeddedAppWidgetDefinitionAppId.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class EmbeddedAppWidgetDefinitionAppId {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_APP_ID = "app_id";
  private String appId;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_INPUTS = "inputs";
  private List<AppBuilderInputValue> inputs = null;

  public static final String JSON_PROPERTY_NOTES = "notes";
  private String notes;

  public static final String JSON_PROPERTY_TIME = "time";
  private WidgetTime time;

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public static final String JSON_PROPERTY_TITLE_ALIGN = "title_align";
  private WidgetTextAlign titleAlign;

  public static final String JSON_PROPERTY_TITLE_SIZE = "title_size";
  private String titleSize;

  public static final String JSON_PROPERTY_TYPE = "type";
  private EmbeddedAppWidgetDefinitionType type;

  public EmbeddedAppWidgetDefinitionAppId() {}

  @JsonCreator
  public EmbeddedAppWidgetDefinitionAppId(
      @JsonProperty(required = true, value = JSON_PROPERTY_APP_ID) String appId,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          EmbeddedAppWidgetDefinitionType type) {
    this.appId = appId;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public EmbeddedAppWidgetDefinitionAppId appId(String appId) {
    this.appId = appId;
    return this;
  }

  /**
   * UUID of the App Builder app to embed.
   *
   * @return appId
   */
  @JsonProperty(JSON_PROPERTY_APP_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getAppId() {
    return appId;
  }

  public void setAppId(String appId) {
    this.appId = appId;
  }

  public EmbeddedAppWidgetDefinitionAppId description(String description) {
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

  public EmbeddedAppWidgetDefinitionAppId inputs(List<AppBuilderInputValue> inputs) {
    this.inputs = inputs;
    if (inputs != null) {
      for (AppBuilderInputValue item : inputs) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public EmbeddedAppWidgetDefinitionAppId addInputsItem(AppBuilderInputValue inputsItem) {
    if (this.inputs == null) {
      this.inputs = new ArrayList<>();
    }
    this.inputs.add(inputsItem);
    this.unparsed |= inputsItem.unparsed;
    return this;
  }

  /**
   * Inputs.
   *
   * @return inputs
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INPUTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<AppBuilderInputValue> getInputs() {
    return inputs;
  }

  public void setInputs(List<AppBuilderInputValue> inputs) {
    this.inputs = inputs;
    if (inputs != null) {
      for (AppBuilderInputValue item : inputs) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public EmbeddedAppWidgetDefinitionAppId notes(String notes) {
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

  public EmbeddedAppWidgetDefinitionAppId time(WidgetTime time) {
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

  public EmbeddedAppWidgetDefinitionAppId title(String title) {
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

  public EmbeddedAppWidgetDefinitionAppId titleAlign(WidgetTextAlign titleAlign) {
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

  public EmbeddedAppWidgetDefinitionAppId titleSize(String titleSize) {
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

  public EmbeddedAppWidgetDefinitionAppId type(EmbeddedAppWidgetDefinitionType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Type of the embedded app widget.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public EmbeddedAppWidgetDefinitionType getType() {
    return type;
  }

  public void setType(EmbeddedAppWidgetDefinitionType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  /** Return true if this EmbeddedAppWidgetDefinitionAppId object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EmbeddedAppWidgetDefinitionAppId embeddedAppWidgetDefinitionAppId =
        (EmbeddedAppWidgetDefinitionAppId) o;
    return Objects.equals(this.appId, embeddedAppWidgetDefinitionAppId.appId)
        && Objects.equals(this.description, embeddedAppWidgetDefinitionAppId.description)
        && Objects.equals(this.inputs, embeddedAppWidgetDefinitionAppId.inputs)
        && Objects.equals(this.notes, embeddedAppWidgetDefinitionAppId.notes)
        && Objects.equals(this.time, embeddedAppWidgetDefinitionAppId.time)
        && Objects.equals(this.title, embeddedAppWidgetDefinitionAppId.title)
        && Objects.equals(this.titleAlign, embeddedAppWidgetDefinitionAppId.titleAlign)
        && Objects.equals(this.titleSize, embeddedAppWidgetDefinitionAppId.titleSize)
        && Objects.equals(this.type, embeddedAppWidgetDefinitionAppId.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        appId, description, inputs, notes, time, title, titleAlign, titleSize, type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EmbeddedAppWidgetDefinitionAppId {\n");
    sb.append("    appId: ").append(toIndentedString(appId)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    inputs: ").append(toIndentedString(inputs)).append("\n");
    sb.append("    notes: ").append(toIndentedString(notes)).append("\n");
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
