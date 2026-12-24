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

/** When only the target is set, we can customize the number of steps of the sankey. */
@JsonPropertyOrder({
  RumTargetSankeyQuery.JSON_PROPERTY_AUDIENCE_FILTERS,
  RumTargetSankeyQuery.JSON_PROPERTY_DATA_SOURCE,
  RumTargetSankeyQuery.JSON_PROPERTY_ENTRIES_PER_STEP,
  RumTargetSankeyQuery.JSON_PROPERTY_EVENT_FILTER,
  RumTargetSankeyQuery.JSON_PROPERTY_JOIN_KEYS,
  RumTargetSankeyQuery.JSON_PROPERTY_MODE,
  RumTargetSankeyQuery.JSON_PROPERTY_NUMBER_OF_STEPS,
  RumTargetSankeyQuery.JSON_PROPERTY_OCCURRENCES,
  RumTargetSankeyQuery.JSON_PROPERTY_QUERY_STRING,
  RumTargetSankeyQuery.JSON_PROPERTY_SAMPLING,
  RumTargetSankeyQuery.JSON_PROPERTY_SUBQUERY_ID,
  RumTargetSankeyQuery.JSON_PROPERTY_TARGET
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RumTargetSankeyQuery {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AUDIENCE_FILTERS = "audience_filters";
  private AudienceFilters audienceFilters;

  public static final String JSON_PROPERTY_DATA_SOURCE = "data_source";
  private RumTargetSankeyQueryDataSource dataSource;

  public static final String JSON_PROPERTY_ENTRIES_PER_STEP = "entries_per_step";
  private Double entriesPerStep;

  public static final String JSON_PROPERTY_EVENT_FILTER = "event_filter";
  private String eventFilter;

  public static final String JSON_PROPERTY_JOIN_KEYS = "join_keys";
  private RumTargetSankeyQueryJoinKeys joinKeys;

  public static final String JSON_PROPERTY_MODE = "mode";
  private RumTargetSankeyQueryMode mode;

  public static final String JSON_PROPERTY_NUMBER_OF_STEPS = "number_of_steps";
  private Double numberOfSteps;

  public static final String JSON_PROPERTY_OCCURRENCES = "occurrences";
  private OccurrenceFilter occurrences;

  public static final String JSON_PROPERTY_QUERY_STRING = "query_string";
  private String queryString;

  public static final String JSON_PROPERTY_SAMPLING = "sampling";
  private RumTargetSankeyQuerySampling sampling;

  public static final String JSON_PROPERTY_SUBQUERY_ID = "subquery_id";
  private String subqueryId;

  public static final String JSON_PROPERTY_TARGET = "target";
  private String target;

  public RumTargetSankeyQuery() {}

  @JsonCreator
  public RumTargetSankeyQuery(
      @JsonProperty(required = true, value = JSON_PROPERTY_DATA_SOURCE)
          RumTargetSankeyQueryDataSource dataSource,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODE) RumTargetSankeyQueryMode mode,
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY_STRING) String queryString,
      @JsonProperty(required = true, value = JSON_PROPERTY_TARGET) String target) {
    this.dataSource = dataSource;
    this.unparsed |= !dataSource.isValid();
    this.mode = mode;
    this.unparsed |= !mode.isValid();
    this.queryString = queryString;
    this.target = target;
  }

  public RumTargetSankeyQuery audienceFilters(AudienceFilters audienceFilters) {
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

  public RumTargetSankeyQuery dataSource(RumTargetSankeyQueryDataSource dataSource) {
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
  public RumTargetSankeyQueryDataSource getDataSource() {
    return dataSource;
  }

  public void setDataSource(RumTargetSankeyQueryDataSource dataSource) {
    if (!dataSource.isValid()) {
      this.unparsed = true;
    }
    this.dataSource = dataSource;
  }

  public RumTargetSankeyQuery entriesPerStep(Double entriesPerStep) {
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

  public RumTargetSankeyQuery eventFilter(String eventFilter) {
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

  public RumTargetSankeyQuery joinKeys(RumTargetSankeyQueryJoinKeys joinKeys) {
    this.joinKeys = joinKeys;
    this.unparsed |= joinKeys.unparsed;
    return this;
  }

  /**
   * Rum Target Sankey Query Join Keys.
   *
   * @return joinKeys
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_JOIN_KEYS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public RumTargetSankeyQueryJoinKeys getJoinKeys() {
    return joinKeys;
  }

  public void setJoinKeys(RumTargetSankeyQueryJoinKeys joinKeys) {
    this.joinKeys = joinKeys;
    if (joinKeys != null) {
      this.unparsed |= joinKeys.unparsed;
    }
  }

  public RumTargetSankeyQuery mode(RumTargetSankeyQueryMode mode) {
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
  public RumTargetSankeyQueryMode getMode() {
    return mode;
  }

  public void setMode(RumTargetSankeyQueryMode mode) {
    if (!mode.isValid()) {
      this.unparsed = true;
    }
    this.mode = mode;
  }

  public RumTargetSankeyQuery numberOfSteps(Double numberOfSteps) {
    this.numberOfSteps = numberOfSteps;
    return this;
  }

  /**
   * Maximum number of steps before the target. Default is 5 in the backend.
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

  public RumTargetSankeyQuery occurrences(OccurrenceFilter occurrences) {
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

  public RumTargetSankeyQuery queryString(String queryString) {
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

  public RumTargetSankeyQuery sampling(RumTargetSankeyQuerySampling sampling) {
    this.sampling = sampling;
    this.unparsed |= sampling.unparsed;
    return this;
  }

  /**
   * Rum Target Sankey Query Sampling.
   *
   * @return sampling
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SAMPLING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public RumTargetSankeyQuerySampling getSampling() {
    return sampling;
  }

  public void setSampling(RumTargetSankeyQuerySampling sampling) {
    this.sampling = sampling;
    if (sampling != null) {
      this.unparsed |= sampling.unparsed;
    }
  }

  public RumTargetSankeyQuery subqueryId(String subqueryId) {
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

  public RumTargetSankeyQuery target(String target) {
    this.target = target;
    return this;
  }

  /**
   * Determines the end of the sankey
   *
   * @return target
   */
  @JsonProperty(JSON_PROPERTY_TARGET)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getTarget() {
    return target;
  }

  public void setTarget(String target) {
    this.target = target;
  }

  /** Return true if this RumTargetSankeyQuery object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RumTargetSankeyQuery rumTargetSankeyQuery = (RumTargetSankeyQuery) o;
    return Objects.equals(this.audienceFilters, rumTargetSankeyQuery.audienceFilters)
        && Objects.equals(this.dataSource, rumTargetSankeyQuery.dataSource)
        && Objects.equals(this.entriesPerStep, rumTargetSankeyQuery.entriesPerStep)
        && Objects.equals(this.eventFilter, rumTargetSankeyQuery.eventFilter)
        && Objects.equals(this.joinKeys, rumTargetSankeyQuery.joinKeys)
        && Objects.equals(this.mode, rumTargetSankeyQuery.mode)
        && Objects.equals(this.numberOfSteps, rumTargetSankeyQuery.numberOfSteps)
        && Objects.equals(this.occurrences, rumTargetSankeyQuery.occurrences)
        && Objects.equals(this.queryString, rumTargetSankeyQuery.queryString)
        && Objects.equals(this.sampling, rumTargetSankeyQuery.sampling)
        && Objects.equals(this.subqueryId, rumTargetSankeyQuery.subqueryId)
        && Objects.equals(this.target, rumTargetSankeyQuery.target);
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
        subqueryId,
        target);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RumTargetSankeyQuery {\n");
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
    sb.append("    subqueryId: ").append(toIndentedString(subqueryId)).append("\n");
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
