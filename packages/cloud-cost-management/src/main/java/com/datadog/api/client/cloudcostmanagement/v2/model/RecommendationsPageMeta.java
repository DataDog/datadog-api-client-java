/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.cloudcostmanagement.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Top-level JSON:API meta object for paginated cost recommendation responses. */
@JsonPropertyOrder({
  RecommendationsPageMeta.JSON_PROPERTY_PAGE,
  RecommendationsPageMeta.JSON_PROPERTY_VIEW,
  RecommendationsPageMeta.JSON_PROPERTY_WINDOW
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RecommendationsPageMeta {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_PAGE = "page";
  private RecommendationsPageMetaPage page;

  public static final String JSON_PROPERTY_VIEW = "view";
  private String view;

  public static final String JSON_PROPERTY_WINDOW = "window";
  private CostRecommendationWindow window;

  public RecommendationsPageMeta page(RecommendationsPageMetaPage page) {
    this.page = page;
    this.unparsed |= page.unparsed;
    return this;
  }

  /**
   * Pagination metadata for a page of cost recommendations.
   *
   * @return page
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PAGE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public RecommendationsPageMetaPage getPage() {
    return page;
  }

  public void setPage(RecommendationsPageMetaPage page) {
    this.page = page;
    if (page != null) {
      this.unparsed |= page.unparsed;
    }
  }

  public RecommendationsPageMeta view(String view) {
    this.view = view;
    return this;
  }

  /**
   * The status view applied to the recommendations.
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

  public RecommendationsPageMeta window(CostRecommendationWindow window) {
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
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_WINDOW)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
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
   * @return RecommendationsPageMeta
   */
  @JsonAnySetter
  public RecommendationsPageMeta putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RecommendationsPageMeta object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RecommendationsPageMeta recommendationsPageMeta = (RecommendationsPageMeta) o;
    return Objects.equals(this.page, recommendationsPageMeta.page)
        && Objects.equals(this.view, recommendationsPageMeta.view)
        && Objects.equals(this.window, recommendationsPageMeta.window)
        && Objects.equals(this.additionalProperties, recommendationsPageMeta.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(page, view, window, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RecommendationsPageMeta {\n");
    sb.append("    page: ").append(toIndentedString(page)).append("\n");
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
