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

/**
 * A link from a work item to a related resource, in Datadog or at an external URL, which gives the
 * work item its context. The <code>type</code> and <code>resource_id</code> pair identifies the
 * insight, so a work item holds each resource at most once.
 */
@JsonPropertyOrder({
  CaseInsight.JSON_PROPERTY_REF,
  CaseInsight.JSON_PROPERTY_RESOURCE_ID,
  CaseInsight.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CaseInsight {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_REF = "ref";
  private String ref;

  public static final String JSON_PROPERTY_RESOURCE_ID = "resource_id";
  private String resourceId;

  public static final String JSON_PROPERTY_TYPE = "type";
  private CaseInsightType type;

  public CaseInsight() {}

  @JsonCreator
  public CaseInsight(
      @JsonProperty(required = true, value = JSON_PROPERTY_REF) String ref,
      @JsonProperty(required = true, value = JSON_PROPERTY_RESOURCE_ID) String resourceId,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE) CaseInsightType type) {
    this.ref = ref;
    this.resourceId = resourceId;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public CaseInsight ref(String ref) {
    this.ref = ref;
    return this;
  }

  /**
   * The path of the resource in Datadog (for example, <code>
   * /security/signals?event=&lt;signal_id&gt;</code>, <code>/error-tracking/issue/&lt;issue_id&gt;
   * </code>, or <code>/monitors/&lt;monitor_id&gt;</code>), or an absolute URL for <code>
   * EXTERNAL_URL</code> insights (for example, <code>
   * https://github.com/&lt;owner&gt;/&lt;repo&gt;/pull/&lt;number&gt;</code>).
   *
   * @return ref
   */
  @JsonProperty(JSON_PROPERTY_REF)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getRef() {
    return ref;
  }

  public void setRef(String ref) {
    this.ref = ref;
  }

  public CaseInsight resourceId(String resourceId) {
    this.resourceId = resourceId;
    return this;
  }

  /**
   * The ID of the resource in its own product, for example a security signal ID, an Error Tracking
   * issue UUID (required to be a UUID for <code>ERROR_TRACKING</code>), or a monitor ID. For <code>
   * EXTERNAL_URL</code> or <code>DD_DEFAULT</code> insights without a separate product ID, pass the
   * URL or path from <code>ref</code>. For GitHub pull requests (<code>EXTERNAL_URL</code>), use
   * the canonical PR URL (<code>https://github.com/&lt;owner&gt;/&lt;repo&gt;/pull/&lt;number&gt;
   * </code>, without trailing slashes, <code>/files</code>, query parameters, or fragments) so PR
   * enrichment and status sync match the work item. When removing an insight, use its stored <code>
   * resource_id</code>. Products that link their resources back to the work item find it through
   * this ID, and <code>type</code> + <code>resource_id</code> identify the insight for
   * deduplication and removal.
   *
   * @return resourceId
   */
  @JsonProperty(JSON_PROPERTY_RESOURCE_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getResourceId() {
    return resourceId;
  }

  public void setResourceId(String resourceId) {
    this.resourceId = resourceId;
  }

  public CaseInsight type(CaseInsightType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * The type of resource linked to the work item as contextual evidence. Each type corresponds to a
   * Datadog product signal (for example, a security finding, a monitor alert, or an incident) or an
   * external link. Use <code>EXTERNAL_URL</code> for GitHub pull requests and other external links,
   * and <code>DD_DEFAULT</code> for general Datadog resource links. <code>SCM_URL</code> and <code>
   * RUM_RECOMMENDATION</code> are deprecated and retained for compatibility with existing work
   * items.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public CaseInsightType getType() {
    return type;
  }

  public void setType(CaseInsightType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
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
   * @return CaseInsight
   */
  @JsonAnySetter
  public CaseInsight putAdditionalProperty(String key, Object value) {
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

  /** Return true if this CaseInsight object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CaseInsight caseInsight = (CaseInsight) o;
    return Objects.equals(this.ref, caseInsight.ref)
        && Objects.equals(this.resourceId, caseInsight.resourceId)
        && Objects.equals(this.type, caseInsight.type)
        && Objects.equals(this.additionalProperties, caseInsight.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ref, resourceId, type, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CaseInsight {\n");
    sb.append("    ref: ").append(toIndentedString(ref)).append("\n");
    sb.append("    resourceId: ").append(toIndentedString(resourceId)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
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
