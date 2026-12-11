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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** A field to group recommendations by. */
@JsonPropertyOrder({
  RecommendationsAggregateGroupBy.JSON_PROPERTY_EXPRESSION,
  RecommendationsAggregateGroupBy.JSON_PROPERTY_LIMIT,
  RecommendationsAggregateGroupBy.JSON_PROPERTY_MISSING,
  RecommendationsAggregateGroupBy.JSON_PROPERTY_SORT,
  RecommendationsAggregateGroupBy.JSON_PROPERTY_TOTAL
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RecommendationsAggregateGroupBy {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_EXPRESSION = "expression";
  private String expression;

  public static final String JSON_PROPERTY_LIMIT = "limit";
  private Long limit = 10l;

  public static final String JSON_PROPERTY_MISSING = "missing";
  private String missing;

  public static final String JSON_PROPERTY_SORT = "sort";
  private RecommendationsAggregateSort sort;

  public static final String JSON_PROPERTY_TOTAL = "total";
  private Boolean total = false;

  public RecommendationsAggregateGroupBy() {}

  @JsonCreator
  public RecommendationsAggregateGroupBy(
      @JsonProperty(required = true, value = JSON_PROPERTY_EXPRESSION) String expression) {
    this.expression = expression;
  }

  public RecommendationsAggregateGroupBy expression(String expression) {
    this.expression = expression;
    return this;
  }

  /**
   * Field to group by: <code>@a.b</code> for an attribute or a bare name for a tag (for example,
   * <code>team</code>). Group by <code>@cloud_provider</code> along with <code>@resource_type
   * </code>, because a resource type name isn't unique across cloud providers.
   *
   * @return expression
   */
  @JsonProperty(JSON_PROPERTY_EXPRESSION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getExpression() {
    return expression;
  }

  public void setExpression(String expression) {
    this.expression = expression;
  }

  public RecommendationsAggregateGroupBy limit(Long limit) {
    this.limit = limit;
    return this;
  }

  /**
   * Maximum number of buckets of this field within each bucket of the fields before it. The product
   * of the limits of all fields can't exceed 10,000. With a monetary compute, the buckets are also
   * grouped by currency with a limit of 5 (6 when a field has <code>total</code>), so the product
   * of the other limits can't exceed 2,000 (1,666). minimum: 1 maximum: 10000
   *
   * @return limit
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LIMIT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getLimit() {
    return limit;
  }

  public void setLimit(Long limit) {
    this.limit = limit;
  }

  public RecommendationsAggregateGroupBy missing(String missing) {
    this.missing = missing;
    return this;
  }

  /**
   * The value to group recommendations under when they don't have the field. Can't be <code>
   * __TOTAL__</code>, which labels total buckets.
   *
   * @return missing
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MISSING)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getMissing() {
    return missing;
  }

  public void setMissing(String missing) {
    this.missing = missing;
  }

  public RecommendationsAggregateGroupBy sort(RecommendationsAggregateSort sort) {
    this.sort = sort;
    this.unparsed |= sort.unparsed;
    return this;
  }

  /**
   * Order of the buckets of one <code>group_by</code> field. Without a sort, buckets are ordered
   * alphabetically, in ascending order. A sort without <code>order</code> is descending.
   *
   * @return sort
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SORT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public RecommendationsAggregateSort getSort() {
    return sort;
  }

  public void setSort(RecommendationsAggregateSort sort) {
    this.sort = sort;
    if (sort != null) {
      this.unparsed |= sort.unparsed;
    }
  }

  public RecommendationsAggregateGroupBy total(Boolean total) {
    this.total = total;
    return this;
  }

  /**
   * If true, adds buckets with the value <code>__TOTAL__</code> for this field, holding the
   * computes over all of its values. With a timeseries compute, only the first <code>group_by
   * </code> field can have <code>total</code>.
   *
   * @return total
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TOTAL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getTotal() {
    return total;
  }

  public void setTotal(Boolean total) {
    this.total = total;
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
   * @return RecommendationsAggregateGroupBy
   */
  @JsonAnySetter
  public RecommendationsAggregateGroupBy putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RecommendationsAggregateGroupBy object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RecommendationsAggregateGroupBy recommendationsAggregateGroupBy =
        (RecommendationsAggregateGroupBy) o;
    return Objects.equals(this.expression, recommendationsAggregateGroupBy.expression)
        && Objects.equals(this.limit, recommendationsAggregateGroupBy.limit)
        && Objects.equals(this.missing, recommendationsAggregateGroupBy.missing)
        && Objects.equals(this.sort, recommendationsAggregateGroupBy.sort)
        && Objects.equals(this.total, recommendationsAggregateGroupBy.total)
        && Objects.equals(
            this.additionalProperties, recommendationsAggregateGroupBy.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(expression, limit, missing, sort, total, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RecommendationsAggregateGroupBy {\n");
    sb.append("    expression: ").append(toIndentedString(expression)).append("\n");
    sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
    sb.append("    missing: ").append(toIndentedString(missing)).append("\n");
    sb.append("    sort: ").append(toIndentedString(sort)).append("\n");
    sb.append("    total: ").append(toIndentedString(total)).append("\n");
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
