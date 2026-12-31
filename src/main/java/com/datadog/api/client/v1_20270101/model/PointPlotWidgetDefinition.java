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

/** The point plot displays individual data points over time. */
@JsonPropertyOrder({
  PointPlotWidgetDefinition.JSON_PROPERTY_DESCRIPTION,
  PointPlotWidgetDefinition.JSON_PROPERTY_LEGEND,
  PointPlotWidgetDefinition.JSON_PROPERTY_MARKERS,
  PointPlotWidgetDefinition.JSON_PROPERTY_NOTES,
  PointPlotWidgetDefinition.JSON_PROPERTY_REQUESTS,
  PointPlotWidgetDefinition.JSON_PROPERTY_TIME,
  PointPlotWidgetDefinition.JSON_PROPERTY_TITLE,
  PointPlotWidgetDefinition.JSON_PROPERTY_TITLE_ALIGN,
  PointPlotWidgetDefinition.JSON_PROPERTY_TITLE_SIZE,
  PointPlotWidgetDefinition.JSON_PROPERTY_TYPE,
  PointPlotWidgetDefinition.JSON_PROPERTY_YAXIS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class PointPlotWidgetDefinition {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_LEGEND = "legend";
  private ScatterPlotLegendType legend;

  public static final String JSON_PROPERTY_MARKERS = "markers";
  private List<Marker> markers = null;

  public static final String JSON_PROPERTY_NOTES = "notes";
  private String notes;

  public static final String JSON_PROPERTY_REQUESTS = "requests";
  private List<PointPlotDataProjectionRequest> requests = new ArrayList<>();

  public static final String JSON_PROPERTY_TIME = "time";
  private WidgetTime time;

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public static final String JSON_PROPERTY_TITLE_ALIGN = "title_align";
  private WidgetTextAlign titleAlign;

  public static final String JSON_PROPERTY_TITLE_SIZE = "title_size";
  private String titleSize;

  public static final String JSON_PROPERTY_TYPE = "type";
  private PointPlotWidgetDefinitionType type;

  public static final String JSON_PROPERTY_YAXIS = "yaxis";
  private Axis yaxis;

  public PointPlotWidgetDefinition() {}

  @JsonCreator
  public PointPlotWidgetDefinition(
      @JsonProperty(required = true, value = JSON_PROPERTY_REQUESTS)
          List<PointPlotDataProjectionRequest> requests,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          PointPlotWidgetDefinitionType type) {
    this.requests = requests;
    for (PointPlotDataProjectionRequest item : requests) {
      this.unparsed |= item.unparsed;
    }
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public PointPlotWidgetDefinition description(String description) {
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

  public PointPlotWidgetDefinition legend(ScatterPlotLegendType legend) {
    this.legend = legend;
    this.unparsed |= legend.unparsed;
    return this;
  }

  /**
   * Scatter Plot Legend Type.
   *
   * @return legend
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LEGEND)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ScatterPlotLegendType getLegend() {
    return legend;
  }

  public void setLegend(ScatterPlotLegendType legend) {
    this.legend = legend;
    if (legend != null) {
      this.unparsed |= legend.unparsed;
    }
  }

  public PointPlotWidgetDefinition markers(List<Marker> markers) {
    this.markers = markers;
    if (markers != null) {
      for (Marker item : markers) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public PointPlotWidgetDefinition addMarkersItem(Marker markersItem) {
    if (this.markers == null) {
      this.markers = new ArrayList<>();
    }
    this.markers.add(markersItem);
    this.unparsed |= markersItem.unparsed;
    return this;
  }

  /**
   * List of markers.
   *
   * @return markers
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MARKERS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<Marker> getMarkers() {
    return markers;
  }

  public void setMarkers(List<Marker> markers) {
    this.markers = markers;
    if (markers != null) {
      for (Marker item : markers) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public PointPlotWidgetDefinition notes(String notes) {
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

  public PointPlotWidgetDefinition requests(List<PointPlotDataProjectionRequest> requests) {
    this.requests = requests;
    for (PointPlotDataProjectionRequest item : requests) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public PointPlotWidgetDefinition addRequestsItem(PointPlotDataProjectionRequest requestsItem) {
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
  public List<PointPlotDataProjectionRequest> getRequests() {
    return requests;
  }

  public void setRequests(List<PointPlotDataProjectionRequest> requests) {
    this.requests = requests;
    if (requests != null) {
      for (PointPlotDataProjectionRequest item : requests) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public PointPlotWidgetDefinition time(WidgetTime time) {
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

  public PointPlotWidgetDefinition title(String title) {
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

  public PointPlotWidgetDefinition titleAlign(WidgetTextAlign titleAlign) {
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

  public PointPlotWidgetDefinition titleSize(String titleSize) {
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

  public PointPlotWidgetDefinition type(PointPlotWidgetDefinitionType type) {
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
  public PointPlotWidgetDefinitionType getType() {
    return type;
  }

  public void setType(PointPlotWidgetDefinitionType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  public PointPlotWidgetDefinition yaxis(Axis yaxis) {
    this.yaxis = yaxis;
    this.unparsed |= yaxis.unparsed;
    return this;
  }

  /**
   * Axis.
   *
   * @return yaxis
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_YAXIS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Axis getYaxis() {
    return yaxis;
  }

  public void setYaxis(Axis yaxis) {
    this.yaxis = yaxis;
    if (yaxis != null) {
      this.unparsed |= yaxis.unparsed;
    }
  }

  /** Return true if this PointPlotWidgetDefinition object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PointPlotWidgetDefinition pointPlotWidgetDefinition = (PointPlotWidgetDefinition) o;
    return Objects.equals(this.description, pointPlotWidgetDefinition.description)
        && Objects.equals(this.legend, pointPlotWidgetDefinition.legend)
        && Objects.equals(this.markers, pointPlotWidgetDefinition.markers)
        && Objects.equals(this.notes, pointPlotWidgetDefinition.notes)
        && Objects.equals(this.requests, pointPlotWidgetDefinition.requests)
        && Objects.equals(this.time, pointPlotWidgetDefinition.time)
        && Objects.equals(this.title, pointPlotWidgetDefinition.title)
        && Objects.equals(this.titleAlign, pointPlotWidgetDefinition.titleAlign)
        && Objects.equals(this.titleSize, pointPlotWidgetDefinition.titleSize)
        && Objects.equals(this.type, pointPlotWidgetDefinition.type)
        && Objects.equals(this.yaxis, pointPlotWidgetDefinition.yaxis);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        description,
        legend,
        markers,
        notes,
        requests,
        time,
        title,
        titleAlign,
        titleSize,
        type,
        yaxis);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PointPlotWidgetDefinition {\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    legend: ").append(toIndentedString(legend)).append("\n");
    sb.append("    markers: ").append(toIndentedString(markers)).append("\n");
    sb.append("    notes: ").append(toIndentedString(notes)).append("\n");
    sb.append("    requests: ").append(toIndentedString(requests)).append("\n");
    sb.append("    time: ").append(toIndentedString(time)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    titleAlign: ").append(toIndentedString(titleAlign)).append("\n");
    sb.append("    titleSize: ").append(toIndentedString(titleSize)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    yaxis: ").append(toIndentedString(yaxis)).append("\n");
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
