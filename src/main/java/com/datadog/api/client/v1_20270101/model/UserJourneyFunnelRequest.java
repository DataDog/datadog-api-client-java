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

/** User Journey Funnel Request. */
@JsonPropertyOrder({
  UserJourneyFunnelRequest.JSON_PROPERTY_COMPARISON_SEGMENTS,
  UserJourneyFunnelRequest.JSON_PROPERTY_COMPARISON_TIME,
  UserJourneyFunnelRequest.JSON_PROPERTY_QUERY,
  UserJourneyFunnelRequest.JSON_PROPERTY_REQUEST_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class UserJourneyFunnelRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMPARISON_SEGMENTS = "comparison_segments";
  private List<String> comparisonSegments = null;

  public static final String JSON_PROPERTY_COMPARISON_TIME = "comparison_time";
  private ChangeDuration comparisonTime;

  public static final String JSON_PROPERTY_QUERY = "query";
  private UserJourneyFunnelQuery query;

  public static final String JSON_PROPERTY_REQUEST_TYPE = "request_type";
  private UserJourneyFunnelRequestRequestType requestType;

  public UserJourneyFunnelRequest() {}

  @JsonCreator
  public UserJourneyFunnelRequest(
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY) UserJourneyFunnelQuery query,
      @JsonProperty(required = true, value = JSON_PROPERTY_REQUEST_TYPE)
          UserJourneyFunnelRequestRequestType requestType) {
    this.query = query;
    this.unparsed |= query.unparsed;
    this.requestType = requestType;
    this.unparsed |= !requestType.isValid();
  }

  public UserJourneyFunnelRequest comparisonSegments(List<String> comparisonSegments) {
    this.comparisonSegments = comparisonSegments;
    return this;
  }

  public UserJourneyFunnelRequest addComparisonSegmentsItem(String comparisonSegmentsItem) {
    if (this.comparisonSegments == null) {
      this.comparisonSegments = new ArrayList<>();
    }
    this.comparisonSegments.add(comparisonSegmentsItem);
    return this;
  }

  /**
   * Segment IDs for comparison bars (one ID = one bar)
   *
   * @return comparisonSegments
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COMPARISON_SEGMENTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getComparisonSegments() {
    return comparisonSegments;
  }

  public void setComparisonSegments(List<String> comparisonSegments) {
    this.comparisonSegments = comparisonSegments;
  }

  public UserJourneyFunnelRequest comparisonTime(ChangeDuration comparisonTime) {
    this.comparisonTime = comparisonTime;
    this.unparsed |= comparisonTime.unparsed;
    return this;
  }

  /**
   * Specifies the duration of the comparison period used to retrieve past data. This defines how
   * far back in time the comparison should look.
   *
   * <p>If the <code>type</code> is set to <code>'custom_timeframe'</code>, then the <code>
   * custom_timeframe</code> field must also be provided to define the specific comparison range.
   *
   * @return comparisonTime
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_COMPARISON_TIME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ChangeDuration getComparisonTime() {
    return comparisonTime;
  }

  public void setComparisonTime(ChangeDuration comparisonTime) {
    this.comparisonTime = comparisonTime;
    if (comparisonTime != null) {
      this.unparsed |= comparisonTime.unparsed;
    }
  }

  public UserJourneyFunnelRequest query(UserJourneyFunnelQuery query) {
    this.query = query;
    this.unparsed |= query.unparsed;
    return this;
  }

  /**
   * User Journey Funnel Query.
   *
   * @return query
   */
  @JsonProperty(JSON_PROPERTY_QUERY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UserJourneyFunnelQuery getQuery() {
    return query;
  }

  public void setQuery(UserJourneyFunnelQuery query) {
    this.query = query;
    if (query != null) {
      this.unparsed |= query.unparsed;
    }
  }

  public UserJourneyFunnelRequest requestType(UserJourneyFunnelRequestRequestType requestType) {
    this.requestType = requestType;
    this.unparsed |= !requestType.isValid();
    return this;
  }

  /**
   * Request type discriminator.
   *
   * @return requestType
   */
  @JsonProperty(JSON_PROPERTY_REQUEST_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UserJourneyFunnelRequestRequestType getRequestType() {
    return requestType;
  }

  public void setRequestType(UserJourneyFunnelRequestRequestType requestType) {
    if (!requestType.isValid()) {
      this.unparsed = true;
    }
    this.requestType = requestType;
  }

  /** Return true if this UserJourneyFunnelRequest object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UserJourneyFunnelRequest userJourneyFunnelRequest = (UserJourneyFunnelRequest) o;
    return Objects.equals(this.comparisonSegments, userJourneyFunnelRequest.comparisonSegments)
        && Objects.equals(this.comparisonTime, userJourneyFunnelRequest.comparisonTime)
        && Objects.equals(this.query, userJourneyFunnelRequest.query)
        && Objects.equals(this.requestType, userJourneyFunnelRequest.requestType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(comparisonSegments, comparisonTime, query, requestType);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UserJourneyFunnelRequest {\n");
    sb.append("    comparisonSegments: ").append(toIndentedString(comparisonSegments)).append("\n");
    sb.append("    comparisonTime: ").append(toIndentedString(comparisonTime)).append("\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
    sb.append("    requestType: ").append(toIndentedString(requestType)).append("\n");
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
