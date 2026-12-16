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
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Attributes describing a single cost recommendation. */
@JsonPropertyOrder({
  CostRecommendationDataAttributes.JSON_PROPERTY_CLOUD_PROVIDER,
  CostRecommendationDataAttributes.JSON_PROPERTY_CUSTOM,
  CostRecommendationDataAttributes.JSON_PROPERTY_DAILY_COST,
  CostRecommendationDataAttributes.JSON_PROPERTY_DD_RESOURCE_KEY,
  CostRecommendationDataAttributes.JSON_PROPERTY_EFFORT,
  CostRecommendationDataAttributes.JSON_PROPERTY_EXTRA_FIELDS,
  CostRecommendationDataAttributes.JSON_PROPERTY_POTENTIAL_DAILY_SAVINGS,
  CostRecommendationDataAttributes.JSON_PROPERTY_RECOMMENDATION_TYPE,
  CostRecommendationDataAttributes.JSON_PROPERTY_RECOMMENDER_ID,
  CostRecommendationDataAttributes.JSON_PROPERTY_RESOURCE_ID,
  CostRecommendationDataAttributes.JSON_PROPERTY_RESOURCE_TYPE,
  CostRecommendationDataAttributes.JSON_PROPERTY_RISK,
  CostRecommendationDataAttributes.JSON_PROPERTY_STATUS,
  CostRecommendationDataAttributes.JSON_PROPERTY_TAG,
  CostRecommendationDataAttributes.JSON_PROPERTY_TAGS,
  CostRecommendationDataAttributes.JSON_PROPERTY_TIMESTAMP,
  CostRecommendationDataAttributes.JSON_PROPERTY_WORK_ITEM
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class CostRecommendationDataAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CLOUD_PROVIDER = "cloud_provider";
  private String cloudProvider;

  public static final String JSON_PROPERTY_CUSTOM = "custom";
  private Map<String, Object> custom = null;

  public static final String JSON_PROPERTY_DAILY_COST = "daily_cost";
  private CostRecommendationDataAttributesDailyCost dailyCost;

  public static final String JSON_PROPERTY_DD_RESOURCE_KEY = "dd_resource_key";
  private String ddResourceKey;

  public static final String JSON_PROPERTY_EFFORT = "effort";
  private String effort;

  public static final String JSON_PROPERTY_EXTRA_FIELDS = "extra_fields";
  private List<CostRecommendationExtraField> extraFields = null;

  public static final String JSON_PROPERTY_POTENTIAL_DAILY_SAVINGS = "potential_daily_savings";
  private CostRecommendationDataAttributesPotentialDailySavings potentialDailySavings;

  public static final String JSON_PROPERTY_RECOMMENDATION_TYPE = "recommendation_type";
  private String recommendationType;

  public static final String JSON_PROPERTY_RECOMMENDER_ID = "recommender_id";
  private String recommenderId;

  public static final String JSON_PROPERTY_RESOURCE_ID = "resource_id";
  private String resourceId;

  public static final String JSON_PROPERTY_RESOURCE_TYPE = "resource_type";
  private String resourceType;

  public static final String JSON_PROPERTY_RISK = "risk";
  private String risk;

  public static final String JSON_PROPERTY_STATUS = "status";
  private String status;

  public static final String JSON_PROPERTY_TAG = "tag";
  private Map<String, List<String>> tag = null;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = null;

  public static final String JSON_PROPERTY_TIMESTAMP = "timestamp";
  private OffsetDateTime timestamp;

  public static final String JSON_PROPERTY_WORK_ITEM = "work_item";
  private CostRecommendationWorkItem workItem;

  public CostRecommendationDataAttributes cloudProvider(String cloudProvider) {
    this.cloudProvider = cloudProvider;
    return this;
  }

  /**
   * Cloud provider of the resource, the same value as the <code>@cloud_provider</code> attribute.
   *
   * @return cloudProvider
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CLOUD_PROVIDER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getCloudProvider() {
    return cloudProvider;
  }

  public void setCloudProvider(String cloudProvider) {
    this.cloudProvider = cloudProvider;
  }

  public CostRecommendationDataAttributes custom(Map<String, Object> custom) {
    this.custom = custom;
    return this;
  }

  public CostRecommendationDataAttributes putCustomItem(String key, Object customItem) {
    if (this.custom == null) {
      this.custom = new HashMap<>();
    }
    this.custom.put(key, customItem);
    return this;
  }

  /**
   * The parts of the recommendation's attributes selected by the request's <code>@</code> <code>
   * projection</code> paths, with the event's structure and JSON types: <code>custom.a.b</code>
   * holds the attribute <code>@a.b</code>. Present only when the request has <code>projection
   * </code> and a path matched.
   *
   * @return custom
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CUSTOM)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, Object> getCustom() {
    return custom;
  }

  public void setCustom(Map<String, Object> custom) {
    this.custom = custom;
  }

  public CostRecommendationDataAttributes dailyCost(
      CostRecommendationDataAttributesDailyCost dailyCost) {
    this.dailyCost = dailyCost;
    this.unparsed |= dailyCost.unparsed;
    return this;
  }

  /**
   * Current daily cost of the resource, the same amount as the <code>@daily_cost</code> attribute.
   * Multiply by 30 for a monthly amount or by 365 for a yearly amount.
   *
   * @return dailyCost
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DAILY_COST)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CostRecommendationDataAttributesDailyCost getDailyCost() {
    return dailyCost;
  }

  public void setDailyCost(CostRecommendationDataAttributesDailyCost dailyCost) {
    this.dailyCost = dailyCost;
    if (dailyCost != null) {
      this.unparsed |= dailyCost.unparsed;
    }
  }

  public CostRecommendationDataAttributes ddResourceKey(String ddResourceKey) {
    this.ddResourceKey = ddResourceKey;
    return this;
  }

  /**
   * Datadog resource key identifying the recommended resource.
   *
   * @return ddResourceKey
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DD_RESOURCE_KEY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDdResourceKey() {
    return ddResourceKey;
  }

  public void setDdResourceKey(String ddResourceKey) {
    this.ddResourceKey = ddResourceKey;
  }

  public CostRecommendationDataAttributes effort(String effort) {
    this.effort = effort;
    return this;
  }

  /**
   * Effort to apply the recommendation (<code>low</code>, <code>medium</code>, or <code>high</code>
   * ), the same value as the <code>@effort</code> attribute. Sort by <code>@effort_ordinal</code>
   * to order by effort.
   *
   * @return effort
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EFFORT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getEffort() {
    return effort;
  }

  public void setEffort(String effort) {
    this.effort = effort;
  }

  public CostRecommendationDataAttributes extraFields(
      List<CostRecommendationExtraField> extraFields) {
    this.extraFields = extraFields;
    if (extraFields != null) {
      for (CostRecommendationExtraField item : extraFields) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public CostRecommendationDataAttributes addExtraFieldsItem(
      CostRecommendationExtraField extraFieldsItem) {
    if (this.extraFields == null) {
      this.extraFields = new ArrayList<>();
    }
    this.extraFields.add(extraFieldsItem);
    this.unparsed |= extraFieldsItem.unparsed;
    return this;
  }

  /**
   * Selected recommendation fields. Omitted when no requested fields match. Deprecated: use <code>
   * projection</code> and the <code>custom</code> attribute instead.
   *
   * @return extraFields
   * @deprecated
   */
  @Deprecated
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EXTRA_FIELDS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<CostRecommendationExtraField> getExtraFields() {
    return extraFields;
  }

  @Deprecated
  public void setExtraFields(List<CostRecommendationExtraField> extraFields) {
    this.extraFields = extraFields;
    if (extraFields != null) {
      for (CostRecommendationExtraField item : extraFields) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public CostRecommendationDataAttributes potentialDailySavings(
      CostRecommendationDataAttributesPotentialDailySavings potentialDailySavings) {
    this.potentialDailySavings = potentialDailySavings;
    this.unparsed |= potentialDailySavings.unparsed;
    return this;
  }

  /**
   * Estimated daily savings if the recommendation is applied, the same amount as the <code>
   * @potential_daily_savings</code> attribute. Multiply by 30 for a monthly amount or by 365 for a
   * yearly amount. For the amount in the currency of the cloud bill, add <code>
   * @potential_daily_savings_details.bill.*</code> to the search <code>projection</code>.
   *
   * @return potentialDailySavings
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_POTENTIAL_DAILY_SAVINGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CostRecommendationDataAttributesPotentialDailySavings getPotentialDailySavings() {
    return potentialDailySavings;
  }

  public void setPotentialDailySavings(
      CostRecommendationDataAttributesPotentialDailySavings potentialDailySavings) {
    this.potentialDailySavings = potentialDailySavings;
    if (potentialDailySavings != null) {
      this.unparsed |= potentialDailySavings.unparsed;
    }
  }

  public CostRecommendationDataAttributes recommendationType(String recommendationType) {
    this.recommendationType = recommendationType;
    return this;
  }

  /**
   * The kind of recommendation (for example, <code>terminate</code> or <code>rightsize</code>).
   *
   * @return recommendationType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RECOMMENDATION_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRecommendationType() {
    return recommendationType;
  }

  public void setRecommendationType(String recommendationType) {
    this.recommendationType = recommendationType;
  }

  public CostRecommendationDataAttributes recommenderId(String recommenderId) {
    this.recommenderId = recommenderId;
    return this;
  }

  /**
   * ID of the recommender that produced the recommendation (for example, <code>
   * aws_ec2_instance_downsize</code>).
   *
   * @return recommenderId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RECOMMENDER_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRecommenderId() {
    return recommenderId;
  }

  public void setRecommenderId(String recommenderId) {
    this.recommenderId = recommenderId;
  }

  public CostRecommendationDataAttributes resourceId(String resourceId) {
    this.resourceId = resourceId;
    return this;
  }

  /**
   * Cloud provider identifier of the resource.
   *
   * @return resourceId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RESOURCE_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getResourceId() {
    return resourceId;
  }

  public void setResourceId(String resourceId) {
    this.resourceId = resourceId;
  }

  public CostRecommendationDataAttributes resourceType(String resourceType) {
    this.resourceType = resourceType;
    return this;
  }

  /**
   * Resource type (for example, <code>aws_ec2_instance</code>).
   *
   * @return resourceType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RESOURCE_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getResourceType() {
    return resourceType;
  }

  public void setResourceType(String resourceType) {
    this.resourceType = resourceType;
  }

  public CostRecommendationDataAttributes risk(String risk) {
    this.risk = risk;
    return this;
  }

  /**
   * Risk of applying the recommendation (<code>low</code>, <code>medium</code>, or <code>high
   * </code>), the same value as the <code>@risk</code> attribute. Sort by <code>@risk_ordinal
   * </code> to order by risk.
   *
   * @return risk
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_RISK)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRisk() {
    return risk;
  }

  public void setRisk(String risk) {
    this.risk = risk;
  }

  public CostRecommendationDataAttributes status(String status) {
    this.status = status;
    return this;
  }

  /**
   * Status of the recommendation (for example, <code>Open</code>, <code>In Progress</code>, <code>
   * Completed</code>, or <code>Dismissed</code>). When the time range holds only the latest
   * generation, this is the live status, including dismissals and work item changes made in the
   * last few minutes; the <code>@status</code> attribute can lag behind it by up to about 3
   * minutes. Otherwise, for any range that includes an older generation (even one alone), it is the
   * status stored with the row, the same value as <code>@status</code>.
   *
   * @return status
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public CostRecommendationDataAttributes tag(Map<String, List<String>> tag) {
    this.tag = tag;
    return this;
  }

  public CostRecommendationDataAttributes putTagItem(String key, List<String> tagItem) {
    if (this.tag == null) {
      this.tag = new HashMap<>();
    }
    this.tag.put(key, tagItem);
    return this;
  }

  /**
   * The tags selected by the request's bare <code>projection</code> paths, by tag key: <code>
   * tag.env</code> holds the values of the tag <code>env</code>. Present only when the request has
   * <code>projection</code> and a tag matched.
   *
   * @return tag
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TAG)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Map<String, List<String>> getTag() {
    return tag;
  }

  public void setTag(Map<String, List<String>> tag) {
    this.tag = tag;
  }

  public CostRecommendationDataAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public CostRecommendationDataAttributes addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Tags attached to the recommended resource.
   *
   * @return tags
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TAGS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getTags() {
    return tags;
  }

  public void setTags(List<String> tags) {
    this.tags = tags;
  }

  public CostRecommendationDataAttributes timestamp(OffsetDateTime timestamp) {
    this.timestamp = timestamp;
    return this;
  }

  /**
   * Time of the generation this row comes from. Recommendations are generated once a day, so a
   * request over several days returns one row per recommendation per generation.
   *
   * @return timestamp
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TIMESTAMP)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public OffsetDateTime getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(OffsetDateTime timestamp) {
    this.timestamp = timestamp;
  }

  public CostRecommendationDataAttributes workItem(CostRecommendationWorkItem workItem) {
    this.workItem = workItem;
    this.unparsed |= workItem.unparsed;
    return this;
  }

  /**
   * The Cloud Cost Management work item tracking the recommendation. Omitted when the
   * recommendation has no work item. Use its <code>key</code> with the Case Management API to read
   * or update the work item.
   *
   * @return workItem
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_WORK_ITEM)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CostRecommendationWorkItem getWorkItem() {
    return workItem;
  }

  public void setWorkItem(CostRecommendationWorkItem workItem) {
    this.workItem = workItem;
    if (workItem != null) {
      this.unparsed |= workItem.unparsed;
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
   * @return CostRecommendationDataAttributes
   */
  @JsonAnySetter
  public CostRecommendationDataAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this CostRecommendationDataAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CostRecommendationDataAttributes costRecommendationDataAttributes =
        (CostRecommendationDataAttributes) o;
    return Objects.equals(this.cloudProvider, costRecommendationDataAttributes.cloudProvider)
        && Objects.equals(this.custom, costRecommendationDataAttributes.custom)
        && Objects.equals(this.dailyCost, costRecommendationDataAttributes.dailyCost)
        && Objects.equals(this.ddResourceKey, costRecommendationDataAttributes.ddResourceKey)
        && Objects.equals(this.effort, costRecommendationDataAttributes.effort)
        && Objects.equals(this.extraFields, costRecommendationDataAttributes.extraFields)
        && Objects.equals(
            this.potentialDailySavings, costRecommendationDataAttributes.potentialDailySavings)
        && Objects.equals(
            this.recommendationType, costRecommendationDataAttributes.recommendationType)
        && Objects.equals(this.recommenderId, costRecommendationDataAttributes.recommenderId)
        && Objects.equals(this.resourceId, costRecommendationDataAttributes.resourceId)
        && Objects.equals(this.resourceType, costRecommendationDataAttributes.resourceType)
        && Objects.equals(this.risk, costRecommendationDataAttributes.risk)
        && Objects.equals(this.status, costRecommendationDataAttributes.status)
        && Objects.equals(this.tag, costRecommendationDataAttributes.tag)
        && Objects.equals(this.tags, costRecommendationDataAttributes.tags)
        && Objects.equals(this.timestamp, costRecommendationDataAttributes.timestamp)
        && Objects.equals(this.workItem, costRecommendationDataAttributes.workItem)
        && Objects.equals(
            this.additionalProperties, costRecommendationDataAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        cloudProvider,
        custom,
        dailyCost,
        ddResourceKey,
        effort,
        extraFields,
        potentialDailySavings,
        recommendationType,
        recommenderId,
        resourceId,
        resourceType,
        risk,
        status,
        tag,
        tags,
        timestamp,
        workItem,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CostRecommendationDataAttributes {\n");
    sb.append("    cloudProvider: ").append(toIndentedString(cloudProvider)).append("\n");
    sb.append("    custom: ").append(toIndentedString(custom)).append("\n");
    sb.append("    dailyCost: ").append(toIndentedString(dailyCost)).append("\n");
    sb.append("    ddResourceKey: ").append(toIndentedString(ddResourceKey)).append("\n");
    sb.append("    effort: ").append(toIndentedString(effort)).append("\n");
    sb.append("    extraFields: ").append(toIndentedString(extraFields)).append("\n");
    sb.append("    potentialDailySavings: ")
        .append(toIndentedString(potentialDailySavings))
        .append("\n");
    sb.append("    recommendationType: ").append(toIndentedString(recommendationType)).append("\n");
    sb.append("    recommenderId: ").append(toIndentedString(recommenderId)).append("\n");
    sb.append("    resourceId: ").append(toIndentedString(resourceId)).append("\n");
    sb.append("    resourceType: ").append(toIndentedString(resourceType)).append("\n");
    sb.append("    risk: ").append(toIndentedString(risk)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    tag: ").append(toIndentedString(tag)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    timestamp: ").append(toIndentedString(timestamp)).append("\n");
    sb.append("    workItem: ").append(toIndentedString(workItem)).append("\n");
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
