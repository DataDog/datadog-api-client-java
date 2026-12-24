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

/** This visualization displays a series of values by country on a world map. */
@JsonPropertyOrder({
  GeomapWidgetDefinition.JSON_PROPERTY_CUSTOM_LINKS,
  GeomapWidgetDefinition.JSON_PROPERTY_DESCRIPTION,
  GeomapWidgetDefinition.JSON_PROPERTY_NOTES,
  GeomapWidgetDefinition.JSON_PROPERTY_REQUESTS,
  GeomapWidgetDefinition.JSON_PROPERTY_STYLE,
  GeomapWidgetDefinition.JSON_PROPERTY_TIME,
  GeomapWidgetDefinition.JSON_PROPERTY_TITLE,
  GeomapWidgetDefinition.JSON_PROPERTY_TITLE_ALIGN,
  GeomapWidgetDefinition.JSON_PROPERTY_TITLE_SIZE,
  GeomapWidgetDefinition.JSON_PROPERTY_TYPE,
  GeomapWidgetDefinition.JSON_PROPERTY_VIEW
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GeomapWidgetDefinition {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CUSTOM_LINKS = "custom_links";
  private List<WidgetCustomLink> customLinks = null;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_NOTES = "notes";
  private String notes;

  public static final String JSON_PROPERTY_REQUESTS = "requests";
  private List<GeomapBackendRequest> requests = new ArrayList<>();

  public static final String JSON_PROPERTY_STYLE = "style";
  private GeomapStyle style;

  public static final String JSON_PROPERTY_TIME = "time";
  private WidgetTime time;

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public static final String JSON_PROPERTY_TITLE_ALIGN = "title_align";
  private WidgetTextAlign titleAlign;

  public static final String JSON_PROPERTY_TITLE_SIZE = "title_size";
  private String titleSize;

  public static final String JSON_PROPERTY_TYPE = "type";
  private GeomapWidgetDefinitionType type;

  public static final String JSON_PROPERTY_VIEW = "view";
  private GeomapView view;

  public GeomapWidgetDefinition() {}

  @JsonCreator
  public GeomapWidgetDefinition(
      @JsonProperty(required = true, value = JSON_PROPERTY_REQUESTS)
          List<GeomapBackendRequest> requests,
      @JsonProperty(required = true, value = JSON_PROPERTY_STYLE) GeomapStyle style,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE) GeomapWidgetDefinitionType type,
      @JsonProperty(required = true, value = JSON_PROPERTY_VIEW) GeomapView view) {
    this.requests = requests;
    for (GeomapBackendRequest item : requests) {
      this.unparsed |= item.unparsed;
    }
    this.style = style;
    this.unparsed |= style.unparsed;
    this.type = type;
    this.unparsed |= !type.isValid();
    this.view = view;
    this.unparsed |= view.unparsed;
  }

  public GeomapWidgetDefinition customLinks(List<WidgetCustomLink> customLinks) {
    this.customLinks = customLinks;
    if (customLinks != null) {
      for (WidgetCustomLink item : customLinks) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public GeomapWidgetDefinition addCustomLinksItem(WidgetCustomLink customLinksItem) {
    if (this.customLinks == null) {
      this.customLinks = new ArrayList<>();
    }
    this.customLinks.add(customLinksItem);
    this.unparsed |= customLinksItem.unparsed;
    return this;
  }

  /**
   * List of custom links.
   *
   * @return customLinks
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CUSTOM_LINKS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<WidgetCustomLink> getCustomLinks() {
    return customLinks;
  }

  public void setCustomLinks(List<WidgetCustomLink> customLinks) {
    this.customLinks = customLinks;
    if (customLinks != null) {
      for (WidgetCustomLink item : customLinks) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public GeomapWidgetDefinition description(String description) {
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

  public GeomapWidgetDefinition notes(String notes) {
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

  public GeomapWidgetDefinition requests(List<GeomapBackendRequest> requests) {
    this.requests = requests;
    for (GeomapBackendRequest item : requests) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public GeomapWidgetDefinition addRequestsItem(GeomapBackendRequest requestsItem) {
    this.requests.add(requestsItem);
    this.unparsed |= requestsItem.unparsed;
    return this;
  }

  /**
   * Array of request objects to display in the widget. May include an optional request for the
   * region layer and/or an optional request for the points layer. Region layer requests must
   * contain a <code>group-by</code> tag whose value is a country ISO code.
   *
   * @return requests
   */
  @JsonProperty(JSON_PROPERTY_REQUESTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<GeomapBackendRequest> getRequests() {
    return requests;
  }

  public void setRequests(List<GeomapBackendRequest> requests) {
    this.requests = requests;
    if (requests != null) {
      for (GeomapBackendRequest item : requests) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public GeomapWidgetDefinition style(GeomapStyle style) {
    this.style = style;
    this.unparsed |= style.unparsed;
    return this;
  }

  /**
   * Geomap Style.
   *
   * @return style
   */
  @JsonProperty(JSON_PROPERTY_STYLE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GeomapStyle getStyle() {
    return style;
  }

  public void setStyle(GeomapStyle style) {
    this.style = style;
    if (style != null) {
      this.unparsed |= style.unparsed;
    }
  }

  public GeomapWidgetDefinition time(WidgetTime time) {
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

  public GeomapWidgetDefinition title(String title) {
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

  public GeomapWidgetDefinition titleAlign(WidgetTextAlign titleAlign) {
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

  public GeomapWidgetDefinition titleSize(String titleSize) {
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

  public GeomapWidgetDefinition type(GeomapWidgetDefinitionType type) {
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
  public GeomapWidgetDefinitionType getType() {
    return type;
  }

  public void setType(GeomapWidgetDefinitionType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  public GeomapWidgetDefinition view(GeomapView view) {
    this.view = view;
    this.unparsed |= view.unparsed;
    return this;
  }

  /**
   * Geomap View.
   *
   * @return view
   */
  @JsonProperty(JSON_PROPERTY_VIEW)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GeomapView getView() {
    return view;
  }

  public void setView(GeomapView view) {
    this.view = view;
    if (view != null) {
      this.unparsed |= view.unparsed;
    }
  }

  /** Return true if this GeomapWidgetDefinition object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GeomapWidgetDefinition geomapWidgetDefinition = (GeomapWidgetDefinition) o;
    return Objects.equals(this.customLinks, geomapWidgetDefinition.customLinks)
        && Objects.equals(this.description, geomapWidgetDefinition.description)
        && Objects.equals(this.notes, geomapWidgetDefinition.notes)
        && Objects.equals(this.requests, geomapWidgetDefinition.requests)
        && Objects.equals(this.style, geomapWidgetDefinition.style)
        && Objects.equals(this.time, geomapWidgetDefinition.time)
        && Objects.equals(this.title, geomapWidgetDefinition.title)
        && Objects.equals(this.titleAlign, geomapWidgetDefinition.titleAlign)
        && Objects.equals(this.titleSize, geomapWidgetDefinition.titleSize)
        && Objects.equals(this.type, geomapWidgetDefinition.type)
        && Objects.equals(this.view, geomapWidgetDefinition.view);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        customLinks,
        description,
        notes,
        requests,
        style,
        time,
        title,
        titleAlign,
        titleSize,
        type,
        view);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GeomapWidgetDefinition {\n");
    sb.append("    customLinks: ").append(toIndentedString(customLinks)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    notes: ").append(toIndentedString(notes)).append("\n");
    sb.append("    requests: ").append(toIndentedString(requests)).append("\n");
    sb.append("    style: ").append(toIndentedString(style)).append("\n");
    sb.append("    time: ").append(toIndentedString(time)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    titleAlign: ").append(toIndentedString(titleAlign)).append("\n");
    sb.append("    titleSize: ").append(toIndentedString(titleSize)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    view: ").append(toIndentedString(view)).append("\n");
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
