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
import java.util.Objects;

/** When only the source is set, we can customize the number of steps of the sankey. */
@JsonPropertyOrder({
  RumSourceSankeyQuery.JSON_PROPERTY_AUDIENCE_FILTERS,
  RumSourceSankeyQuery.JSON_PROPERTY_DATA_SOURCE,
  RumSourceSankeyQuery.JSON_PROPERTY_ENTRIES_PER_STEP,
  RumSourceSankeyQuery.JSON_PROPERTY_EVENT_FILTER,
  RumSourceSankeyQuery.JSON_PROPERTY_JOIN_KEYS,
  RumSourceSankeyQuery.JSON_PROPERTY_MODE,
  RumSourceSankeyQuery.JSON_PROPERTY_NUMBER_OF_STEPS,
  RumSourceSankeyQuery.JSON_PROPERTY_OCCURRENCES,
  RumSourceSankeyQuery.JSON_PROPERTY_QUERY_STRING,
  RumSourceSankeyQuery.JSON_PROPERTY_SAMPLING,
  RumSourceSankeyQuery.JSON_PROPERTY_SOURCE,
  RumSourceSankeyQuery.JSON_PROPERTY_SUBQUERY_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RumSourceSankeyQuery {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AUDIENCE_FILTERS = "audience_filters";
  private AudienceFilters audienceFilters;

  public static final String JSON_PROPERTY_DATA_SOURCE = "data_source";
  private RumSourceSankeyQueryDataSource dataSource;

  public static final String JSON_PROPERTY_ENTRIES_PER_STEP = "entries_per_step";
  private Double entriesPerStep;

  public static final String JSON_PROPERTY_EVENT_FILTER = "event_filter";
  private String eventFilter;

  public static final String JSON_PROPERTY_JOIN_KEYS = "join_keys";
  private RumSourceSankeyQueryJoinKeys joinKeys;

  public static final String JSON_PROPERTY_MODE = "mode";
  private RumSourceSankeyQueryMode mode;

  public static final String JSON_PROPERTY_NUMBER_OF_STEPS = "number_of_steps";
  private Double numberOfSteps;

  public static final String JSON_PROPERTY_OCCURRENCES = "occurrences";
  private OccurrenceFilter occurrences;

  public static final String JSON_PROPERTY_QUERY_STRING = "query_string";
  private String queryString;

  public static final String JSON_PROPERTY_SAMPLING = "sampling";
  private RumSourceSankeyQuerySampling sampling;

  public static final String JSON_PROPERTY_SOURCE = "source";
  private String source;

  public static final String JSON_PROPERTY_SUBQUERY_ID = "subquery_id";
  private String subqueryId;

  public RumSourceSankeyQuery() {}

  @JsonCreator
  public RumSourceSankeyQuery(
      @JsonProperty(required = true, value = JSON_PROPERTY_DATA_SOURCE)
          RumSourceSankeyQueryDataSource dataSource,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODE) RumSourceSankeyQueryMode mode,
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY_STRING) String queryString,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE) String source) {
    this.dataSource = dataSource;
    this.unparsed |= !dataSource.isValid();
    this.mode = mode;
    this.unparsed |= !mode.isValid();
    this.queryString = queryString;
    this.source = source;
  }

  public RumSourceSankeyQuery audienceFilters(AudienceFilters audienceFilters) {
    this.audienceFilters = audienceFilters;
    this.unparsed |= audienceFilters.unparsed;
    return this;
  }

  /**
   * Audience Filters.
   *
   * @return audienceFilters
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_AUDIENCE_FILTERS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public AudienceFilters getAudienceFilters() {
    return audienceFilters;
  }

  public void setAudienceFilters(AudienceFilters audienceFilters) {
    this.audienceFilters = audienceFilters;
    if (audienceFilters != null) {
      this.unparsed |= audienceFilters.unparsed;
    }
  }

  public RumSourceSankeyQuery dataSource(RumSourceSankeyQueryDataSource dataSource) {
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
  public RumSourceSankeyQueryDataSource getDataSource() {
    return dataSource;
  }

  public void setDataSource(RumSourceSankeyQueryDataSource dataSource) {
    if (!dataSource.isValid()) {
      this.unparsed = true;
    }
    this.dataSource = dataSource;
  }

  public RumSourceSankeyQuery entriesPerStep(Double entriesPerStep) {
    this.entriesPerStep = entriesPerStep;
    return this;
  }

  /**
   * Entries per step.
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

  public RumSourceSankeyQuery eventFilter(String eventFilter) {
    this.eventFilter = eventFilter;
    return this;
  }

  /**
   * Event filter.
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

  public RumSourceSankeyQuery joinKeys(RumSourceSankeyQueryJoinKeys joinKeys) {
    this.joinKeys = joinKeys;
    this.unparsed |= joinKeys.unparsed;
    return this;
  }

  /**
   * Rum Source Sankey Query Join Keys.
   *
   * @return joinKeys
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_JOIN_KEYS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public RumSourceSankeyQueryJoinKeys getJoinKeys() {
    return joinKeys;
  }

  public void setJoinKeys(RumSourceSankeyQueryJoinKeys joinKeys) {
    this.joinKeys = joinKeys;
    if (joinKeys != null) {
      this.unparsed |= joinKeys.unparsed;
    }
  }

  public RumSourceSankeyQuery mode(RumSourceSankeyQueryMode mode) {
    this.mode = mode;
    this.unparsed |= !mode.isValid();
    return this;
  }

  /**
   * Display or operating mode.
   *
   * @return mode
   */
  @JsonProperty(JSON_PROPERTY_MODE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public RumSourceSankeyQueryMode getMode() {
    return mode;
  }

  public void setMode(RumSourceSankeyQueryMode mode) {
    if (!mode.isValid()) {
      this.unparsed = true;
    }
    this.mode = mode;
  }

  public RumSourceSankeyQuery numberOfSteps(Double numberOfSteps) {
    this.numberOfSteps = numberOfSteps;
    return this;
  }

  /**
   * Maximum number of steps after the source. Default is 5 in the backend.
   *
   * @return numberOfSteps
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NUMBER_OF_STEPS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Double getNumberOfSteps() {
    return numberOfSteps;
  }

  public void setNumberOfSteps(Double numberOfSteps) {
    this.numberOfSteps = numberOfSteps;
  }

  public RumSourceSankeyQuery occurrences(OccurrenceFilter occurrences) {
    this.occurrences = occurrences;
    this.unparsed |= occurrences.unparsed;
    return this;
  }

  /**
   * Occurrence Filter.
   *
   * @return occurrences
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OCCURRENCES)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OccurrenceFilter getOccurrences() {
    return occurrences;
  }

  public void setOccurrences(OccurrenceFilter occurrences) {
    this.occurrences = occurrences;
    if (occurrences != null) {
      this.unparsed |= occurrences.unparsed;
    }
  }

  public RumSourceSankeyQuery queryString(String queryString) {
    this.queryString = queryString;
    return this;
  }

  /**
   * Query string used to filter results.
   *
   * @return queryString
   */
  @JsonProperty(JSON_PROPERTY_QUERY_STRING)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getQueryString() {
    return queryString;
  }

  public void setQueryString(String queryString) {
    this.queryString = queryString;
  }

  public RumSourceSankeyQuery sampling(RumSourceSankeyQuerySampling sampling) {
    this.sampling = sampling;
    this.unparsed |= sampling.unparsed;
    return this;
  }

  /**
   * Rum Source Sankey Query Sampling.
   *
   * @return sampling
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SAMPLING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public RumSourceSankeyQuerySampling getSampling() {
    return sampling;
  }

  public void setSampling(RumSourceSankeyQuerySampling sampling) {
    this.sampling = sampling;
    if (sampling != null) {
      this.unparsed |= sampling.unparsed;
    }
  }

  public RumSourceSankeyQuery source(String source) {
    this.source = source;
    return this;
  }

  /**
   * Determines the start of the sankey
   *
   * @return source
   */
  @JsonProperty(JSON_PROPERTY_SOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getSource() {
    return source;
  }

  public void setSource(String source) {
    this.source = source;
  }

  public RumSourceSankeyQuery subqueryId(String subqueryId) {
    this.subqueryId = subqueryId;
    return this;
  }

  /**
   * Subquery id.
   *
   * @return subqueryId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SUBQUERY_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSubqueryId() {
    return subqueryId;
  }

  public void setSubqueryId(String subqueryId) {
    this.subqueryId = subqueryId;
  }

  /** Return true if this RumSourceSankeyQuery object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RumSourceSankeyQuery rumSourceSankeyQuery = (RumSourceSankeyQuery) o;
    return Objects.equals(this.audienceFilters, rumSourceSankeyQuery.audienceFilters)
        && Objects.equals(this.dataSource, rumSourceSankeyQuery.dataSource)
        && Objects.equals(this.entriesPerStep, rumSourceSankeyQuery.entriesPerStep)
        && Objects.equals(this.eventFilter, rumSourceSankeyQuery.eventFilter)
        && Objects.equals(this.joinKeys, rumSourceSankeyQuery.joinKeys)
        && Objects.equals(this.mode, rumSourceSankeyQuery.mode)
        && Objects.equals(this.numberOfSteps, rumSourceSankeyQuery.numberOfSteps)
        && Objects.equals(this.occurrences, rumSourceSankeyQuery.occurrences)
        && Objects.equals(this.queryString, rumSourceSankeyQuery.queryString)
        && Objects.equals(this.sampling, rumSourceSankeyQuery.sampling)
        && Objects.equals(this.source, rumSourceSankeyQuery.source)
        && Objects.equals(this.subqueryId, rumSourceSankeyQuery.subqueryId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        audienceFilters,
        dataSource,
        entriesPerStep,
        eventFilter,
        joinKeys,
        mode,
        numberOfSteps,
        occurrences,
        queryString,
        sampling,
        source,
        subqueryId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RumSourceSankeyQuery {\n");
    sb.append("    audienceFilters: ").append(toIndentedString(audienceFilters)).append("\n");
    sb.append("    dataSource: ").append(toIndentedString(dataSource)).append("\n");
    sb.append("    entriesPerStep: ").append(toIndentedString(entriesPerStep)).append("\n");
    sb.append("    eventFilter: ").append(toIndentedString(eventFilter)).append("\n");
    sb.append("    joinKeys: ").append(toIndentedString(joinKeys)).append("\n");
    sb.append("    mode: ").append(toIndentedString(mode)).append("\n");
    sb.append("    numberOfSteps: ").append(toIndentedString(numberOfSteps)).append("\n");
    sb.append("    occurrences: ").append(toIndentedString(occurrences)).append("\n");
    sb.append("    queryString: ").append(toIndentedString(queryString)).append("\n");
    sb.append("    sampling: ").append(toIndentedString(sampling)).append("\n");
    sb.append("    source: ").append(toIndentedString(source)).append("\n");
    sb.append("    subqueryId: ").append(toIndentedString(subqueryId)).append("\n");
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
