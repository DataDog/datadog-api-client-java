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

/** Journey Map query visualizing paths between two funnel steps. */
@JsonPropertyOrder({
  BetweenModeQuery.JSON_PROPERTY_CONVERSION_TYPE,
  BetweenModeQuery.JSON_PROPERTY_COUNTING_METHOD,
  BetweenModeQuery.JSON_PROPERTY_DATA_SOURCE,
  BetweenModeQuery.JSON_PROPERTY_ENTRIES_PER_STEP,
  BetweenModeQuery.JSON_PROPERTY_EVENT_FILTER,
  BetweenModeQuery.JSON_PROPERTY_EXPANDED_PREFIXES,
  BetweenModeQuery.JSON_PROPERTY_GROUP_BY,
  BetweenModeQuery.JSON_PROPERTY_SAMPLING,
  BetweenModeQuery.JSON_PROPERTY_SEARCH,
  BetweenModeQuery.JSON_PROPERTY_TARGET
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class BetweenModeQuery {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CONVERSION_TYPE = "conversion_type";
  private BetweenModeQueryConversionType conversionType;

  public static final String JSON_PROPERTY_COUNTING_METHOD = "counting_method";
  private BetweenModeQueryCountingMethod countingMethod;

  public static final String JSON_PROPERTY_DATA_SOURCE = "data_source";
  private BetweenModeQueryDataSource dataSource;

  public static final String JSON_PROPERTY_ENTRIES_PER_STEP = "entries_per_step";
  private Double entriesPerStep;

  public static final String JSON_PROPERTY_EVENT_FILTER = "event_filter";
  private String eventFilter;

  public static final String JSON_PROPERTY_EXPANDED_PREFIXES = "expanded_prefixes";
  private List<BetweenModeQueryExpandedPrefixesItem> expandedPrefixes = null;

  public static final String JSON_PROPERTY_GROUP_BY = "group_by";
  private List<JourneyMapGroupBy> groupBy = null;

  public static final String JSON_PROPERTY_SAMPLING = "sampling";
  private BetweenModeQuerySampling sampling;

  public static final String JSON_PROPERTY_SEARCH = "search";
  private UserJourneySearch search;

  public static final String JSON_PROPERTY_TARGET = "target";
  private BetweenModeQueryTarget target;

  public BetweenModeQuery() {}

  @JsonCreator
  public BetweenModeQuery(
      @JsonProperty(required = true, value = JSON_PROPERTY_DATA_SOURCE)
          BetweenModeQueryDataSource dataSource,
      @JsonProperty(required = true, value = JSON_PROPERTY_SEARCH) UserJourneySearch search,
      @JsonProperty(required = true, value = JSON_PROPERTY_TARGET) BetweenModeQueryTarget target) {
    this.dataSource = dataSource;
    this.unparsed |= !dataSource.isValid();
    this.search = search;
    this.unparsed |= search.unparsed;
    this.target = target;
    this.unparsed |= target.unparsed;
  }

  public BetweenModeQuery conversionType(BetweenModeQueryConversionType conversionType) {
    this.conversionType = conversionType;
    this.unparsed |= !conversionType.isValid();
    return this;
  }

  /**
   * Between Mode Query Conversion Type.
   *
   * @return conversionType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONVERSION_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public BetweenModeQueryConversionType getConversionType() {
    return conversionType;
  }

  public void setConversionType(BetweenModeQueryConversionType conversionType) {
    if (!conversionType.isValid()) {
      this.unparsed = true;
    }
    this.conversionType = conversionType;
  }

  public BetweenModeQuery countingMethod(BetweenModeQueryCountingMethod countingMethod) {
    this.countingMethod = countingMethod;
    this.unparsed |= !countingMethod.isValid();
    return this;
  }

  /**
   * Between Mode Query Counting Method.
   *
   * @return countingMethod
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COUNTING_METHOD)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public BetweenModeQueryCountingMethod getCountingMethod() {
    return countingMethod;
  }

  public void setCountingMethod(BetweenModeQueryCountingMethod countingMethod) {
    if (!countingMethod.isValid()) {
      this.unparsed = true;
    }
    this.countingMethod = countingMethod;
  }

  public BetweenModeQuery dataSource(BetweenModeQueryDataSource dataSource) {
    this.dataSource = dataSource;
    this.unparsed |= !dataSource.isValid();
    return this;
  }

  /**
   * Data source for the query.
   *
   * @return dataSource
   */
  @JsonProperty(JSON_PROPERTY_DATA_SOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public BetweenModeQueryDataSource getDataSource() {
    return dataSource;
  }

  public void setDataSource(BetweenModeQueryDataSource dataSource) {
    if (!dataSource.isValid()) {
      this.unparsed = true;
    }
    this.dataSource = dataSource;
  }

  public BetweenModeQuery entriesPerStep(Double entriesPerStep) {
    this.entriesPerStep = entriesPerStep;
    return this;
  }

  /**
   * Max nodes shown per step
   *
   * @return entriesPerStep
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ENTRIES_PER_STEP)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getEntriesPerStep() {
    return entriesPerStep;
  }

  public void setEntriesPerStep(Double entriesPerStep) {
    this.entriesPerStep = entriesPerStep;
  }

  public BetweenModeQuery eventFilter(String eventFilter) {
    this.eventFilter = eventFilter;
    return this;
  }

  /**
   * Filters intermediate events by type
   *
   * @return eventFilter
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EVENT_FILTER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getEventFilter() {
    return eventFilter;
  }

  public void setEventFilter(String eventFilter) {
    this.eventFilter = eventFilter;
  }

  public BetweenModeQuery expandedPrefixes(
      List<BetweenModeQueryExpandedPrefixesItem> expandedPrefixes) {
    this.expandedPrefixes = expandedPrefixes;
    if (expandedPrefixes != null) {
      for (BetweenModeQueryExpandedPrefixesItem item : expandedPrefixes) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public BetweenModeQuery addExpandedPrefixesItem(
      BetweenModeQueryExpandedPrefixesItem expandedPrefixesItem) {
    if (this.expandedPrefixes == null) {
      this.expandedPrefixes = new ArrayList<>();
    }
    this.expandedPrefixes.add(expandedPrefixesItem);
    this.unparsed |= expandedPrefixesItem.unparsed;
    return this;
  }

  /**
   * Expanded prefixes.
   *
   * @return expandedPrefixes
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXPANDED_PREFIXES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<BetweenModeQueryExpandedPrefixesItem> getExpandedPrefixes() {
    return expandedPrefixes;
  }

  public void setExpandedPrefixes(List<BetweenModeQueryExpandedPrefixesItem> expandedPrefixes) {
    this.expandedPrefixes = expandedPrefixes;
    if (expandedPrefixes != null) {
      for (BetweenModeQueryExpandedPrefixesItem item : expandedPrefixes) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public BetweenModeQuery groupBy(List<JourneyMapGroupBy> groupBy) {
    this.groupBy = groupBy;
    if (groupBy != null) {
      for (JourneyMapGroupBy item : groupBy) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public BetweenModeQuery addGroupByItem(JourneyMapGroupBy groupByItem) {
    if (this.groupBy == null) {
      this.groupBy = new ArrayList<>();
    }
    this.groupBy.add(groupByItem);
    this.unparsed |= groupByItem.unparsed;
    return this;
  }

  /**
   * Grouping rules for aggregating results.
   *
   * @return groupBy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_GROUP_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<JourneyMapGroupBy> getGroupBy() {
    return groupBy;
  }

  public void setGroupBy(List<JourneyMapGroupBy> groupBy) {
    this.groupBy = groupBy;
    if (groupBy != null) {
      for (JourneyMapGroupBy item : groupBy) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public BetweenModeQuery sampling(BetweenModeQuerySampling sampling) {
    this.sampling = sampling;
    this.unparsed |= sampling.unparsed;
    return this;
  }

  /**
   * Between Mode Query Sampling.
   *
   * @return sampling
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SAMPLING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public BetweenModeQuerySampling getSampling() {
    return sampling;
  }

  public void setSampling(BetweenModeQuerySampling sampling) {
    this.sampling = sampling;
    if (sampling != null) {
      this.unparsed |= sampling.unparsed;
    }
  }

  public BetweenModeQuery search(UserJourneySearch search) {
    this.search = search;
    this.unparsed |= search.unparsed;
    return this;
  }

  /**
   * User Journey Search.
   *
   * @return search
   */
  @JsonProperty(JSON_PROPERTY_SEARCH)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UserJourneySearch getSearch() {
    return search;
  }

  public void setSearch(UserJourneySearch search) {
    this.search = search;
    if (search != null) {
      this.unparsed |= search.unparsed;
    }
  }

  public BetweenModeQuery target(BetweenModeQueryTarget target) {
    this.target = target;
    this.unparsed |= target.unparsed;
    return this;
  }

  /**
   * Between Mode Query Target.
   *
   * @return target
   */
  @JsonProperty(JSON_PROPERTY_TARGET)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public BetweenModeQueryTarget getTarget() {
    return target;
  }

  public void setTarget(BetweenModeQueryTarget target) {
    this.target = target;
    if (target != null) {
      this.unparsed |= target.unparsed;
    }
  }

  /** Return true if this BetweenModeQuery object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    BetweenModeQuery betweenModeQuery = (BetweenModeQuery) o;
    return Objects.equals(this.conversionType, betweenModeQuery.conversionType)
        && Objects.equals(this.countingMethod, betweenModeQuery.countingMethod)
        && Objects.equals(this.dataSource, betweenModeQuery.dataSource)
        && Objects.equals(this.entriesPerStep, betweenModeQuery.entriesPerStep)
        && Objects.equals(this.eventFilter, betweenModeQuery.eventFilter)
        && Objects.equals(this.expandedPrefixes, betweenModeQuery.expandedPrefixes)
        && Objects.equals(this.groupBy, betweenModeQuery.groupBy)
        && Objects.equals(this.sampling, betweenModeQuery.sampling)
        && Objects.equals(this.search, betweenModeQuery.search)
        && Objects.equals(this.target, betweenModeQuery.target);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        conversionType,
        countingMethod,
        dataSource,
        entriesPerStep,
        eventFilter,
        expandedPrefixes,
        groupBy,
        sampling,
        search,
        target);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class BetweenModeQuery {\n");
    sb.append("    conversionType: ").append(toIndentedString(conversionType)).append("\n");
    sb.append("    countingMethod: ").append(toIndentedString(countingMethod)).append("\n");
    sb.append("    dataSource: ").append(toIndentedString(dataSource)).append("\n");
    sb.append("    entriesPerStep: ").append(toIndentedString(entriesPerStep)).append("\n");
    sb.append("    eventFilter: ").append(toIndentedString(eventFilter)).append("\n");
    sb.append("    expandedPrefixes: ").append(toIndentedString(expandedPrefixes)).append("\n");
    sb.append("    groupBy: ").append(toIndentedString(groupBy)).append("\n");
    sb.append("    sampling: ").append(toIndentedString(sampling)).append("\n");
    sb.append("    search: ").append(toIndentedString(search)).append("\n");
    sb.append("    target: ").append(toIndentedString(target)).append("\n");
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
