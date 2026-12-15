/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.cloudcostmanagement.v2.model;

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

/** Attributes of a commitments list response. */
@JsonPropertyOrder({
  CommitmentsListResponseAttributes.JSON_PROPERTY_COMMITMENTS,
  CommitmentsListResponseAttributes.JSON_PROPERTY_META,
  CommitmentsListResponseAttributes.JSON_PROPERTY_QUERY_DEFINITION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CommitmentsListResponseAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMMITMENTS = "commitments";
  private List<CommitmentsListItem> commitments = new ArrayList<>();

  public static final String JSON_PROPERTY_META = "meta";
  private CommitmentsListMeta meta;

  public static final String JSON_PROPERTY_QUERY_DEFINITION = "query_definition";
  private CommitmentsQueryDefinition queryDefinition;

  public CommitmentsListResponseAttributes() {}

  @JsonCreator
  public CommitmentsListResponseAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_COMMITMENTS)
          List<CommitmentsListItem> commitments) {
    this.commitments = commitments;
    for (CommitmentsListItem item : commitments) {
      this.unparsed |= item.unparsed;
    }
  }

  public CommitmentsListResponseAttributes commitments(List<CommitmentsListItem> commitments) {
    this.commitments = commitments;
    for (CommitmentsListItem item : commitments) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public CommitmentsListResponseAttributes addCommitmentsItem(CommitmentsListItem commitmentsItem) {
    this.commitments.add(commitmentsItem);
    this.unparsed |= commitmentsItem.unparsed;
    return this;
  }

  /**
   * Array of commitment items.
   *
   * @return commitments
   */
  @JsonProperty(JSON_PROPERTY_COMMITMENTS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<CommitmentsListItem> getCommitments() {
    return commitments;
  }

  public void setCommitments(List<CommitmentsListItem> commitments) {
    this.commitments = commitments;
    if (commitments != null) {
      for (CommitmentsListItem item : commitments) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public CommitmentsListResponseAttributes meta(CommitmentsListMeta meta) {
    this.meta = meta;
    this.unparsed |= meta.unparsed;
    return this;
  }

  /**
   * Metadata for a commitments list response.
   *
   * @return meta
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_META)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CommitmentsListMeta getMeta() {
    return meta;
  }

  public void setMeta(CommitmentsListMeta meta) {
    this.meta = meta;
    if (meta != null) {
      this.unparsed |= meta.unparsed;
    }
  }

  public CommitmentsListResponseAttributes queryDefinition(
      CommitmentsQueryDefinition queryDefinition) {
    this.queryDefinition = queryDefinition;
    this.unparsed |= queryDefinition.unparsed;
    return this;
  }

  /**
   * The query that produces the response values, in the same format as dashboard and notebook
   * widget requests, so a client can graph the values in a widget. Each formula's <code>id</code>
   * names the response value that it produces.
   *
   * @return queryDefinition
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_QUERY_DEFINITION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CommitmentsQueryDefinition getQueryDefinition() {
    return queryDefinition;
  }

  public void setQueryDefinition(CommitmentsQueryDefinition queryDefinition) {
    this.queryDefinition = queryDefinition;
    if (queryDefinition != null) {
      this.unparsed |= queryDefinition.unparsed;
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
   * @return CommitmentsListResponseAttributes
   */
  @JsonAnySetter
  public CommitmentsListResponseAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this CommitmentsListResponseAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CommitmentsListResponseAttributes commitmentsListResponseAttributes =
        (CommitmentsListResponseAttributes) o;
    return Objects.equals(this.commitments, commitmentsListResponseAttributes.commitments)
        && Objects.equals(this.meta, commitmentsListResponseAttributes.meta)
        && Objects.equals(this.queryDefinition, commitmentsListResponseAttributes.queryDefinition)
        && Objects.equals(
            this.additionalProperties, commitmentsListResponseAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(commitments, meta, queryDefinition, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CommitmentsListResponseAttributes {\n");
    sb.append("    commitments: ").append(toIndentedString(commitments)).append("\n");
    sb.append("    meta: ").append(toIndentedString(meta)).append("\n");
    sb.append("    queryDefinition: ").append(toIndentedString(queryDefinition)).append("\n");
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
