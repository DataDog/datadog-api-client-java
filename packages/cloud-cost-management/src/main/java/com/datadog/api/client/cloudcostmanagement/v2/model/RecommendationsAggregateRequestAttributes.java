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

/** The recommendations to aggregate, and what to compute over them. */
@JsonPropertyOrder({
  RecommendationsAggregateRequestAttributes.JSON_PROPERTY_COMPUTES,
  RecommendationsAggregateRequestAttributes.JSON_PROPERTY_FILTER,
  RecommendationsAggregateRequestAttributes.JSON_PROPERTY_FROM,
  RecommendationsAggregateRequestAttributes.JSON_PROPERTY_GROUP_BY,
  RecommendationsAggregateRequestAttributes.JSON_PROPERTY_SCOPE,
  RecommendationsAggregateRequestAttributes.JSON_PROPERTY_TO,
  RecommendationsAggregateRequestAttributes.JSON_PROPERTY_VIEW
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RecommendationsAggregateRequestAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_COMPUTES = "computes";
  private List<RecommendationsAggregateCompute> computes = new ArrayList<>();

  public static final String JSON_PROPERTY_FILTER = "filter";
  private String filter = "*";

  public static final String JSON_PROPERTY_FROM = "from";
  private String from;

  public static final String JSON_PROPERTY_GROUP_BY = "group_by";
  private List<RecommendationsAggregateGroupBy> groupBy = null;

  public static final String JSON_PROPERTY_SCOPE = "scope";
  private RecommendationsFilterRequestScope scope;

  public static final String JSON_PROPERTY_TO = "to";
  private String to;

  public static final String JSON_PROPERTY_VIEW = "view";
  private String view;

  public RecommendationsAggregateRequestAttributes() {}

  @JsonCreator
  public RecommendationsAggregateRequestAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_COMPUTES)
          List<RecommendationsAggregateCompute> computes) {
    this.computes = computes;
    for (RecommendationsAggregateCompute item : computes) {
      this.unparsed |= item.unparsed;
    }
  }

  public RecommendationsAggregateRequestAttributes computes(
      List<RecommendationsAggregateCompute> computes) {
    this.computes = computes;
    for (RecommendationsAggregateCompute item : computes) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public RecommendationsAggregateRequestAttributes addComputesItem(
      RecommendationsAggregateCompute computesItem) {
    this.computes.add(computesItem);
    this.unparsed |= computesItem.unparsed;
    return this;
  }

  /**
   * Values to compute for each bucket. At least one is required, and at most 10 are supported.
   *
   * @return computes
   */
  @JsonProperty(JSON_PROPERTY_COMPUTES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<RecommendationsAggregateCompute> getComputes() {
    return computes;
  }

  public void setComputes(List<RecommendationsAggregateCompute> computes) {
    this.computes = computes;
    if (computes != null) {
      for (RecommendationsAggregateCompute item : computes) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public RecommendationsAggregateRequestAttributes filter(String filter) {
    this.filter = filter;
    return this;
  }

  /**
   * Filter expression selecting the recommendations, as in <code>SearchCostRecommendations</code>.
   *
   * @return filter
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FILTER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getFilter() {
    return filter;
  }

  public void setFilter(String filter) {
    this.filter = filter;
  }

  public RecommendationsAggregateRequestAttributes from(String from) {
    this.from = from;
    return this;
  }

  /**
   * Start of the time range to read, inclusive. Accepts an ISO 8601 date and time (for example,
   * <code>2026-11-30T12:00:00Z</code>; a time without an offset is UTC), a date (<code>2026-11-30
   * </code>, read as 00:00 UTC), a Unix timestamp, or date math. A number is a Unix timestamp in
   * seconds when that is at most 10 years after the current time, and in milliseconds otherwise.
   * Date math starts from <code>now</code>, or from a timestamp followed by <code>||</code> (for
   * example, <code>2026-11-30||+12h</code>), and applies any number of <code>+</code> or <code>-
   * </code> steps (for example, <code>now-7d</code>) and <code>/</code> rounding steps (for
   * example, <code>now/d</code>), with the units <code>y</code>, <code>M</code>, <code>w</code>,
   * <code>d</code>, <code>h</code> or <code>H</code> (hours), <code>m</code>, <code>s</code>, and
   * <code>ms</code>. A step number is at most 2147483647, and smaller limits apply to some units.
   * Rounding moves <code>from</code> back to the start of the unit. Times are resolved to the
   * millisecond: a fractional time rounds up to the next millisecond, and <code>meta.window</code>
   * shows the rounded range read. Times before 1970 or after 9999 are rejected. Defaults to 1 day
   * before <code>to</code>. A 1-day range holds exactly one generation, so leave out both <code>
   * from</code> and <code>to</code> to aggregate the current recommendations.
   *
   * @return from
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FROM)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getFrom() {
    return from;
  }

  public void setFrom(String from) {
    this.from = from;
  }

  public RecommendationsAggregateRequestAttributes groupBy(
      List<RecommendationsAggregateGroupBy> groupBy) {
    this.groupBy = groupBy;
    if (groupBy != null) {
      for (RecommendationsAggregateGroupBy item : groupBy) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public RecommendationsAggregateRequestAttributes addGroupByItem(
      RecommendationsAggregateGroupBy groupByItem) {
    if (this.groupBy == null) {
      this.groupBy = new ArrayList<>();
    }
    this.groupBy.add(groupByItem);
    this.unparsed |= groupByItem.unparsed;
    return this;
  }

  /**
   * Fields to group by, outermost first. Each bucket has one value per field. Without <code>
   * group_by</code>, the response has one bucket, or one per currency with a monetary compute, and
   * none when no recommendations match.
   *
   * @return groupBy
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_GROUP_BY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<RecommendationsAggregateGroupBy> getGroupBy() {
    return groupBy;
  }

  public void setGroupBy(List<RecommendationsAggregateGroupBy> groupBy) {
    this.groupBy = groupBy;
    if (groupBy != null) {
      for (RecommendationsAggregateGroupBy item : groupBy) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public RecommendationsAggregateRequestAttributes scope(RecommendationsFilterRequestScope scope) {
    this.scope = scope;
    this.unparsed |= !scope.isValid();
    return this;
  }

  /**
   * Recommendations scope. Defaults to <code>ccm</code>; use <code>experiment</code> for
   * experimental recommendations or <code>*</code> for both. An empty value is treated as <code>ccm
   * </code>.
   *
   * @return scope
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SCOPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public RecommendationsFilterRequestScope getScope() {
    return scope;
  }

  public void setScope(RecommendationsFilterRequestScope scope) {
    if (!scope.isValid()) {
      this.unparsed = true;
    }
    this.scope = scope;
  }

  public RecommendationsAggregateRequestAttributes to(String to) {
    this.to = to;
    return this;
  }

  /**
   * End of the time range to read, exclusive, in the same formats as <code>from</code>. Rounding
   * moves <code>to</code> forward to the end of the unit. Defaults to now. <code>from</code> must
   * be before <code>to</code>. A range that holds no whole millisecond or no generation returns no
   * buckets, with every compute in <code>missing_computes</code>.
   *
   * @return to
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TO)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTo() {
    return to;
  }

  public void setTo(String to) {
    this.to = to;
  }

  public RecommendationsAggregateRequestAttributes view(String view) {
    this.view = view;
    return this;
  }

  /**
   * Status view to aggregate: <code>all</code>, <code>active</code> (not dismissed), <code>
   * dismissed</code>, <code>open</code>, <code>in-progress</code>, or <code>completed</code>.
   * Defaults to <code>all</code>.
   *
   * @return view
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VIEW)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getView() {
    return view;
  }

  public void setView(String view) {
    this.view = view;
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
   * @return RecommendationsAggregateRequestAttributes
   */
  @JsonAnySetter
  public RecommendationsAggregateRequestAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RecommendationsAggregateRequestAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RecommendationsAggregateRequestAttributes recommendationsAggregateRequestAttributes =
        (RecommendationsAggregateRequestAttributes) o;
    return Objects.equals(this.computes, recommendationsAggregateRequestAttributes.computes)
        && Objects.equals(this.filter, recommendationsAggregateRequestAttributes.filter)
        && Objects.equals(this.from, recommendationsAggregateRequestAttributes.from)
        && Objects.equals(this.groupBy, recommendationsAggregateRequestAttributes.groupBy)
        && Objects.equals(this.scope, recommendationsAggregateRequestAttributes.scope)
        && Objects.equals(this.to, recommendationsAggregateRequestAttributes.to)
        && Objects.equals(this.view, recommendationsAggregateRequestAttributes.view)
        && Objects.equals(
            this.additionalProperties,
            recommendationsAggregateRequestAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(computes, filter, from, groupBy, scope, to, view, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RecommendationsAggregateRequestAttributes {\n");
    sb.append("    computes: ").append(toIndentedString(computes)).append("\n");
    sb.append("    filter: ").append(toIndentedString(filter)).append("\n");
    sb.append("    from: ").append(toIndentedString(from)).append("\n");
    sb.append("    groupBy: ").append(toIndentedString(groupBy)).append("\n");
    sb.append("    scope: ").append(toIndentedString(scope)).append("\n");
    sb.append("    to: ").append(toIndentedString(to)).append("\n");
    sb.append("    view: ").append(toIndentedString(view)).append("\n");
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
