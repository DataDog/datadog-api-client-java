/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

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

/** Scorecard rules response. */
@JsonPropertyOrder({
  ListRulesResponse.JSON_PROPERTY_DATA,
  ListRulesResponse.JSON_PROPERTY_INCLUDED,
  ListRulesResponse.JSON_PROPERTY_LINKS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ListRulesResponse {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DATA = "data";
  private List<ListRulesResponseDataItem> data = null;

  public static final String JSON_PROPERTY_INCLUDED = "included";
  private List<RuleResponseIncludedItem> included = null;

  public static final String JSON_PROPERTY_LINKS = "links";
  private ListRulesResponseLinks links;

  public ListRulesResponse data(List<ListRulesResponseDataItem> data) {
    this.data = data;
    if (data != null) {
      for (ListRulesResponseDataItem item : data) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public ListRulesResponse addDataItem(ListRulesResponseDataItem dataItem) {
    if (this.data == null) {
      this.data = new ArrayList<>();
    }
    this.data.add(dataItem);
    this.unparsed |= dataItem.unparsed;
    return this;
  }

  /**
   * Array of rule details.
   *
   * @return data
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DATA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<ListRulesResponseDataItem> getData() {
    return data;
  }

  public void setData(List<ListRulesResponseDataItem> data) {
    this.data = data;
    if (data != null) {
      for (ListRulesResponseDataItem item : data) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ListRulesResponse included(List<RuleResponseIncludedItem> included) {
    this.included = included;
    if (included != null) {
      for (RuleResponseIncludedItem item : included) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public ListRulesResponse addIncludedItem(RuleResponseIncludedItem includedItem) {
    if (this.included == null) {
      this.included = new ArrayList<>();
    }
    this.included.add(includedItem);
    this.unparsed |= includedItem.unparsed;
    return this;
  }

  /**
   * Resources related to the returned rules. On create and update, it holds the rule's <code>
   * policy_scope</code> when the rule has one; a <code>ddsql</code> rule saved without a scope has
   * none. On list, it holds the resources requested with <code>include</code>.
   *
   * @return included
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_INCLUDED)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<RuleResponseIncludedItem> getIncluded() {
    return included;
  }

  public void setIncluded(List<RuleResponseIncludedItem> included) {
    this.included = included;
    if (included != null) {
      for (RuleResponseIncludedItem item : included) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public ListRulesResponse links(ListRulesResponseLinks links) {
    this.links = links;
    this.unparsed |= links.unparsed;
    return this;
  }

  /**
   * Links attributes.
   *
   * @return links
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LINKS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ListRulesResponseLinks getLinks() {
    return links;
  }

  public void setLinks(ListRulesResponseLinks links) {
    this.links = links;
    if (links != null) {
      this.unparsed |= links.unparsed;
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
   * @return ListRulesResponse
   */
  @JsonAnySetter
  public ListRulesResponse putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ListRulesResponse object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ListRulesResponse listRulesResponse = (ListRulesResponse) o;
    return Objects.equals(this.data, listRulesResponse.data)
        && Objects.equals(this.included, listRulesResponse.included)
        && Objects.equals(this.links, listRulesResponse.links)
        && Objects.equals(this.additionalProperties, listRulesResponse.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(data, included, links, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ListRulesResponse {\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
    sb.append("    included: ").append(toIndentedString(included)).append("\n");
    sb.append("    links: ").append(toIndentedString(links)).append("\n");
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
