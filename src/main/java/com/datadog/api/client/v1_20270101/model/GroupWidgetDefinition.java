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
 * The group widget allows you to keep similar graphs together on your dashboard. Each group has a
 * custom header, can hold one to many graphs, and is collapsible.
 */
@JsonPropertyOrder({
  GroupWidgetDefinition.JSON_PROPERTY_BACKGROUND_COLOR,
  GroupWidgetDefinition.JSON_PROPERTY_BANNER_IMG,
  GroupWidgetDefinition.JSON_PROPERTY_DEFAULT_STATE,
  GroupWidgetDefinition.JSON_PROPERTY_DESCRIPTION,
  GroupWidgetDefinition.JSON_PROPERTY_LAYOUT_TYPE,
  GroupWidgetDefinition.JSON_PROPERTY_SHOW_TITLE,
  GroupWidgetDefinition.JSON_PROPERTY_TITLE,
  GroupWidgetDefinition.JSON_PROPERTY_TYPE,
  GroupWidgetDefinition.JSON_PROPERTY_WIDGETS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GroupWidgetDefinition {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_BACKGROUND_COLOR = "background_color";
  private String backgroundColor;

  public static final String JSON_PROPERTY_BANNER_IMG = "banner_img";
  private String bannerImg;

  public static final String JSON_PROPERTY_DEFAULT_STATE = "default_state";
  private GroupWidgetDefinitionDefaultState defaultState;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_LAYOUT_TYPE = "layout_type";
  private LayoutType layoutType;

  public static final String JSON_PROPERTY_SHOW_TITLE = "show_title";
  private Boolean showTitle;

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public static final String JSON_PROPERTY_TYPE = "type";
  private GroupWidgetDefinitionType type;

  public static final String JSON_PROPERTY_WIDGETS = "widgets";
  private List<DashboardBackendWidget> widgets = new ArrayList<>();

  public GroupWidgetDefinition() {}

  @JsonCreator
  public GroupWidgetDefinition(
      @JsonProperty(required = true, value = JSON_PROPERTY_LAYOUT_TYPE) LayoutType layoutType,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE) GroupWidgetDefinitionType type,
      @JsonProperty(required = true, value = JSON_PROPERTY_WIDGETS)
          List<DashboardBackendWidget> widgets) {
    this.layoutType = layoutType;
    this.unparsed |= !layoutType.isValid();
    this.type = type;
    this.unparsed |= !type.isValid();
    this.widgets = widgets;
    for (DashboardBackendWidget item : widgets) {
      this.unparsed |= item.unparsed;
    }
  }

  public GroupWidgetDefinition backgroundColor(String backgroundColor) {
    this.backgroundColor = backgroundColor;
    return this;
  }

  /**
   * Background color.
   *
   * @return backgroundColor
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_BACKGROUND_COLOR)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getBackgroundColor() {
    return backgroundColor;
  }

  public void setBackgroundColor(String backgroundColor) {
    this.backgroundColor = backgroundColor;
  }

  public GroupWidgetDefinition bannerImg(String bannerImg) {
    this.bannerImg = bannerImg;
    return this;
  }

  /**
   * Banner img.
   *
   * @return bannerImg
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_BANNER_IMG)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getBannerImg() {
    return bannerImg;
  }

  public void setBannerImg(String bannerImg) {
    this.bannerImg = bannerImg;
  }

  public GroupWidgetDefinition defaultState(GroupWidgetDefinitionDefaultState defaultState) {
    this.defaultState = defaultState;
    this.unparsed |= !defaultState.isValid();
    return this;
  }

  /**
   * Group Widget Definition Default State.
   *
   * @return defaultState
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DEFAULT_STATE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GroupWidgetDefinitionDefaultState getDefaultState() {
    return defaultState;
  }

  public void setDefaultState(GroupWidgetDefinitionDefaultState defaultState) {
    if (!defaultState.isValid()) {
      this.unparsed = true;
    }
    this.defaultState = defaultState;
  }

  public GroupWidgetDefinition description(String description) {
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

  public GroupWidgetDefinition layoutType(LayoutType layoutType) {
    this.layoutType = layoutType;
    this.unparsed |= !layoutType.isValid();
    return this;
  }

  /**
   * Layout Type.
   *
   * @return layoutType
   */
  @JsonProperty(JSON_PROPERTY_LAYOUT_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public LayoutType getLayoutType() {
    return layoutType;
  }

  public void setLayoutType(LayoutType layoutType) {
    if (!layoutType.isValid()) {
      this.unparsed = true;
    }
    this.layoutType = layoutType;
  }

  public GroupWidgetDefinition showTitle(Boolean showTitle) {
    this.showTitle = showTitle;
    return this;
  }

  /**
   * Whether to display the title.
   *
   * @return showTitle
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SHOW_TITLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getShowTitle() {
    return showTitle;
  }

  public void setShowTitle(Boolean showTitle) {
    this.showTitle = showTitle;
  }

  public GroupWidgetDefinition title(String title) {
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

  public GroupWidgetDefinition type(GroupWidgetDefinitionType type) {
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
  public GroupWidgetDefinitionType getType() {
    return type;
  }

  public void setType(GroupWidgetDefinitionType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  public GroupWidgetDefinition widgets(List<DashboardBackendWidget> widgets) {
    this.widgets = widgets;
    for (DashboardBackendWidget item : widgets) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public GroupWidgetDefinition addWidgetsItem(DashboardBackendWidget widgetsItem) {
    this.widgets.add(widgetsItem);
    this.unparsed |= widgetsItem.unparsed;
    return this;
  }

  /**
   * List of widgets to display in the group.
   *
   * @return widgets
   */
  @JsonProperty(JSON_PROPERTY_WIDGETS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<DashboardBackendWidget> getWidgets() {
    return widgets;
  }

  public void setWidgets(List<DashboardBackendWidget> widgets) {
    this.widgets = widgets;
    if (widgets != null) {
      for (DashboardBackendWidget item : widgets) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  /** Return true if this GroupWidgetDefinition object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GroupWidgetDefinition groupWidgetDefinition = (GroupWidgetDefinition) o;
    return Objects.equals(this.backgroundColor, groupWidgetDefinition.backgroundColor)
        && Objects.equals(this.bannerImg, groupWidgetDefinition.bannerImg)
        && Objects.equals(this.defaultState, groupWidgetDefinition.defaultState)
        && Objects.equals(this.description, groupWidgetDefinition.description)
        && Objects.equals(this.layoutType, groupWidgetDefinition.layoutType)
        && Objects.equals(this.showTitle, groupWidgetDefinition.showTitle)
        && Objects.equals(this.title, groupWidgetDefinition.title)
        && Objects.equals(this.type, groupWidgetDefinition.type)
        && Objects.equals(this.widgets, groupWidgetDefinition.widgets);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        backgroundColor,
        bannerImg,
        defaultState,
        description,
        layoutType,
        showTitle,
        title,
        type,
        widgets);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GroupWidgetDefinition {\n");
    sb.append("    backgroundColor: ").append(toIndentedString(backgroundColor)).append("\n");
    sb.append("    bannerImg: ").append(toIndentedString(bannerImg)).append("\n");
    sb.append("    defaultState: ").append(toIndentedString(defaultState)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    layoutType: ").append(toIndentedString(layoutType)).append("\n");
    sb.append("    showTitle: ").append(toIndentedString(showTitle)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    widgets: ").append(toIndentedString(widgets)).append("\n");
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
