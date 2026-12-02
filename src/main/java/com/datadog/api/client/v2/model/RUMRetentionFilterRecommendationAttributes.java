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

/** The filter configuration and coverage information for a recommendation. */
@JsonPropertyOrder({
  RUMRetentionFilterRecommendationAttributes.JSON_PROPERTY_CATEGORY,
  RUMRetentionFilterRecommendationAttributes.JSON_PROPERTY_EVENT_TYPE,
  RUMRetentionFilterRecommendationAttributes.JSON_PROPERTY_MATCHING_RETENTION_FILTER_IDS,
  RUMRetentionFilterRecommendationAttributes.JSON_PROPERTY_NAME,
  RUMRetentionFilterRecommendationAttributes.JSON_PROPERTY_QUERY,
  RUMRetentionFilterRecommendationAttributes.JSON_PROPERTY_SAMPLE_RATE,
  RUMRetentionFilterRecommendationAttributes.JSON_PROPERTY_SOURCE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RUMRetentionFilterRecommendationAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CATEGORY = "category";
  private RUMRetentionFilterRecommendationCategory category;

  public static final String JSON_PROPERTY_EVENT_TYPE = "event_type";
  private RUMRetentionFilterRecommendationEventType eventType;

  public static final String JSON_PROPERTY_MATCHING_RETENTION_FILTER_IDS =
      "matching_retention_filter_ids";
  private List<String> matchingRetentionFilterIds = null;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_QUERY = "query";
  private String query;

  public static final String JSON_PROPERTY_SAMPLE_RATE = "sample_rate";
  private Double sampleRate;

  public static final String JSON_PROPERTY_SOURCE = "source";
  private RUMRetentionFilterRecommendationSource source;

  public RUMRetentionFilterRecommendationAttributes() {}

  @JsonCreator
  public RUMRetentionFilterRecommendationAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CATEGORY)
          RUMRetentionFilterRecommendationCategory category,
      @JsonProperty(required = true, value = JSON_PROPERTY_EVENT_TYPE)
          RUMRetentionFilterRecommendationEventType eventType,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY) String query,
      @JsonProperty(required = true, value = JSON_PROPERTY_SAMPLE_RATE) Double sampleRate,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE)
          RUMRetentionFilterRecommendationSource source) {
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

  public RUMRetentionFilterRecommendationAttributes category(
      RUMRetentionFilterRecommendationCategory category) {
    this.category = category;
    this.unparsed |= !category.isValid();
    return this;
  }

  /**
   * The category in which the recommendation is displayed.
   *
   * @return category
   */
  @JsonProperty(JSON_PROPERTY_CATEGORY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public RUMRetentionFilterRecommendationCategory getCategory() {
    return category;
  }

  public void setCategory(RUMRetentionFilterRecommendationCategory category) {
    if (!category.isValid()) {
      this.unparsed = true;
    }
    this.category = category;
  }

  public RUMRetentionFilterRecommendationAttributes eventType(
      RUMRetentionFilterRecommendationEventType eventType) {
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
  public RUMRetentionFilterRecommendationEventType getEventType() {
    return eventType;
  }

  public void setEventType(RUMRetentionFilterRecommendationEventType eventType) {
    if (!eventType.isValid()) {
      this.unparsed = true;
    }
    this.eventType = eventType;
  }

  public RUMRetentionFilterRecommendationAttributes matchingRetentionFilterIds(
      List<String> matchingRetentionFilterIds) {
    this.matchingRetentionFilterIds = matchingRetentionFilterIds;
    return this;
  }

  public RUMRetentionFilterRecommendationAttributes addMatchingRetentionFilterIdsItem(
      String matchingRetentionFilterIdsItem) {
    if (this.matchingRetentionFilterIds == null) {
      this.matchingRetentionFilterIds = new ArrayList<>();
    }
    this.matchingRetentionFilterIds.add(matchingRetentionFilterIdsItem);
    return this;
  }

  /**
   * IDs of existing retention filters that cover this recommendation. Omitted when no filter
   * matches or coverage could not be evaluated. Check <code>meta.warnings</code> before concluding
   * that a recommendation is uncovered.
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

  public RUMRetentionFilterRecommendationAttributes name(String name) {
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

  public RUMRetentionFilterRecommendationAttributes query(String query) {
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

  public RUMRetentionFilterRecommendationAttributes sampleRate(Double sampleRate) {
    this.sampleRate = sampleRate;
    return this;
  }

  /**
   * The percentage of matching events the recommended filter should retain. minimum: 0.1 maximum:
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

  public RUMRetentionFilterRecommendationAttributes source(
      RUMRetentionFilterRecommendationSource source) {
    this.source = source;
    this.unparsed |= !source.isValid();
    return this;
  }

  /**
   * Whether the recommendation is static or based on the application's RUM data.
   *
   * @return source
   */
  @JsonProperty(JSON_PROPERTY_SOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public RUMRetentionFilterRecommendationSource getSource() {
    return source;
  }

  public void setSource(RUMRetentionFilterRecommendationSource source) {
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
   * @return RUMRetentionFilterRecommendationAttributes
   */
  @JsonAnySetter
  public RUMRetentionFilterRecommendationAttributes putAdditionalProperty(
      String key, Object value) {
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

  /** Return true if this RUMRetentionFilterRecommendationAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RUMRetentionFilterRecommendationAttributes rumRetentionFilterRecommendationAttributes =
        (RUMRetentionFilterRecommendationAttributes) o;
    return Objects.equals(this.category, rumRetentionFilterRecommendationAttributes.category)
        && Objects.equals(this.eventType, rumRetentionFilterRecommendationAttributes.eventType)
        && Objects.equals(
            this.matchingRetentionFilterIds,
            rumRetentionFilterRecommendationAttributes.matchingRetentionFilterIds)
        && Objects.equals(this.name, rumRetentionFilterRecommendationAttributes.name)
        && Objects.equals(this.query, rumRetentionFilterRecommendationAttributes.query)
        && Objects.equals(this.sampleRate, rumRetentionFilterRecommendationAttributes.sampleRate)
        && Objects.equals(this.source, rumRetentionFilterRecommendationAttributes.source)
        && Objects.equals(
            this.additionalProperties,
            rumRetentionFilterRecommendationAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        category,
        eventType,
        matchingRetentionFilterIds,
        name,
        query,
        sampleRate,
        source,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RUMRetentionFilterRecommendationAttributes {\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    eventType: ").append(toIndentedString(eventType)).append("\n");
    sb.append("    matchingRetentionFilterIds: ")
        .append(toIndentedString(matchingRetentionFilterIds))
        .append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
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
