/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Response document. */
@JsonPropertyOrder({
  ActionPlatformCatalogResponse.JSON_PROPERTY_DATA,
  ActionPlatformCatalogResponse.JSON_PROPERTY_INCLUDED,
  ActionPlatformCatalogResponse.JSON_PROPERTY_META
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ActionPlatformCatalogResponse {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DATA = "data";
  private List<ActionPlatformCatalogBundle> data = new ArrayList<>();

  public static final String JSON_PROPERTY_INCLUDED = "included";
  private List<Map<String, Object>> included = null;

  public static final String JSON_PROPERTY_META = "meta";
  private Map<String, Object> meta = null;

  public ActionPlatformCatalogResponse() {}

  @JsonCreator
  public ActionPlatformCatalogResponse(
      @JsonProperty(required = true, value = JSON_PROPERTY_DATA)
          List<ActionPlatformCatalogBundle> data) {
    this.data = data;
    for (ActionPlatformCatalogBundle item : data) {
      this.unparsed |= item.unparsed;
    }
  }

  public ActionPlatformCatalogResponse data(List<ActionPlatformCatalogBundle> data) {
    this.data = data;
    for (ActionPlatformCatalogBundle item : data) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public ActionPlatformCatalogResponse addDataItem(ActionPlatformCatalogBundle dataItem) {
    this.data.add(dataItem);
    this.unparsed |= dataItem.unparsed;
    return this;
  }

  /**
   * Returned resources.
   *
   * @return data
   */
  @JsonProperty(JSON_PROPERTY_DATA)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<ActionPlatformCatalogBundle> getData() {
    return data;
  }

  public void setData(List<ActionPlatformCatalogBundle> data) {
    this.data = data;
    if (data != null) {
      for (ActionPlatformCatalogBundle item : data) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ActionPlatformCatalogResponse included(List<Map<String, Object>> included) {
    this.included = included;
    return this;
  }

  public ActionPlatformCatalogResponse addIncludedItem(Map<String, Object> includedItem) {
    if (this.included == null) {
      this.included = new ArrayList<>();
    }
    this.included.add(includedItem);
    return this;
  }

  /**
   * Included related resources.
   *
   * @return included
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INCLUDED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<Map<String, Object>> getIncluded() {
    return included;
  }

  public void setIncluded(List<Map<String, Object>> included) {
    this.included = included;
  }

  public ActionPlatformCatalogResponse meta(Map<String, Object> meta) {
    this.meta = meta;
    return this;
  }

  public ActionPlatformCatalogResponse putMetaItem(String key, Object metaItem) {
    if (this.meta == null) {
      this.meta = new HashMap<>();
    }
    this.meta.put(key, metaItem);
    return this;
  }

  /**
   * Pagination and integration count metadata.
   *
   * @return meta
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_META)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, Object> getMeta() {
    return meta;
  }

  public void setMeta(Map<String, Object> meta) {
    this.meta = meta;
  }

  /**
   * A container for additional, undeclared properties. This is a holder for any undeclared
   * properties as specified with the 'additionalProperties' keyword in the OAS document.
   */
  private Map<String, Object> additionalProperties;

  /**
   * Set the additional (undeclared) property with the specified name and value. If the property
   * does not already exist, create it otherwise replace it.
   *
   * @param key The arbitrary key to set
   * @param value The associated value
   * @return ActionPlatformCatalogResponse
   */
  @JsonAnySetter
  public ActionPlatformCatalogResponse putAdditionalProperty(String key, Object value) {
    if (this.additionalProperties == null) {
      this.additionalProperties = new HashMap<String, Object>();
    }
    this.additionalProperties.put(key, value);
    return this;
  }

  /**
   * Return the additional (undeclared) property.
   *
   * @return The additional properties
   */
  @JsonAnyGetter
  public Map<String, Object> getAdditionalProperties() {
    return additionalProperties;
  }

  /**
   * Return the additional (undeclared) property with the specified name.
   *
   * @param key The arbitrary key to get
   * @return The specific additional property for the given key
   */
  public Object getAdditionalProperty(String key) {
    if (this.additionalProperties == null) {
      return null;
    }
    return this.additionalProperties.get(key);
  }

  /** Return true if this ActionPlatformCatalogResponse object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ActionPlatformCatalogResponse actionPlatformCatalogResponse = (ActionPlatformCatalogResponse) o;
    return Objects.equals(this.data, actionPlatformCatalogResponse.data)
        && Objects.equals(this.included, actionPlatformCatalogResponse.included)
        && Objects.equals(this.meta, actionPlatformCatalogResponse.meta)
        && Objects.equals(
            this.additionalProperties, actionPlatformCatalogResponse.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(data, included, meta, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ActionPlatformCatalogResponse {\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
    sb.append("    included: ").append(toIndentedString(included)).append("\n");
    sb.append("    meta: ").append(toIndentedString(meta)).append("\n");
    sb.append("    additionalProperties: ")
        .append(toIndentedString(additionalProperties))
        .append("\n");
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
