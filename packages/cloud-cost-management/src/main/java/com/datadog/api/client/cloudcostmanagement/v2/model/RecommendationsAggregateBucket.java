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

/** The computes of one group of recommendations. */
@JsonPropertyOrder({
  RecommendationsAggregateBucket.JSON_PROPERTY_BY,
  RecommendationsAggregateBucket.JSON_PROPERTY_COMPUTES,
  RecommendationsAggregateBucket.JSON_PROPERTY_CURRENCY
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class RecommendationsAggregateBucket {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_BY = "by";
  private Map<String, String> by = new HashMap<String, String>();

  public static final String JSON_PROPERTY_COMPUTES = "computes";
  private Map<String, RecommendationsAggregateBucketValue> computes =
      new HashMap<String, RecommendationsAggregateBucketValue>();

  public static final String JSON_PROPERTY_CURRENCY = "currency";
  private String currency;

  public RecommendationsAggregateBucket() {}

  @JsonCreator
  public RecommendationsAggregateBucket(
      @JsonProperty(required = true, value = JSON_PROPERTY_BY) Map<String, String> by,
      @JsonProperty(required = true, value = JSON_PROPERTY_COMPUTES)
          Map<String, RecommendationsAggregateBucketValue> computes) {
    this.by = by;
    this.computes = computes;
  }

  public RecommendationsAggregateBucket by(Map<String, String> by) {
    this.by = by;
    return this;
  }

  public RecommendationsAggregateBucket putByItem(String key, String byItem) {
    this.by.put(key, byItem);
    return this;
  }

  /**
   * The bucket's value for each <code>group_by</code> field, keyed by the <code>expression</code>
   * as written in the request.
   *
   * @return by
   */
  @JsonProperty(JSON_PROPERTY_BY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Map<String, String> getBy() {
    return by;
  }

  public void setBy(Map<String, String> by) {
    this.by = by;
  }

  public RecommendationsAggregateBucket computes(
      Map<String, RecommendationsAggregateBucketValue> computes) {
    this.computes = computes;
    return this;
  }

  public RecommendationsAggregateBucket putComputesItem(
      String key, RecommendationsAggregateBucketValue computesItem) {
    this.computes.put(key, computesItem);
    return this;
  }

  /**
   * The bucket's value for each compute, keyed by <code>output</code>. A compute with no value in
   * the bucket is left out.
   *
   * @return computes
   */
  @JsonProperty(JSON_PROPERTY_COMPUTES)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Map<String, RecommendationsAggregateBucketValue> getComputes() {
    return computes;
  }

  public void setComputes(Map<String, RecommendationsAggregateBucketValue> computes) {
    this.computes = computes;
  }

  public RecommendationsAggregateBucket currency(String currency) {
    this.currency = currency;
    return this;
  }

  /**
   * ISO 4217 currency code of the bucket's monetary computes. Present only when the request has a
   * monetary compute. Empty for recommendations recorded without a currency. A <code>__TOTAL__
   * </code> bucket has the currency only when the other buckets have exactly one non-empty
   * currency; with more, it has none, and its monetary computes are left out.
   *
   * @return currency
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CURRENCY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCurrency() {
    return currency;
  }

  public void setCurrency(String currency) {
    this.currency = currency;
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
   * @return RecommendationsAggregateBucket
   */
  @JsonAnySetter
  public RecommendationsAggregateBucket putAdditionalProperty(String key, Object value) {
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

  /** Return true if this RecommendationsAggregateBucket object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RecommendationsAggregateBucket recommendationsAggregateBucket =
        (RecommendationsAggregateBucket) o;
    return Objects.equals(this.by, recommendationsAggregateBucket.by)
        && Objects.equals(this.computes, recommendationsAggregateBucket.computes)
        && Objects.equals(this.currency, recommendationsAggregateBucket.currency)
        && Objects.equals(
            this.additionalProperties, recommendationsAggregateBucket.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(by, computes, currency, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RecommendationsAggregateBucket {\n");
    sb.append("    by: ").append(toIndentedString(by)).append("\n");
    sb.append("    computes: ").append(toIndentedString(computes)).append("\n");
    sb.append("    currency: ").append(toIndentedString(currency)).append("\n");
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
