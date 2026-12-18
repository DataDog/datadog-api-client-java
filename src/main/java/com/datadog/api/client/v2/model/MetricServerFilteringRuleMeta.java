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
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Server filtering rule metadata. */
@JsonPropertyOrder({
  MetricServerFilteringRuleMeta.JSON_PROPERTY_ENFORCEMENT,
  MetricServerFilteringRuleMeta.JSON_PROPERTY_MODIFIED_AT,
  MetricServerFilteringRuleMeta.JSON_PROPERTY_MODIFIED_BY_HANDLE,
  MetricServerFilteringRuleMeta.JSON_PROPERTY_NAME,
  MetricServerFilteringRuleMeta.JSON_PROPERTY_PAGE,
  MetricServerFilteringRuleMeta.JSON_PROPERTY_VERSION
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class MetricServerFilteringRuleMeta {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ENFORCEMENT = "enforcement";
  private String enforcement;

  public static final String JSON_PROPERTY_MODIFIED_AT = "modified_at";
  private OffsetDateTime modifiedAt;

  public static final String JSON_PROPERTY_MODIFIED_BY_HANDLE = "modified_by_handle";
  private String modifiedByHandle;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_PAGE = "page";
  private MetricFilteringPagination page;

  public static final String JSON_PROPERTY_VERSION = "version";
  private Long version;

  public MetricServerFilteringRuleMeta() {}

  @JsonCreator
  public MetricServerFilteringRuleMeta(
      @JsonProperty(required = true, value = JSON_PROPERTY_ENFORCEMENT) String enforcement,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODIFIED_AT) OffsetDateTime modifiedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODIFIED_BY_HANDLE)
          String modifiedByHandle,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_PAGE) MetricFilteringPagination page,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERSION) Long version) {
    this.enforcement = enforcement;
    this.modifiedAt = modifiedAt;
    this.modifiedByHandle = modifiedByHandle;
    if (modifiedByHandle != null) {}
    this.name = name;
    this.page = page;
    this.unparsed |= page.unparsed;
    this.version = version;
  }

  public MetricServerFilteringRuleMeta enforcement(String enforcement) {
    this.enforcement = enforcement;
    return this;
  }

  /**
   * Where the rule is enforced: <code>agent</code> or <code>server</code>.
   *
   * @return enforcement
   */
  @JsonProperty(JSON_PROPERTY_ENFORCEMENT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getEnforcement() {
    return enforcement;
  }

  public void setEnforcement(String enforcement) {
    this.enforcement = enforcement;
  }

  public MetricServerFilteringRuleMeta modifiedAt(OffsetDateTime modifiedAt) {
    this.modifiedAt = modifiedAt;
    return this;
  }

  /**
   * Time the rule was last modified.
   *
   * @return modifiedAt
   */
  @JsonProperty(JSON_PROPERTY_MODIFIED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getModifiedAt() {
    return modifiedAt;
  }

  public void setModifiedAt(OffsetDateTime modifiedAt) {
    this.modifiedAt = modifiedAt;
  }

  public MetricServerFilteringRuleMeta modifiedByHandle(String modifiedByHandle) {
    this.modifiedByHandle = modifiedByHandle;
    if (modifiedByHandle != null) {}
    return this;
  }

  /**
   * Handle of the user who last modified the rule.
   *
   * @return modifiedByHandle
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MODIFIED_BY_HANDLE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getModifiedByHandle() {
    return modifiedByHandle;
  }

  public void setModifiedByHandle(String modifiedByHandle) {
    this.modifiedByHandle = modifiedByHandle;
  }

  public MetricServerFilteringRuleMeta name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the filtering rule.
   *
   * @return name
   */
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public MetricServerFilteringRuleMeta page(MetricFilteringPagination page) {
    this.page = page;
    this.unparsed |= page.unparsed;
    return this;
  }

  /**
   * Pagination information.
   *
   * @return page
   */
  @JsonProperty(JSON_PROPERTY_PAGE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public MetricFilteringPagination getPage() {
    return page;
  }

  public void setPage(MetricFilteringPagination page) {
    this.page = page;
    if (page != null) {
      this.unparsed |= page.unparsed;
    }
  }

  public MetricServerFilteringRuleMeta version(Long version) {
    this.version = version;
    return this;
  }

  /**
   * Version of the filtering rule.
   *
   * @return version
   */
  @JsonProperty(JSON_PROPERTY_VERSION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getVersion() {
    return version;
  }

  public void setVersion(Long version) {
    this.version = version;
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
   * @return MetricServerFilteringRuleMeta
   */
  @JsonAnySetter
  public MetricServerFilteringRuleMeta putAdditionalProperty(String key, Object value) {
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

  /** Return true if this MetricServerFilteringRuleMeta object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MetricServerFilteringRuleMeta metricServerFilteringRuleMeta = (MetricServerFilteringRuleMeta) o;
    return Objects.equals(this.enforcement, metricServerFilteringRuleMeta.enforcement)
        && Objects.equals(this.modifiedAt, metricServerFilteringRuleMeta.modifiedAt)
        && Objects.equals(this.modifiedByHandle, metricServerFilteringRuleMeta.modifiedByHandle)
        && Objects.equals(this.name, metricServerFilteringRuleMeta.name)
        && Objects.equals(this.page, metricServerFilteringRuleMeta.page)
        && Objects.equals(this.version, metricServerFilteringRuleMeta.version)
        && Objects.equals(
            this.additionalProperties, metricServerFilteringRuleMeta.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        enforcement, modifiedAt, modifiedByHandle, name, page, version, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MetricServerFilteringRuleMeta {\n");
    sb.append("    enforcement: ").append(toIndentedString(enforcement)).append("\n");
    sb.append("    modifiedAt: ").append(toIndentedString(modifiedAt)).append("\n");
    sb.append("    modifiedByHandle: ").append(toIndentedString(modifiedByHandle)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    page: ").append(toIndentedString(page)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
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
