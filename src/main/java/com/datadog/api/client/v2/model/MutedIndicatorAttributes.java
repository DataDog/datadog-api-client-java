/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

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

/** Attributes of a muted indicator. */
@JsonPropertyOrder({
  MutedIndicatorAttributes.JSON_PROPERTY_AUTHOR,
  MutedIndicatorAttributes.JSON_PROPERTY_INDICATOR,
  MutedIndicatorAttributes.JSON_PROPERTY_INDICATOR_TYPE,
  MutedIndicatorAttributes.JSON_PROPERTY_MUTED_AT,
  MutedIndicatorAttributes.JSON_PROPERTY_REASON,
  MutedIndicatorAttributes.JSON_PROPERTY_SCOPE,
  MutedIndicatorAttributes.JSON_PROPERTY_SOURCE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MutedIndicatorAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AUTHOR = "author";
  private String author;

  public static final String JSON_PROPERTY_INDICATOR = "indicator";
  private String indicator;

  public static final String JSON_PROPERTY_INDICATOR_TYPE = "indicator_type";
  private String indicatorType;

  public static final String JSON_PROPERTY_MUTED_AT = "muted_at";
  private String mutedAt;

  public static final String JSON_PROPERTY_REASON = "reason";
  private String reason;

  public static final String JSON_PROPERTY_SCOPE = "scope";
  private MutedIndicatorScope scope;

  public static final String JSON_PROPERTY_SOURCE = "source";
  private String source;

  public MutedIndicatorAttributes() {}

  @JsonCreator
  public MutedIndicatorAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_AUTHOR) String author,
      @JsonProperty(required = true, value = JSON_PROPERTY_INDICATOR) String indicator,
      @JsonProperty(required = true, value = JSON_PROPERTY_INDICATOR_TYPE) String indicatorType,
      @JsonProperty(required = true, value = JSON_PROPERTY_MUTED_AT) String mutedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_REASON) String reason,
      @JsonProperty(required = true, value = JSON_PROPERTY_SCOPE) MutedIndicatorScope scope,
      @JsonProperty(required = true, value = JSON_PROPERTY_SOURCE) String source) {
    this.author = author;
    if (author != null) {}
    this.indicator = indicator;
    this.indicatorType = indicatorType;
    this.mutedAt = mutedAt;
    if (mutedAt != null) {}
    this.reason = reason;
    if (reason != null) {}
    this.scope = scope;
    this.unparsed |= !scope.isValid();
    this.source = source;
    if (source != null) {}
  }

  public MutedIndicatorAttributes author(String author) {
    this.author = author;
    if (author != null) {}
    return this;
  }

  /**
   * The user who muted the indicator. Null for globally muted indicators.
   *
   * @return author
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_AUTHOR)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getAuthor() {
    return author;
  }

  public void setAuthor(String author) {
    this.author = author;
  }

  public MutedIndicatorAttributes indicator(String indicator) {
    this.indicator = indicator;
    return this;
  }

  /**
   * The indicator value.
   *
   * @return indicator
   */
  @JsonProperty(JSON_PROPERTY_INDICATOR)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getIndicator() {
    return indicator;
  }

  public void setIndicator(String indicator) {
    this.indicator = indicator;
  }

  public MutedIndicatorAttributes indicatorType(String indicatorType) {
    this.indicatorType = indicatorType;
    return this;
  }

  /**
   * The indicator type, such as <code>ip_address</code>, <code>domain</code>, or <code>sha256
   * </code>.
   *
   * @return indicatorType
   */
  @JsonProperty(JSON_PROPERTY_INDICATOR_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getIndicatorType() {
    return indicatorType;
  }

  public void setIndicatorType(String indicatorType) {
    this.indicatorType = indicatorType;
  }

  public MutedIndicatorAttributes mutedAt(String mutedAt) {
    this.mutedAt = mutedAt;
    if (mutedAt != null) {}
    return this;
  }

  /**
   * When the organization muted the indicator. Null for globally muted indicators.
   *
   * @return mutedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MUTED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getMutedAt() {
    return mutedAt;
  }

  public void setMutedAt(String mutedAt) {
    this.mutedAt = mutedAt;
  }

  public MutedIndicatorAttributes reason(String reason) {
    this.reason = reason;
    if (reason != null) {}
    return this;
  }

  /**
   * Why the indicator is muted.
   *
   * @return reason
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REASON)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getReason() {
    return reason;
  }

  public void setReason(String reason) {
    this.reason = reason;
  }

  public MutedIndicatorAttributes scope(MutedIndicatorScope scope) {
    this.scope = scope;
    this.unparsed |= !scope.isValid();
    return this;
  }

  /**
   * Where the indicator is muted: <code>global</code> for the Datadog known-good list, <code>org
   * </code> for indicators muted by the organization, or <code>all</code> when both apply. To
   * filter for <code>all</code> rows, query <code>scope:global AND scope:org</code>.
   *
   * @return scope
   */
  @JsonProperty(JSON_PROPERTY_SCOPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public MutedIndicatorScope getScope() {
    return scope;
  }

  public void setScope(MutedIndicatorScope scope) {
    if (!scope.isValid()) {
      this.unparsed = true;
    }
    this.scope = scope;
  }

  public MutedIndicatorAttributes source(String source) {
    this.source = source;
    if (source != null) {}
    return this;
  }

  /**
   * The known-good source for globally muted indicators. Null for indicators muted only by the
   * organization.
   *
   * @return source
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SOURCE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getSource() {
    return source;
  }

  public void setSource(String source) {
    this.source = source;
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
   * @return MutedIndicatorAttributes
   */
  @JsonAnySetter
  public MutedIndicatorAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this MutedIndicatorAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MutedIndicatorAttributes mutedIndicatorAttributes = (MutedIndicatorAttributes) o;
    return Objects.equals(this.author, mutedIndicatorAttributes.author)
        && Objects.equals(this.indicator, mutedIndicatorAttributes.indicator)
        && Objects.equals(this.indicatorType, mutedIndicatorAttributes.indicatorType)
        && Objects.equals(this.mutedAt, mutedIndicatorAttributes.mutedAt)
        && Objects.equals(this.reason, mutedIndicatorAttributes.reason)
        && Objects.equals(this.scope, mutedIndicatorAttributes.scope)
        && Objects.equals(this.source, mutedIndicatorAttributes.source)
        && Objects.equals(this.additionalProperties, mutedIndicatorAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        author, indicator, indicatorType, mutedAt, reason, scope, source, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MutedIndicatorAttributes {\n");
    sb.append("    author: ").append(toIndentedString(author)).append("\n");
    sb.append("    indicator: ").append(toIndentedString(indicator)).append("\n");
    sb.append("    indicatorType: ").append(toIndentedString(indicatorType)).append("\n");
    sb.append("    mutedAt: ").append(toIndentedString(mutedAt)).append("\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
    sb.append("    scope: ").append(toIndentedString(scope)).append("\n");
    sb.append("    source: ").append(toIndentedString(source)).append("\n");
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
