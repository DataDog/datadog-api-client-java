/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Attributes used to filter and sort cost recommendations. */
@JsonPropertyOrder({
  RecommendationsFilterRequestDataAttributes.JSON_PROPERTY_EXTRA_FIELDS,
  RecommendationsFilterRequestDataAttributes.JSON_PROPERTY_FILTER,
  RecommendationsFilterRequestDataAttributes.JSON_PROPERTY_FROM,
  RecommendationsFilterRequestDataAttributes.JSON_PROPERTY_PROJECTION,
  RecommendationsFilterRequestDataAttributes.JSON_PROPERTY_SCOPE,
  RecommendationsFilterRequestDataAttributes.JSON_PROPERTY_SORT,
  RecommendationsFilterRequestDataAttributes.JSON_PROPERTY_TO,
  RecommendationsFilterRequestDataAttributes.JSON_PROPERTY_VIEW
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RecommendationsFilterRequestDataAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_EXTRA_FIELDS = "extra_fields";
  private List<String> extraFields = null;

  public static final String JSON_PROPERTY_FILTER = "filter";
  private String filter;

  public static final String JSON_PROPERTY_FROM = "from";
  private String from;

  public static final String JSON_PROPERTY_PROJECTION = "projection";
  private List<String> projection = null;

  public static final String JSON_PROPERTY_SCOPE = "scope";
  private RecommendationsFilterRequestScope scope;

  public static final String JSON_PROPERTY_SORT = "sort";
  private List<RecommendationsFilterRequestSortItems> sort = null;

  public static final String JSON_PROPERTY_TO = "to";
  private String to;

  public static final String JSON_PROPERTY_VIEW = "view";
  private String view;

  public RecommendationsFilterRequestDataAttributes extraFields(List<String> extraFields) {
    this.extraFields = extraFields;
    return this;
  }

  public RecommendationsFilterRequestDataAttributes addExtraFieldsItem(String extraFieldsItem) {
    if (this.extraFields == null) {
      this.extraFields = new ArrayList<>();
    }
    this.extraFields.add(extraFieldsItem);
    return this;
  }

  /**
   * Additional fields to return from the recommendation event's custom attributes, selected by
   * dotted paths such as <code>tags.env</code> or wildcard patterns such as <code>*target*</code>.
   * Arrays are traversed without indexes. Matched objects and arrays are returned whole. A maximum
   * of 256 selectors can be requested. Selectors that match nothing return no field. Deprecated:
   * use <code>projection</code>, which keeps the structure of the selected fields. A request can't
   * have both <code>extra_fields</code> and <code>projection</code>.
   *
   * @return extraFields
   * @deprecated
   */
  @Deprecated
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXTRA_FIELDS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getExtraFields() {
    return extraFields;
  }

  @Deprecated
  public void setExtraFields(List<String> extraFields) {
    this.extraFields = extraFields;
  }

  public RecommendationsFilterRequestDataAttributes filter(String filter) {
    this.filter = filter;
    return this;
  }

  /**
   * Filter expression applied to the recommendations. When supplied, this attribute overrides
   * <code>data.id</code>, including when empty. When omitted, <code>data.id</code> is used. If the
   * resulting filter is empty, it defaults to <code>*</code>. Scope, view, and pagination still
   * apply.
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

  public RecommendationsFilterRequestDataAttributes from(String from) {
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
   * from</code> and <code>to</code> to read the current recommendations.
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

  public RecommendationsFilterRequestDataAttributes projection(List<String> projection) {
    this.projection = projection;
    return this;
  }

  public RecommendationsFilterRequestDataAttributes addProjectionItem(String projectionItem) {
    if (this.projection == null) {
      this.projection = new ArrayList<>();
    }
    this.projection.add(projectionItem);
    return this;
  }

  /**
   * Parts of each recommendation event to return in the <code>custom</code> and <code>tag</code>
   * attributes. <code>@a.b</code> selects the attribute <code>a.b</code>, returned in <code>
   * custom.a.b</code>; a bare <code>a</code> selects the tag <code>a</code>, returned in <code>
   * tag.a</code>. A <code>*</code> matches any characters within one path segment or tag key, for
   * example <code>@actions.*_state</code>. Selected parts keep the event's structure and JSON
   * types: arrays stay arrays, with only the selected fields in each element, and a path that ends
   * on an object returns the whole object. The other attributes are still returned. A maximum of
   * 256 paths can be requested. A request can't have both <code>projection</code> and <code>
   * extra_fields</code>.
   *
   * <p>The default paths <code>@code_location.file_path</code>, <code>@actions.recommender.id
   * </code>, <code>@actions.ccm_work_item.id</code>, <code>@actions.ccm_work_item.key</code>, and
   * <code>@actions.ccm_work_item.status</code> are always added to the request's paths, so each
   * result shows the file that defines the resource, when known, and its actions' Cloud Cost
   * Management work items. Add paths for more fields, for example <code>@code_location.*</code>,
   * <code>@actions.ccm_work_item.updated_at</code>, or <code>@actions.ccm_work_item.*</code>. An
   * action without a work item still returns its <code>recommender.id</code>, so the actions stay
   * aligned with the event's <code>actions</code>.
   *
   * @return projection
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_PROJECTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getProjection() {
    return projection;
  }

  public void setProjection(List<String> projection) {
    this.projection = projection;
  }

  public RecommendationsFilterRequestDataAttributes scope(RecommendationsFilterRequestScope scope) {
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

  public RecommendationsFilterRequestDataAttributes sort(
      List<RecommendationsFilterRequestSortItems> sort) {
    this.sort = sort;
    if (sort != null) {
      for (RecommendationsFilterRequestSortItems item : sort) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public RecommendationsFilterRequestDataAttributes addSortItem(
      RecommendationsFilterRequestSortItems sortItem) {
    if (this.sort == null) {
      this.sort = new ArrayList<>();
    }
    this.sort.add(sortItem);
    this.unparsed |= sortItem.unparsed;
    return this;
  }

  /**
   * Ordered list of sort clauses applied to the result set.
   *
   * @return sort
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SORT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<RecommendationsFilterRequestSortItems> getSort() {
    return sort;
  }

  public void setSort(List<RecommendationsFilterRequestSortItems> sort) {
    this.sort = sort;
    if (sort != null) {
      for (RecommendationsFilterRequestSortItems item : sort) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public RecommendationsFilterRequestDataAttributes to(String to) {
    this.to = to;
    return this;
  }

  /**
   * End of the time range to read, exclusive, in the same formats as <code>from</code>. Rounding
   * moves <code>to</code> forward to the end of the unit. Defaults to now. <code>from</code> must
   * be before <code>to</code>. A range that holds no whole millisecond or no generation returns no
   * recommendations.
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

  public RecommendationsFilterRequestDataAttributes view(String view) {
    this.view = view;
    return this;
  }

  /**
   * Status view to return: <code>all</code>, <code>active</code> (not dismissed), <code>dismissed
   * </code>, <code>open</code>, <code>in-progress</code>, or <code>completed</code>. Defaults to
   * <code>all</code>, which returns recommendations in every status. Unless the time range holds
   * only the latest generation, rows match on their stored status.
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
   * @return RecommendationsFilterRequestDataAttributes
   */
  @JsonAnySetter
  public RecommendationsFilterRequestDataAttributes putAdditionalProperty(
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

  /** Return true if this RecommendationsFilterRequestDataAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RecommendationsFilterRequestDataAttributes recommendationsFilterRequestDataAttributes =
        (RecommendationsFilterRequestDataAttributes) o;
    return Objects.equals(this.extraFields, recommendationsFilterRequestDataAttributes.extraFields)
        && Objects.equals(this.filter, recommendationsFilterRequestDataAttributes.filter)
        && Objects.equals(this.from, recommendationsFilterRequestDataAttributes.from)
        && Objects.equals(this.projection, recommendationsFilterRequestDataAttributes.projection)
        && Objects.equals(this.scope, recommendationsFilterRequestDataAttributes.scope)
        && Objects.equals(this.sort, recommendationsFilterRequestDataAttributes.sort)
        && Objects.equals(this.to, recommendationsFilterRequestDataAttributes.to)
        && Objects.equals(this.view, recommendationsFilterRequestDataAttributes.view)
        && Objects.equals(
            this.additionalProperties,
            recommendationsFilterRequestDataAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        extraFields, filter, from, projection, scope, sort, to, view, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RecommendationsFilterRequestDataAttributes {\n");
    sb.append("    extraFields: ").append(toIndentedString(extraFields)).append("\n");
    sb.append("    filter: ").append(toIndentedString(filter)).append("\n");
    sb.append("    from: ").append(toIndentedString(from)).append("\n");
    sb.append("    projection: ").append(toIndentedString(projection)).append("\n");
    sb.append("    scope: ").append(toIndentedString(scope)).append("\n");
    sb.append("    sort: ").append(toIndentedString(sort)).append("\n");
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
