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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Wildcard Widget Definition Specification. */
@JsonPropertyOrder({
  WildcardWidgetDefinitionSpecification.JSON_PROPERTY_CONTENTS,
  WildcardWidgetDefinitionSpecification.JSON_PROPERTY_TYPE,
  WildcardWidgetDefinitionSpecification.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class WildcardWidgetDefinitionSpecification {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONTENTS = "contents";
  private Map<String, Object> contents = new HashMap<String, Object>();

  public static final String JSON_PROPERTY_TYPE = "type";
  private WildcardSpecificationType type;

  public static final String JSON_PROPERTY_VERSION = "version";
  private String version;

  public WildcardWidgetDefinitionSpecification() {}

  @JsonCreator
  public WildcardWidgetDefinitionSpecification(
      @JsonProperty(required = true, value = JSON_PROPERTY_CONTENTS) Map<String, Object> contents,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE) WildcardSpecificationType type) {
    this.contents = contents;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public WildcardWidgetDefinitionSpecification contents(Map<String, Object> contents) {
    this.contents = contents;
    return this;
  }

  public WildcardWidgetDefinitionSpecification putContentsItem(String key, Object contentsItem) {
    this.contents.put(key, contentsItem);
    return this;
  }

  /**
   * Vega or Vega-Lite specification JSON object.
   *
   * @return contents
   */
  @JsonProperty(JSON_PROPERTY_CONTENTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Map<String, Object> getContents() {
    return contents;
  }

  public void setContents(Map<String, Object> contents) {
    this.contents = contents;
  }

  public WildcardWidgetDefinitionSpecification type(WildcardSpecificationType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Specification format for a Wildcard widget (<code>vega</code> or <code>vega-lite</code>). -
   * <code>vega-lite</code> is concise and recommended for most visualizations. - <code>vega</code>
   * provides lower-level grammar control.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public WildcardSpecificationType getType() {
    return type;
  }

  public void setType(WildcardSpecificationType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  public WildcardWidgetDefinitionSpecification version(String version) {
    this.version = version;
    return this;
  }

  /**
   * Version.
   *
   * @return version
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VERSION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getVersion() {
    return version;
  }

  public void setVersion(String version) {
    this.version = version;
  }

  /** Return true if this WildcardWidgetDefinitionSpecification object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    WildcardWidgetDefinitionSpecification wildcardWidgetDefinitionSpecification =
        (WildcardWidgetDefinitionSpecification) o;
    return Objects.equals(this.contents, wildcardWidgetDefinitionSpecification.contents)
        && Objects.equals(this.type, wildcardWidgetDefinitionSpecification.type)
        && Objects.equals(this.version, wildcardWidgetDefinitionSpecification.version);
  }

  @Override
  public int hashCode() {
    return Objects.hash(contents, type, version);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class WildcardWidgetDefinitionSpecification {\n");
    sb.append("    contents: ").append(toIndentedString(contents)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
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
