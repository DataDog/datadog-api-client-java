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
 * The funnel visualization displays a funnel of user sessions that maps a sequence of view
 * navigation and user interaction in your application.
 */
@JsonPropertyOrder({
  FunnelWidgetDefinition.JSON_PROPERTY_DESCRIPTION,
  FunnelWidgetDefinition.JSON_PROPERTY_GROUPED_DISPLAY,
  FunnelWidgetDefinition.JSON_PROPERTY_NOTES,
  FunnelWidgetDefinition.JSON_PROPERTY_REQUESTS,
  FunnelWidgetDefinition.JSON_PROPERTY_TIME,
  FunnelWidgetDefinition.JSON_PROPERTY_TITLE,
  FunnelWidgetDefinition.JSON_PROPERTY_TITLE_ALIGN,
  FunnelWidgetDefinition.JSON_PROPERTY_TITLE_SIZE,
  FunnelWidgetDefinition.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FunnelWidgetDefinition {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_GROUPED_DISPLAY = "grouped_display";
  private FunnelGroupByDisplay groupedDisplay;

  public static final String JSON_PROPERTY_NOTES = "notes";
  private String notes;

  public static final String JSON_PROPERTY_REQUESTS = "requests";
  private List<FunnelWidgetDefinitionRequestsItem> requests = new ArrayList<>();

  public static final String JSON_PROPERTY_TIME = "time";
  private WidgetTime time;

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public static final String JSON_PROPERTY_TITLE_ALIGN = "title_align";
  private WidgetTextAlign titleAlign;

  public static final String JSON_PROPERTY_TITLE_SIZE = "title_size";
  private String titleSize;

  public static final String JSON_PROPERTY_TYPE = "type";
  private FunnelWidgetDefinitionType type;

  public FunnelWidgetDefinition() {}

  @JsonCreator
  public FunnelWidgetDefinition(
      @JsonProperty(required = true, value = JSON_PROPERTY_REQUESTS)
          List<FunnelWidgetDefinitionRequestsItem> requests,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE) FunnelWidgetDefinitionType type) {
    this.requests = requests;
    for (FunnelWidgetDefinitionRequestsItem item : requests) {
      this.unparsed |= item.unparsed;
    }
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public FunnelWidgetDefinition description(String description) {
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

  public FunnelWidgetDefinition groupedDisplay(FunnelGroupByDisplay groupedDisplay) {
    this.groupedDisplay = groupedDisplay;
    this.unparsed |= !groupedDisplay.isValid();
    return this;
  }

  /**
   * Defines how group-by are displayed in the funnel with a steps viz - stacked: the group-by are
   * displayed on a single bar on top of each other - side_by_side: the group-by are displayed as a
   * side-by-side bar chart for each step
   *
   * @return groupedDisplay
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_GROUPED_DISPLAY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public FunnelGroupByDisplay getGroupedDisplay() {
    return groupedDisplay;
  }

  public void setGroupedDisplay(FunnelGroupByDisplay groupedDisplay) {
    if (!groupedDisplay.isValid()) {
      this.unparsed = true;
    }
    this.groupedDisplay = groupedDisplay;
  }

  public FunnelWidgetDefinition notes(String notes) {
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

  public FunnelWidgetDefinition requests(List<FunnelWidgetDefinitionRequestsItem> requests) {
    this.requests = requests;
    for (FunnelWidgetDefinitionRequestsItem item : requests) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public FunnelWidgetDefinition addRequestsItem(FunnelWidgetDefinitionRequestsItem requestsItem) {
    this.requests.add(requestsItem);
    this.unparsed |= requestsItem.unparsed;
    return this;
  }

  /**
   * List of widget requests.
   *
   * @return requests
   */
  @JsonProperty(JSON_PROPERTY_REQUESTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<FunnelWidgetDefinitionRequestsItem> getRequests() {
    return requests;
  }

  public void setRequests(List<FunnelWidgetDefinitionRequestsItem> requests) {
    this.requests = requests;
    if (requests != null) {
      for (FunnelWidgetDefinitionRequestsItem item : requests) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public FunnelWidgetDefinition time(WidgetTime time) {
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

  public FunnelWidgetDefinition title(String title) {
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

  public FunnelWidgetDefinition titleAlign(WidgetTextAlign titleAlign) {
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

  public FunnelWidgetDefinition titleSize(String titleSize) {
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

  public FunnelWidgetDefinition type(FunnelWidgetDefinitionType type) {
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
  public FunnelWidgetDefinitionType getType() {
    return type;
  }

  public void setType(FunnelWidgetDefinitionType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  /** Return true if this FunnelWidgetDefinition object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FunnelWidgetDefinition funnelWidgetDefinition = (FunnelWidgetDefinition) o;
    return Objects.equals(this.description, funnelWidgetDefinition.description)
        && Objects.equals(this.groupedDisplay, funnelWidgetDefinition.groupedDisplay)
        && Objects.equals(this.notes, funnelWidgetDefinition.notes)
        && Objects.equals(this.requests, funnelWidgetDefinition.requests)
        && Objects.equals(this.time, funnelWidgetDefinition.time)
        && Objects.equals(this.title, funnelWidgetDefinition.title)
        && Objects.equals(this.titleAlign, funnelWidgetDefinition.titleAlign)
        && Objects.equals(this.titleSize, funnelWidgetDefinition.titleSize)
        && Objects.equals(this.type, funnelWidgetDefinition.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        description, groupedDisplay, notes, requests, time, title, titleAlign, titleSize, type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FunnelWidgetDefinition {\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    groupedDisplay: ").append(toIndentedString(groupedDisplay)).append("\n");
    sb.append("    notes: ").append(toIndentedString(notes)).append("\n");
    sb.append("    requests: ").append(toIndentedString(requests)).append("\n");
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
