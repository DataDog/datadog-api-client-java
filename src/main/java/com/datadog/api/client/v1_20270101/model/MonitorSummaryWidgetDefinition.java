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
 * The monitor summary widget displays a summary view of all your Datadog monitors, or a subset
 * based on a query.
 */
@JsonPropertyOrder({
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_COLOR_PREFERENCE,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_COUNT,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_DESCRIPTION,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_DISPLAY_FORMAT,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_HIDE_ZERO_COUNTS,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_LAST_TRIGGERED_FORMAT,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_NOTES,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_QUERY,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_SHOW_INVESTIGATION,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_SHOW_LAST_TRIGGERED,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_SHOW_PRIORITY,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_SHOW_STATUS,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_SHOW_SUB_GROUPS,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_SORT,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_START,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_SUMMARY_TYPE,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_TITLE,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_TITLE_ALIGN,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_TITLE_SIZE,
  MonitorSummaryWidgetDefinition.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MonitorSummaryWidgetDefinition {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COLOR_PREFERENCE = "color_preference";
  private MonitorSummaryWidgetDefinitionColorPreference colorPreference;

  public static final String JSON_PROPERTY_COUNT = "count";
  private Double count;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_DISPLAY_FORMAT = "display_format";
  private MonitorSummaryWidgetDefinitionDisplayFormat displayFormat;

  public static final String JSON_PROPERTY_HIDE_ZERO_COUNTS = "hide_zero_counts";
  private Boolean hideZeroCounts;

  public static final String JSON_PROPERTY_LAST_TRIGGERED_FORMAT = "last_triggered_format";
  private MonitorSummaryWidgetDefinitionLastTriggeredFormat lastTriggeredFormat;

  public static final String JSON_PROPERTY_NOTES = "notes";
  private String notes;

  public static final String JSON_PROPERTY_QUERY = "query";
  private String query;

  public static final String JSON_PROPERTY_SHOW_INVESTIGATION = "show_investigation";
  private Boolean showInvestigation;

  public static final String JSON_PROPERTY_SHOW_LAST_TRIGGERED = "show_last_triggered";
  private Boolean showLastTriggered;

  public static final String JSON_PROPERTY_SHOW_PRIORITY = "show_priority";
  private Boolean showPriority;

  public static final String JSON_PROPERTY_SHOW_STATUS = "show_status";
  private Boolean showStatus;

  public static final String JSON_PROPERTY_SHOW_SUB_GROUPS = "show_sub_groups";
  private Boolean showSubGroups;

  public static final String JSON_PROPERTY_SORT = "sort";
  private String sort;

  public static final String JSON_PROPERTY_START = "start";
  private Double start;

  public static final String JSON_PROPERTY_SUMMARY_TYPE = "summary_type";
  private MonitorSummaryWidgetDefinitionSummaryType summaryType;

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public static final String JSON_PROPERTY_TITLE_ALIGN = "title_align";
  private WidgetTextAlign titleAlign;

  public static final String JSON_PROPERTY_TITLE_SIZE = "title_size";
  private String titleSize;

  public static final String JSON_PROPERTY_TYPE = "type";
  private MonitorSummaryWidgetDefinitionType type;

  public MonitorSummaryWidgetDefinition() {}

  @JsonCreator
  public MonitorSummaryWidgetDefinition(
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY) String query,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          MonitorSummaryWidgetDefinitionType type) {
    this.query = query;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public MonitorSummaryWidgetDefinition colorPreference(
      MonitorSummaryWidgetDefinitionColorPreference colorPreference) {
    this.colorPreference = colorPreference;
    this.unparsed |= !colorPreference.isValid();
    return this;
  }

  /**
   * Monitor Summary Widget Definition Color Preference.
   *
   * @return colorPreference
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COLOR_PREFERENCE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public MonitorSummaryWidgetDefinitionColorPreference getColorPreference() {
    return colorPreference;
  }

  public void setColorPreference(MonitorSummaryWidgetDefinitionColorPreference colorPreference) {
    if (!colorPreference.isValid()) {
      this.unparsed = true;
    }
    this.colorPreference = colorPreference;
  }

  public MonitorSummaryWidgetDefinition count(Double count) {
    this.count = count;
    return this;
  }

  /**
   * Count.
   *
   * @return count
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COUNT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getCount() {
    return count;
  }

  public void setCount(Double count) {
    this.count = count;
  }

  public MonitorSummaryWidgetDefinition description(String description) {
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

  public MonitorSummaryWidgetDefinition displayFormat(
      MonitorSummaryWidgetDefinitionDisplayFormat displayFormat) {
    this.displayFormat = displayFormat;
    this.unparsed |= !displayFormat.isValid();
    return this;
  }

  /**
   * Monitor Summary Widget Definition Display Format.
   *
   * @return displayFormat
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DISPLAY_FORMAT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public MonitorSummaryWidgetDefinitionDisplayFormat getDisplayFormat() {
    return displayFormat;
  }

  public void setDisplayFormat(MonitorSummaryWidgetDefinitionDisplayFormat displayFormat) {
    if (!displayFormat.isValid()) {
      this.unparsed = true;
    }
    this.displayFormat = displayFormat;
  }

  public MonitorSummaryWidgetDefinition hideZeroCounts(Boolean hideZeroCounts) {
    this.hideZeroCounts = hideZeroCounts;
    return this;
  }

  /**
   * Hide zero counts.
   *
   * @return hideZeroCounts
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_HIDE_ZERO_COUNTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getHideZeroCounts() {
    return hideZeroCounts;
  }

  public void setHideZeroCounts(Boolean hideZeroCounts) {
    this.hideZeroCounts = hideZeroCounts;
  }

  public MonitorSummaryWidgetDefinition lastTriggeredFormat(
      MonitorSummaryWidgetDefinitionLastTriggeredFormat lastTriggeredFormat) {
    this.lastTriggeredFormat = lastTriggeredFormat;
    this.unparsed |= !lastTriggeredFormat.isValid();
    return this;
  }

  /**
   * Monitor Summary Widget Definition Last Triggered Format.
   *
   * @return lastTriggeredFormat
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LAST_TRIGGERED_FORMAT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public MonitorSummaryWidgetDefinitionLastTriggeredFormat getLastTriggeredFormat() {
    return lastTriggeredFormat;
  }

  public void setLastTriggeredFormat(
      MonitorSummaryWidgetDefinitionLastTriggeredFormat lastTriggeredFormat) {
    if (!lastTriggeredFormat.isValid()) {
      this.unparsed = true;
    }
    this.lastTriggeredFormat = lastTriggeredFormat;
  }

  public MonitorSummaryWidgetDefinition notes(String notes) {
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

  public MonitorSummaryWidgetDefinition query(String query) {
    this.query = query;
    return this;
  }

  /**
   * Query.
   *
   * @return query
   */
  @JsonProperty(JSON_PROPERTY_QUERY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getQuery() {
    return query;
  }

  public void setQuery(String query) {
    this.query = query;
  }

  public MonitorSummaryWidgetDefinition showInvestigation(Boolean showInvestigation) {
    this.showInvestigation = showInvestigation;
    return this;
  }

  /**
   * Show investigation.
   *
   * @return showInvestigation
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SHOW_INVESTIGATION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getShowInvestigation() {
    return showInvestigation;
  }

  public void setShowInvestigation(Boolean showInvestigation) {
    this.showInvestigation = showInvestigation;
  }

  public MonitorSummaryWidgetDefinition showLastTriggered(Boolean showLastTriggered) {
    this.showLastTriggered = showLastTriggered;
    return this;
  }

  /**
   * Show last triggered.
   *
   * @return showLastTriggered
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SHOW_LAST_TRIGGERED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getShowLastTriggered() {
    return showLastTriggered;
  }

  public void setShowLastTriggered(Boolean showLastTriggered) {
    this.showLastTriggered = showLastTriggered;
  }

  public MonitorSummaryWidgetDefinition showPriority(Boolean showPriority) {
    this.showPriority = showPriority;
    return this;
  }

  /**
   * Show priority.
   *
   * @return showPriority
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SHOW_PRIORITY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getShowPriority() {
    return showPriority;
  }

  public void setShowPriority(Boolean showPriority) {
    this.showPriority = showPriority;
  }

  public MonitorSummaryWidgetDefinition showStatus(Boolean showStatus) {
    this.showStatus = showStatus;
    return this;
  }

  /**
   * Show status.
   *
   * @return showStatus
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SHOW_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getShowStatus() {
    return showStatus;
  }

  public void setShowStatus(Boolean showStatus) {
    this.showStatus = showStatus;
  }

  public MonitorSummaryWidgetDefinition showSubGroups(Boolean showSubGroups) {
    this.showSubGroups = showSubGroups;
    return this;
  }

  /**
   * Show sub groups.
   *
   * @return showSubGroups
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SHOW_SUB_GROUPS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getShowSubGroups() {
    return showSubGroups;
  }

  public void setShowSubGroups(Boolean showSubGroups) {
    this.showSubGroups = showSubGroups;
  }

  public MonitorSummaryWidgetDefinition sort(String sort) {
    this.sort = sort;
    return this;
  }

  /**
   * Sorting configuration for the results.
   *
   * @return sort
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SORT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSort() {
    return sort;
  }

  public void setSort(String sort) {
    this.sort = sort;
  }

  public MonitorSummaryWidgetDefinition start(Double start) {
    this.start = start;
    return this;
  }

  /**
   * The start of the list. Typically 0.
   *
   * @return start
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_START)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getStart() {
    return start;
  }

  public void setStart(Double start) {
    this.start = start;
  }

  public MonitorSummaryWidgetDefinition summaryType(
      MonitorSummaryWidgetDefinitionSummaryType summaryType) {
    this.summaryType = summaryType;
    this.unparsed |= !summaryType.isValid();
    return this;
  }

  /**
   * Monitor Summary Widget Definition Summary Type.
   *
   * @return summaryType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SUMMARY_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public MonitorSummaryWidgetDefinitionSummaryType getSummaryType() {
    return summaryType;
  }

  public void setSummaryType(MonitorSummaryWidgetDefinitionSummaryType summaryType) {
    if (!summaryType.isValid()) {
      this.unparsed = true;
    }
    this.summaryType = summaryType;
  }

  public MonitorSummaryWidgetDefinition title(String title) {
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

  public MonitorSummaryWidgetDefinition titleAlign(WidgetTextAlign titleAlign) {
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

  public MonitorSummaryWidgetDefinition titleSize(String titleSize) {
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

  public MonitorSummaryWidgetDefinition type(MonitorSummaryWidgetDefinitionType type) {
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
  public MonitorSummaryWidgetDefinitionType getType() {
    return type;
  }

  public void setType(MonitorSummaryWidgetDefinitionType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  /** Return true if this MonitorSummaryWidgetDefinition object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MonitorSummaryWidgetDefinition monitorSummaryWidgetDefinition =
        (MonitorSummaryWidgetDefinition) o;
    return Objects.equals(this.colorPreference, monitorSummaryWidgetDefinition.colorPreference)
        && Objects.equals(this.count, monitorSummaryWidgetDefinition.count)
        && Objects.equals(this.description, monitorSummaryWidgetDefinition.description)
        && Objects.equals(this.displayFormat, monitorSummaryWidgetDefinition.displayFormat)
        && Objects.equals(this.hideZeroCounts, monitorSummaryWidgetDefinition.hideZeroCounts)
        && Objects.equals(
            this.lastTriggeredFormat, monitorSummaryWidgetDefinition.lastTriggeredFormat)
        && Objects.equals(this.notes, monitorSummaryWidgetDefinition.notes)
        && Objects.equals(this.query, monitorSummaryWidgetDefinition.query)
        && Objects.equals(this.showInvestigation, monitorSummaryWidgetDefinition.showInvestigation)
        && Objects.equals(this.showLastTriggered, monitorSummaryWidgetDefinition.showLastTriggered)
        && Objects.equals(this.showPriority, monitorSummaryWidgetDefinition.showPriority)
        && Objects.equals(this.showStatus, monitorSummaryWidgetDefinition.showStatus)
        && Objects.equals(this.showSubGroups, monitorSummaryWidgetDefinition.showSubGroups)
        && Objects.equals(this.sort, monitorSummaryWidgetDefinition.sort)
        && Objects.equals(this.start, monitorSummaryWidgetDefinition.start)
        && Objects.equals(this.summaryType, monitorSummaryWidgetDefinition.summaryType)
        && Objects.equals(this.title, monitorSummaryWidgetDefinition.title)
        && Objects.equals(this.titleAlign, monitorSummaryWidgetDefinition.titleAlign)
        && Objects.equals(this.titleSize, monitorSummaryWidgetDefinition.titleSize)
        && Objects.equals(this.type, monitorSummaryWidgetDefinition.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        colorPreference,
        count,
        description,
        displayFormat,
        hideZeroCounts,
        lastTriggeredFormat,
        notes,
        query,
        showInvestigation,
        showLastTriggered,
        showPriority,
        showStatus,
        showSubGroups,
        sort,
        start,
        summaryType,
        title,
        titleAlign,
        titleSize,
        type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MonitorSummaryWidgetDefinition {\n");
    sb.append("    colorPreference: ").append(toIndentedString(colorPreference)).append("\n");
    sb.append("    count: ").append(toIndentedString(count)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    displayFormat: ").append(toIndentedString(displayFormat)).append("\n");
    sb.append("    hideZeroCounts: ").append(toIndentedString(hideZeroCounts)).append("\n");
    sb.append("    lastTriggeredFormat: ")
        .append(toIndentedString(lastTriggeredFormat))
        .append("\n");
    sb.append("    notes: ").append(toIndentedString(notes)).append("\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
    sb.append("    showInvestigation: ").append(toIndentedString(showInvestigation)).append("\n");
    sb.append("    showLastTriggered: ").append(toIndentedString(showLastTriggered)).append("\n");
    sb.append("    showPriority: ").append(toIndentedString(showPriority)).append("\n");
    sb.append("    showStatus: ").append(toIndentedString(showStatus)).append("\n");
    sb.append("    showSubGroups: ").append(toIndentedString(showSubGroups)).append("\n");
    sb.append("    sort: ").append(toIndentedString(sort)).append("\n");
    sb.append("    start: ").append(toIndentedString(start)).append("\n");
    sb.append("    summaryType: ").append(toIndentedString(summaryType)).append("\n");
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
