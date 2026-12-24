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

/** Product Analytics Cohort Query. */
@JsonPropertyOrder({
  ProductAnalyticsCohortQuery.JSON_PROPERTY_DATA_SOURCE,
  ProductAnalyticsCohortQuery.JSON_PROPERTY_DISPLAY_MODE,
  ProductAnalyticsCohortQuery.JSON_PROPERTY_INCLUSION_SEARCH,
  ProductAnalyticsCohortQuery.JSON_PROPERTY_RETURN_SEARCH,
  ProductAnalyticsCohortQuery.JSON_PROPERTY_SEGMENT_ID,
  ProductAnalyticsCohortQuery.JSON_PROPERTY_WINDOW_SIZE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ProductAnalyticsCohortQuery {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DATA_SOURCE = "data_source";
  private ProductAnalyticsCohortQueryDataSource dataSource;

  public static final String JSON_PROPERTY_DISPLAY_MODE = "display_mode";
  private DisplayMode displayMode;

  public static final String JSON_PROPERTY_INCLUSION_SEARCH = "inclusion_search";
  private String inclusionSearch;

  public static final String JSON_PROPERTY_RETURN_SEARCH = "return_search";
  private String returnSearch;

  public static final String JSON_PROPERTY_SEGMENT_ID = "segment_id";
  private String segmentId;

  public static final String JSON_PROPERTY_WINDOW_SIZE = "window_size";
  private CohortWindowSize windowSize;

  public ProductAnalyticsCohortQuery() {}

  @JsonCreator
  public ProductAnalyticsCohortQuery(
      @JsonProperty(required = true, value = JSON_PROPERTY_DATA_SOURCE)
          ProductAnalyticsCohortQueryDataSource dataSource,
      @JsonProperty(required = true, value = JSON_PROPERTY_DISPLAY_MODE) DisplayMode displayMode,
      @JsonProperty(required = true, value = JSON_PROPERTY_INCLUSION_SEARCH) String inclusionSearch,
      @JsonProperty(required = true, value = JSON_PROPERTY_RETURN_SEARCH) String returnSearch,
      @JsonProperty(required = true, value = JSON_PROPERTY_WINDOW_SIZE)
          CohortWindowSize windowSize) {
    this.dataSource = dataSource;
    this.unparsed |= !dataSource.isValid();
    this.displayMode = displayMode;
    this.unparsed |= !displayMode.isValid();
    this.inclusionSearch = inclusionSearch;
    this.returnSearch = returnSearch;
    this.windowSize = windowSize;
    this.unparsed |= !windowSize.isValid();
  }

  public ProductAnalyticsCohortQuery dataSource(ProductAnalyticsCohortQueryDataSource dataSource) {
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
  public ProductAnalyticsCohortQueryDataSource getDataSource() {
    return dataSource;
  }

  public void setDataSource(ProductAnalyticsCohortQueryDataSource dataSource) {
    if (!dataSource.isValid()) {
      this.unparsed = true;
    }
    this.dataSource = dataSource;
  }

  public ProductAnalyticsCohortQuery displayMode(DisplayMode displayMode) {
    this.displayMode = displayMode;
    this.unparsed |= !displayMode.isValid();
    return this;
  }

  /**
   * Determine which numeric value to display Absolute: the raw count of sessions as an integer
   * Percentage: The fraction of sessions relative to the first window in a cohort
   *
   * @return displayMode
   */
  @JsonProperty(JSON_PROPERTY_DISPLAY_MODE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public DisplayMode getDisplayMode() {
    return displayMode;
  }

  public void setDisplayMode(DisplayMode displayMode) {
    if (!displayMode.isValid()) {
      this.unparsed = true;
    }
    this.displayMode = displayMode;
  }

  public ProductAnalyticsCohortQuery inclusionSearch(String inclusionSearch) {
    this.inclusionSearch = inclusionSearch;
    return this;
  }

  /**
   * Inclusion search.
   *
   * @return inclusionSearch
   */
  @JsonProperty(JSON_PROPERTY_INCLUSION_SEARCH)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getInclusionSearch() {
    return inclusionSearch;
  }

  public void setInclusionSearch(String inclusionSearch) {
    this.inclusionSearch = inclusionSearch;
  }

  public ProductAnalyticsCohortQuery returnSearch(String returnSearch) {
    this.returnSearch = returnSearch;
    return this;
  }

  /**
   * Return search.
   *
   * @return returnSearch
   */
  @JsonProperty(JSON_PROPERTY_RETURN_SEARCH)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getReturnSearch() {
    return returnSearch;
  }

  public void setReturnSearch(String returnSearch) {
    this.returnSearch = returnSearch;
  }

  public ProductAnalyticsCohortQuery segmentId(String segmentId) {
    this.segmentId = segmentId;
    return this;
  }

  /**
   * Segment id.
   *
   * @return segmentId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SEGMENT_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getSegmentId() {
    return segmentId;
  }

  public void setSegmentId(String segmentId) {
    this.segmentId = segmentId;
  }

  public ProductAnalyticsCohortQuery windowSize(CohortWindowSize windowSize) {
    this.windowSize = windowSize;
    this.unparsed |= !windowSize.isValid();
    return this;
  }

  /**
   * Alignment behavior by window type: - month is calendar aligned (months are not uniformly sized
   * due to leap years, February, etc) - week is calendar aligned (starts on Monday), rather than
   * using the same weekday as today - days are calculated relative to midnight
   *
   * @return windowSize
   */
  @JsonProperty(JSON_PROPERTY_WINDOW_SIZE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public CohortWindowSize getWindowSize() {
    return windowSize;
  }

  public void setWindowSize(CohortWindowSize windowSize) {
    if (!windowSize.isValid()) {
      this.unparsed = true;
    }
    this.windowSize = windowSize;
  }

  /** Return true if this ProductAnalyticsCohortQuery object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ProductAnalyticsCohortQuery productAnalyticsCohortQuery = (ProductAnalyticsCohortQuery) o;
    return Objects.equals(this.dataSource, productAnalyticsCohortQuery.dataSource)
        && Objects.equals(this.displayMode, productAnalyticsCohortQuery.displayMode)
        && Objects.equals(this.inclusionSearch, productAnalyticsCohortQuery.inclusionSearch)
        && Objects.equals(this.returnSearch, productAnalyticsCohortQuery.returnSearch)
        && Objects.equals(this.segmentId, productAnalyticsCohortQuery.segmentId)
        && Objects.equals(this.windowSize, productAnalyticsCohortQuery.windowSize);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        dataSource, displayMode, inclusionSearch, returnSearch, segmentId, windowSize);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ProductAnalyticsCohortQuery {\n");
    sb.append("    dataSource: ").append(toIndentedString(dataSource)).append("\n");
    sb.append("    displayMode: ").append(toIndentedString(displayMode)).append("\n");
    sb.append("    inclusionSearch: ").append(toIndentedString(inclusionSearch)).append("\n");
    sb.append("    returnSearch: ").append(toIndentedString(returnSearch)).append("\n");
    sb.append("    segmentId: ").append(toIndentedString(segmentId)).append("\n");
    sb.append("    windowSize: ").append(toIndentedString(windowSize)).append("\n");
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
