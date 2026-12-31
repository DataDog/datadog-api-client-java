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

/** Geomap Backend Points Request Network Devices Geomap. */
@JsonPropertyOrder({
  GeomapBackendPointsRequestNetworkDevicesGeomap.JSON_PROPERTY_QUERY,
  GeomapBackendPointsRequestNetworkDevicesGeomap.JSON_PROPERTY_REQUEST_TYPE,
  GeomapBackendPointsRequestNetworkDevicesGeomap.JSON_PROPERTY_RESPONSE_FORMAT,
  GeomapBackendPointsRequestNetworkDevicesGeomap.JSON_PROPERTY_STYLE,
  GeomapBackendPointsRequestNetworkDevicesGeomap.JSON_PROPERTY_TEXT_FORMATS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class GeomapBackendPointsRequestNetworkDevicesGeomap {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_QUERY = "query";
  private GeomapBackendPointsRequestNetworkDevicesGeomapQuery query;

  public static final String JSON_PROPERTY_REQUEST_TYPE = "request_type";
  private GeomapBackendPointsRequestNetworkDevicesGeomapRequestType requestType;

  public static final String JSON_PROPERTY_RESPONSE_FORMAT = "response_format";
  private GeomapBackendPointsRequestNetworkDevicesGeomapResponseFormat responseFormat;

  public static final String JSON_PROPERTY_STYLE = "style";
  private GeomapRequestStyle style;

  public static final String JSON_PROPERTY_TEXT_FORMATS = "text_formats";
  private List<TextFormattingRule> textFormats = null;

  public GeomapBackendPointsRequestNetworkDevicesGeomap() {}

  @JsonCreator
  public GeomapBackendPointsRequestNetworkDevicesGeomap(
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY)
          GeomapBackendPointsRequestNetworkDevicesGeomapQuery query,
      @JsonProperty(required = true, value = JSON_PROPERTY_REQUEST_TYPE)
          GeomapBackendPointsRequestNetworkDevicesGeomapRequestType requestType,
      @JsonProperty(required = true, value = JSON_PROPERTY_RESPONSE_FORMAT)
          GeomapBackendPointsRequestNetworkDevicesGeomapResponseFormat responseFormat) {
    this.query = query;
    this.unparsed |= query.unparsed;
    this.requestType = requestType;
    this.unparsed |= !requestType.isValid();
    this.responseFormat = responseFormat;
    this.unparsed |= !responseFormat.isValid();
  }

  public GeomapBackendPointsRequestNetworkDevicesGeomap query(
      GeomapBackendPointsRequestNetworkDevicesGeomapQuery query) {
    this.query = query;
    this.unparsed |= query.unparsed;
    return this;
  }

  /**
   * Geomap Backend Points Request Network Devices Geomap Query.
   *
   * @return query
   */
  @JsonProperty(JSON_PROPERTY_QUERY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GeomapBackendPointsRequestNetworkDevicesGeomapQuery getQuery() {
    return query;
  }

  public void setQuery(GeomapBackendPointsRequestNetworkDevicesGeomapQuery query) {
    this.query = query;
    if (query != null) {
      this.unparsed |= query.unparsed;
    }
  }

  public GeomapBackendPointsRequestNetworkDevicesGeomap requestType(
      GeomapBackendPointsRequestNetworkDevicesGeomapRequestType requestType) {
    this.requestType = requestType;
    this.unparsed |= !requestType.isValid();
    return this;
  }

  /**
   * Request type discriminator.
   *
   * @return requestType
   */
  @JsonProperty(JSON_PROPERTY_REQUEST_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GeomapBackendPointsRequestNetworkDevicesGeomapRequestType getRequestType() {
    return requestType;
  }

  public void setRequestType(
      GeomapBackendPointsRequestNetworkDevicesGeomapRequestType requestType) {
    if (!requestType.isValid()) {
      this.unparsed = true;
    }
    this.requestType = requestType;
  }

  public GeomapBackendPointsRequestNetworkDevicesGeomap responseFormat(
      GeomapBackendPointsRequestNetworkDevicesGeomapResponseFormat responseFormat) {
    this.responseFormat = responseFormat;
    this.unparsed |= !responseFormat.isValid();
    return this;
  }

  /**
   * Response format for the request.
   *
   * @return responseFormat
   */
  @JsonProperty(JSON_PROPERTY_RESPONSE_FORMAT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public GeomapBackendPointsRequestNetworkDevicesGeomapResponseFormat getResponseFormat() {
    return responseFormat;
  }

  public void setResponseFormat(
      GeomapBackendPointsRequestNetworkDevicesGeomapResponseFormat responseFormat) {
    if (!responseFormat.isValid()) {
      this.unparsed = true;
    }
    this.responseFormat = responseFormat;
  }

  public GeomapBackendPointsRequestNetworkDevicesGeomap style(GeomapRequestStyle style) {
    this.style = style;
    this.unparsed |= style.unparsed;
    return this;
  }

  /**
   * Geomap Request Style.
   *
   * @return style
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STYLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public GeomapRequestStyle getStyle() {
    return style;
  }

  public void setStyle(GeomapRequestStyle style) {
    this.style = style;
    if (style != null) {
      this.unparsed |= style.unparsed;
    }
  }

  public GeomapBackendPointsRequestNetworkDevicesGeomap textFormats(
      List<TextFormattingRule> textFormats) {
    this.textFormats = textFormats;
    if (textFormats != null) {
      for (TextFormattingRule item : textFormats) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public GeomapBackendPointsRequestNetworkDevicesGeomap addTextFormatsItem(
      TextFormattingRule textFormatsItem) {
    if (this.textFormats == null) {
      this.textFormats = new ArrayList<>();
    }
    this.textFormats.add(textFormatsItem);
    this.unparsed |= textFormatsItem.unparsed;
    return this;
  }

  /**
   * Text formats.
   *
   * @return textFormats
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TEXT_FORMATS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<TextFormattingRule> getTextFormats() {
    return textFormats;
  }

  public void setTextFormats(List<TextFormattingRule> textFormats) {
    this.textFormats = textFormats;
    if (textFormats != null) {
      for (TextFormattingRule item : textFormats) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  /** Return true if this GeomapBackendPointsRequestNetworkDevicesGeomap object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GeomapBackendPointsRequestNetworkDevicesGeomap geomapBackendPointsRequestNetworkDevicesGeomap =
        (GeomapBackendPointsRequestNetworkDevicesGeomap) o;
    return Objects.equals(this.query, geomapBackendPointsRequestNetworkDevicesGeomap.query)
        && Objects.equals(
            this.requestType, geomapBackendPointsRequestNetworkDevicesGeomap.requestType)
        && Objects.equals(
            this.responseFormat, geomapBackendPointsRequestNetworkDevicesGeomap.responseFormat)
        && Objects.equals(this.style, geomapBackendPointsRequestNetworkDevicesGeomap.style)
        && Objects.equals(
            this.textFormats, geomapBackendPointsRequestNetworkDevicesGeomap.textFormats);
  }

  @Override
  public int hashCode() {
    return Objects.hash(query, requestType, responseFormat, style, textFormats);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GeomapBackendPointsRequestNetworkDevicesGeomap {\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
    sb.append("    requestType: ").append(toIndentedString(requestType)).append("\n");
    sb.append("    responseFormat: ").append(toIndentedString(responseFormat)).append("\n");
    sb.append("    style: ").append(toIndentedString(style)).append("\n");
    sb.append("    textFormats: ").append(toIndentedString(textFormats)).append("\n");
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
