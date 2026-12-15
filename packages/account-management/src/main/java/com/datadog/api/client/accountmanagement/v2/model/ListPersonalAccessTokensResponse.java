/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.accountmanagement.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Response for a list of access tokens. Includes both personal and service access tokens. */
@JsonPropertyOrder({
  ListPersonalAccessTokensResponse.JSON_PROPERTY_DATA,
  ListPersonalAccessTokensResponse.JSON_PROPERTY_INCLUDED,
  ListPersonalAccessTokensResponse.JSON_PROPERTY_META
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ListPersonalAccessTokensResponse {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DATA = "data";
  private List<AccessTokenListItem> data = null;

  public static final String JSON_PROPERTY_INCLUDED = "included";
  private List<AccessTokenResponseIncludedItem> included = null;

  public static final String JSON_PROPERTY_META = "meta";
  private PersonalAccessTokenResponseMeta meta;

  public ListPersonalAccessTokensResponse data(List<AccessTokenListItem> data) {
    this.data = data;
    if (data != null) {
      for (AccessTokenListItem item : data) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public ListPersonalAccessTokensResponse addDataItem(AccessTokenListItem dataItem) {
    if (this.data == null) {
      this.data = new ArrayList<>();
    }
    this.data.add(dataItem);
    this.unparsed |= dataItem.unparsed;
    return this;
  }

  /**
   * Array of access tokens. Includes both personal and service access tokens.
   *
   * @return data
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DATA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<AccessTokenListItem> getData() {
    return data;
  }

  public void setData(List<AccessTokenListItem> data) {
    this.data = data;
    if (data != null) {
      for (AccessTokenListItem item : data) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ListPersonalAccessTokensResponse included(List<AccessTokenResponseIncludedItem> included) {
    this.included = included;
    if (included != null) {
      for (AccessTokenResponseIncludedItem item : included) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public ListPersonalAccessTokensResponse addIncludedItem(
      AccessTokenResponseIncludedItem includedItem) {
    if (this.included == null) {
      this.included = new ArrayList<>();
    }
    this.included.add(includedItem);
    this.unparsed |= includedItem.unparsed;
    return this;
  }

  /**
   * Array of objects related to the access tokens.
   *
   * @return included
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INCLUDED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<AccessTokenResponseIncludedItem> getIncluded() {
    return included;
  }

  public void setIncluded(List<AccessTokenResponseIncludedItem> included) {
    this.included = included;
    if (included != null) {
      for (AccessTokenResponseIncludedItem item : included) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ListPersonalAccessTokensResponse meta(PersonalAccessTokenResponseMeta meta) {
    this.meta = meta;
    this.unparsed |= meta.unparsed;
    return this;
  }

  /**
   * Additional information related to the access token response.
   *
   * @return meta
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_META)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public PersonalAccessTokenResponseMeta getMeta() {
    return meta;
  }

  public void setMeta(PersonalAccessTokenResponseMeta meta) {
    this.meta = meta;
    if (meta != null) {
      this.unparsed |= meta.unparsed;
    }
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
   * @return ListPersonalAccessTokensResponse
   */
  @JsonAnySetter
  public ListPersonalAccessTokensResponse putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ListPersonalAccessTokensResponse object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ListPersonalAccessTokensResponse listPersonalAccessTokensResponse =
        (ListPersonalAccessTokensResponse) o;
    return Objects.equals(this.data, listPersonalAccessTokensResponse.data)
        && Objects.equals(this.included, listPersonalAccessTokensResponse.included)
        && Objects.equals(this.meta, listPersonalAccessTokensResponse.meta)
        && Objects.equals(
            this.additionalProperties, listPersonalAccessTokensResponse.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(data, included, meta, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ListPersonalAccessTokensResponse {\n");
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
