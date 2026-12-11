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

/** Metadata about the aggregation. */
@JsonPropertyOrder({
  RecommendationsAggregateResponseMeta.JSON_PROPERTY_APPROXIMATE,
  RecommendationsAggregateResponseMeta.JSON_PROPERTY_MISSING_COMPUTES,
  RecommendationsAggregateResponseMeta.JSON_PROPERTY_RECENTLY_CHANGED,
  RecommendationsAggregateResponseMeta.JSON_PROPERTY_VIEW,
  RecommendationsAggregateResponseMeta.JSON_PROPERTY_WINDOW
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RecommendationsAggregateResponseMeta {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_APPROXIMATE = "approximate";
  private Boolean approximate;

  public static final String JSON_PROPERTY_MISSING_COMPUTES = "missing_computes";
  private List<String> missingComputes = new ArrayList<>();

  public static final String JSON_PROPERTY_RECENTLY_CHANGED = "recently_changed";
  private Long recentlyChanged;

  public static final String JSON_PROPERTY_VIEW = "view";
  private String view;

  public static final String JSON_PROPERTY_WINDOW = "window";
  private CostRecommendationWindow window;

  public RecommendationsAggregateResponseMeta() {}

  @JsonCreator
  public RecommendationsAggregateResponseMeta(
      @JsonProperty(required = true, value = JSON_PROPERTY_APPROXIMATE) Boolean approximate,
      @JsonProperty(required = true, value = JSON_PROPERTY_MISSING_COMPUTES)
          List<String> missingComputes,
      @JsonProperty(required = true, value = JSON_PROPERTY_RECENTLY_CHANGED) Long recentlyChanged,
      @JsonProperty(required = true, value = JSON_PROPERTY_VIEW) String view,
      @JsonProperty(required = true, value = JSON_PROPERTY_WINDOW)
          CostRecommendationWindow window) {
    this.approximate = approximate;
    this.missingComputes = missingComputes;
    this.recentlyChanged = recentlyChanged;
    this.view = view;
    this.window = window;
    this.unparsed |= window.unparsed;
  }

  public RecommendationsAggregateResponseMeta approximate(Boolean approximate) {
    this.approximate = approximate;
    return this;
  }

  /**
   * True when some buckets were dropped while aggregating, so values and the choice of top buckets
   * may be approximate.
   *
   * @return approximate
   */
  @JsonProperty(JSON_PROPERTY_APPROXIMATE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getApproximate() {
    return approximate;
  }

  public void setApproximate(Boolean approximate) {
    this.approximate = approximate;
  }

  public RecommendationsAggregateResponseMeta missingComputes(List<String> missingComputes) {
    this.missingComputes = missingComputes;
    return this;
  }

  public RecommendationsAggregateResponseMeta addMissingComputesItem(String missingComputesItem) {
    this.missingComputes.add(missingComputesItem);
    return this;
  }

  /**
   * Outputs of computes that have no value in any bucket.
   *
   * @return missingComputes
   */
  @JsonProperty(JSON_PROPERTY_MISSING_COMPUTES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getMissingComputes() {
    return missingComputes;
  }

  public void setMissingComputes(List<String> missingComputes) {
    this.missingComputes = missingComputes;
  }

  public RecommendationsAggregateResponseMeta recentlyChanged(Long recentlyChanged) {
    this.recentlyChanged = recentlyChanged;
    return this;
  }

  /**
   * Number of recommendations matching the filter whose status changed in the last few minutes, for
   * example through a dismissal or a work item update. The buckets use the recorded status, which
   * can lag by up to about 3 minutes, so up to this many recommendations may be counted under their
   * previous status. <code>0</code> means the buckets agree with the live status. Always <code>0
   * </code> when the time range doesn't include the latest generation. When <code>filter</code>
   * mentions status, dismissal, or work item attributes (text containing <code>status</code>,
   * <code>dismiss</code>, or <code>work_item</code>, such as <code>@status</code> or <code>
   * @is_dismissed</code>), the filter isn't applied to this count, which then covers every recently
   * changed recommendation in the latest generation of the time range, so it is an upper bound.
   *
   * @return recentlyChanged
   */
  @JsonProperty(JSON_PROPERTY_RECENTLY_CHANGED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getRecentlyChanged() {
    return recentlyChanged;
  }

  public void setRecentlyChanged(Long recentlyChanged) {
    this.recentlyChanged = recentlyChanged;
  }

  public RecommendationsAggregateResponseMeta view(String view) {
    this.view = view;
    return this;
  }

  /**
   * The status view applied to the recommendations.
   *
   * @return view
   */
  @JsonProperty(JSON_PROPERTY_VIEW)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getView() {
    return view;
  }

  public void setView(String view) {
    this.view = view;
  }

  public RecommendationsAggregateResponseMeta window(CostRecommendationWindow window) {
    this.window = window;
    this.unparsed |= window.unparsed;
    return this;
  }

  /**
   * The time range read: the request's <code>from</code> and <code>to</code> resolved to the
   * millisecond (a fractional time rounds up), or their defaults. The range includes the events
   * with <code>from</code> &lt;= timestamp &lt; <code>to</code>.
   *
   * @return window
   */
  @JsonProperty(JSON_PROPERTY_WINDOW)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public CostRecommendationWindow getWindow() {
    return window;
  }

  public void setWindow(CostRecommendationWindow window) {
    this.window = window;
    if (window != null) {
      this.unparsed |= window.unparsed;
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
   * @return RecommendationsAggregateResponseMeta
   */
  @JsonAnySetter
  public RecommendationsAggregateResponseMeta putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RecommendationsAggregateResponseMeta object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RecommendationsAggregateResponseMeta recommendationsAggregateResponseMeta =
        (RecommendationsAggregateResponseMeta) o;
    return Objects.equals(this.approximate, recommendationsAggregateResponseMeta.approximate)
        && Objects.equals(
            this.missingComputes, recommendationsAggregateResponseMeta.missingComputes)
        && Objects.equals(
            this.recentlyChanged, recommendationsAggregateResponseMeta.recentlyChanged)
        && Objects.equals(this.view, recommendationsAggregateResponseMeta.view)
        && Objects.equals(this.window, recommendationsAggregateResponseMeta.window)
        && Objects.equals(
            this.additionalProperties, recommendationsAggregateResponseMeta.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        approximate, missingComputes, recentlyChanged, view, window, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RecommendationsAggregateResponseMeta {\n");
    sb.append("    approximate: ").append(toIndentedString(approximate)).append("\n");
    sb.append("    missingComputes: ").append(toIndentedString(missingComputes)).append("\n");
    sb.append("    recentlyChanged: ").append(toIndentedString(recentlyChanged)).append("\n");
    sb.append("    view: ").append(toIndentedString(view)).append("\n");
    sb.append("    window: ").append(toIndentedString(window)).append("\n");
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
