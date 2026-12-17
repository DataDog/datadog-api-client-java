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

/** The filter configuration and coverage information for a suggestion. */
@JsonPropertyOrder({
  RUMRetentionFilterSuggestionAttributes.JSON_PROPERTY_CATEGORY,
  RUMRetentionFilterSuggestionAttributes.JSON_PROPERTY_EVENT_TYPE,
  RUMRetentionFilterSuggestionAttributes.JSON_PROPERTY_MATCHING_RETENTION_FILTER_IDS,
  RUMRetentionFilterSuggestionAttributes.JSON_PROPERTY_NAME,
  RUMRetentionFilterSuggestionAttributes.JSON_PROPERTY_QUERY,
  RUMRetentionFilterSuggestionAttributes.JSON_PROPERTY_RETENTION_FILTER_TO_EDIT_ID,
  RUMRetentionFilterSuggestionAttributes.JSON_PROPERTY_SAMPLE_RATE,
  RUMRetentionFilterSuggestionAttributes.JSON_PROPERTY_SOURCE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RUMRetentionFilterSuggestionAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CATEGORY = "category";
  private RUMRetentionFilterSuggestionCategory category;

  public static final String JSON_PROPERTY_EVENT_TYPE = "event_type";
  private RUMRetentionFilterSuggestionEventType eventType;

  public static final String JSON_PROPERTY_MATCHING_RETENTION_FILTER_IDS =
      "matching_retention_filter_ids";
  private List<String> matchingRetentionFilterIds = null;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_QUERY = "query";
  private String query;

  public static final String JSON_PROPERTY_RETENTION_FILTER_TO_EDIT_ID =
      "retention_filter_to_edit_id";
  private String retentionFilterToEditId;

  public static final String JSON_PROPERTY_SAMPLE_RATE = "sample_rate";
  private Double sampleRate;

  public static final String JSON_PROPERTY_SOURCE = "source";
  private RUMRetentionFilterSuggestionSource source;

  public RUMRetentionFilterSuggestionAttributes() {}

  @JsonCreator
  public RUMRetentionFilterSuggestionAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CATEGORY)
          RUMRetentionFilterSuggestionCategory category,
      @JsonProperty(required = true, value = JSON_PROPERTY_EVENT_TYPE)
          RUMRetentionFilterSuggestionEventType eventType,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY) String query,
      @JsonProperty(required = true, value = JSON_PROPERTY_SAMPLE_RATE) Double sampleRate,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE)
          RUMRetentionFilterSuggestionSource source) {
    this.category = category;
    this.unparsed |= !category.isValid();
    this.eventType = eventType;
    this.unparsed |= !eventType.isValid();
    this.name = name;
    this.query = query;
    this.sampleRate = sampleRate;
    this.source = source;
    this.unparsed |= !source.isValid();
  }

  public RUMRetentionFilterSuggestionAttributes category(
      RUMRetentionFilterSuggestionCategory category) {
    this.category = category;
    this.unparsed |= !category.isValid();
    return this;
  }

  /**
   * The category that the suggestion appears under.
   *
   * @return category
   */
  @JsonProperty(JSON_PROPERTY_CATEGORY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public RUMRetentionFilterSuggestionCategory getCategory() {
    return category;
  }

  public void setCategory(RUMRetentionFilterSuggestionCategory category) {
    if (!category.isValid()) {
      this.unparsed = true;
    }
    this.category = category;
  }

  public RUMRetentionFilterSuggestionAttributes eventType(
      RUMRetentionFilterSuggestionEventType eventType) {
    this.eventType = eventType;
    this.unparsed |= !eventType.isValid();
    return this;
  }

  /**
   * The RUM event type that the suggested filter applies to.
   *
   * @return eventType
   */
  @JsonProperty(JSON_PROPERTY_EVENT_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public RUMRetentionFilterSuggestionEventType getEventType() {
    return eventType;
  }

  public void setEventType(RUMRetentionFilterSuggestionEventType eventType) {
    if (!eventType.isValid()) {
      this.unparsed = true;
    }
    this.eventType = eventType;
  }

  public RUMRetentionFilterSuggestionAttributes matchingRetentionFilterIds(
      List<String> matchingRetentionFilterIds) {
    this.matchingRetentionFilterIds = matchingRetentionFilterIds;
    return this;
  }

  public RUMRetentionFilterSuggestionAttributes addMatchingRetentionFilterIdsItem(
      String matchingRetentionFilterIdsItem) {
    if (this.matchingRetentionFilterIds == null) {
      this.matchingRetentionFilterIds = new ArrayList<>();
    }
    this.matchingRetentionFilterIds.add(matchingRetentionFilterIdsItem);
    return this;
  }

  /**
   * IDs of existing retention filters that cover this suggestion. Omitted when no filter matches or
   * coverage could not be evaluated.
   *
   * @return matchingRetentionFilterIds
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MATCHING_RETENTION_FILTER_IDS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getMatchingRetentionFilterIds() {
    return matchingRetentionFilterIds;
  }

  public void setMatchingRetentionFilterIds(List<String> matchingRetentionFilterIds) {
    this.matchingRetentionFilterIds = matchingRetentionFilterIds;
  }

  public RUMRetentionFilterSuggestionAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The suggested filter name.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public RUMRetentionFilterSuggestionAttributes query(String query) {
    this.query = query;
    return this;
  }

  /**
   * The suggested filter query.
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

  public RUMRetentionFilterSuggestionAttributes retentionFilterToEditId(
      String retentionFilterToEditId) {
    this.retentionFilterToEditId = retentionFilterToEditId;
    return this;
  }

  /**
   * The ID of the existing retention filter targeted by an edit suggestion. Omitted when there is
   * no filter to edit.
   *
   * @return retentionFilterToEditId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RETENTION_FILTER_TO_EDIT_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRetentionFilterToEditId() {
    return retentionFilterToEditId;
  }

  public void setRetentionFilterToEditId(String retentionFilterToEditId) {
    this.retentionFilterToEditId = retentionFilterToEditId;
  }

  public RUMRetentionFilterSuggestionAttributes sampleRate(Double sampleRate) {
    this.sampleRate = sampleRate;
    return this;
  }

  /**
   * The percentage of matching sessions the suggested filter should retain. minimum: 0.1 maximum:
   * 100
   *
   * @return sampleRate
   */
  @JsonProperty(JSON_PROPERTY_SAMPLE_RATE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Double getSampleRate() {
    return sampleRate;
  }

  public void setSampleRate(Double sampleRate) {
    this.sampleRate = sampleRate;
  }

  public RUMRetentionFilterSuggestionAttributes source(RUMRetentionFilterSuggestionSource source) {
    this.source = source;
    this.unparsed |= !source.isValid();
    return this;
  }

  /**
   * How the suggestion was generated. A <code>static</code> suggestion comes from a predefined set.
   * A <code>dynamic</code> suggestion is based on the application's RUM data. An <code>edit</code>
   * suggestion recommends changing the retention rate of an existing filter when one is available.
   *
   * @return source
   */
  @JsonProperty(JSON_PROPERTY_SOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public RUMRetentionFilterSuggestionSource getSource() {
    return source;
  }

  public void setSource(RUMRetentionFilterSuggestionSource source) {
    if (!source.isValid()) {
      this.unparsed = true;
    }
    this.source = source;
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
   * @return RUMRetentionFilterSuggestionAttributes
   */
  @JsonAnySetter
  public RUMRetentionFilterSuggestionAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RUMRetentionFilterSuggestionAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RUMRetentionFilterSuggestionAttributes rumRetentionFilterSuggestionAttributes =
        (RUMRetentionFilterSuggestionAttributes) o;
    return Objects.equals(this.category, rumRetentionFilterSuggestionAttributes.category)
        && Objects.equals(this.eventType, rumRetentionFilterSuggestionAttributes.eventType)
        && Objects.equals(
            this.matchingRetentionFilterIds,
            rumRetentionFilterSuggestionAttributes.matchingRetentionFilterIds)
        && Objects.equals(this.name, rumRetentionFilterSuggestionAttributes.name)
        && Objects.equals(this.query, rumRetentionFilterSuggestionAttributes.query)
        && Objects.equals(
            this.retentionFilterToEditId,
            rumRetentionFilterSuggestionAttributes.retentionFilterToEditId)
        && Objects.equals(this.sampleRate, rumRetentionFilterSuggestionAttributes.sampleRate)
        && Objects.equals(this.source, rumRetentionFilterSuggestionAttributes.source)
        && Objects.equals(
            this.additionalProperties, rumRetentionFilterSuggestionAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        category,
        eventType,
        matchingRetentionFilterIds,
        name,
        query,
        retentionFilterToEditId,
        sampleRate,
        source,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RUMRetentionFilterSuggestionAttributes {\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    eventType: ").append(toIndentedString(eventType)).append("\n");
    sb.append("    matchingRetentionFilterIds: ")
        .append(toIndentedString(matchingRetentionFilterIds))
        .append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
    sb.append("    retentionFilterToEditId: ")
        .append(toIndentedString(retentionFilterToEditId))
        .append("\n");
    sb.append("    sampleRate: ").append(toIndentedString(sampleRate)).append("\n");
    sb.append("    source: ").append(toIndentedString(source)).append("\n");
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
