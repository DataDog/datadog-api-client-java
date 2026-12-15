/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.featureflags.v2.model;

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
import org.openapitools.jackson.nullable.JsonNullable;

/** Attributes for updating a feature flag. */
@JsonPropertyOrder({
  UpdateFeatureFlagAttributes.JSON_PROPERTY_DESCRIPTION,
  UpdateFeatureFlagAttributes.JSON_PROPERTY_DISTRIBUTION_CHANNEL,
  UpdateFeatureFlagAttributes.JSON_PROPERTY_JSON_SCHEMA,
  UpdateFeatureFlagAttributes.JSON_PROPERTY_NAME,
  UpdateFeatureFlagAttributes.JSON_PROPERTY_REQUIRE_APPROVAL,
  UpdateFeatureFlagAttributes.JSON_PROPERTY_STALENESS_STATUS,
  UpdateFeatureFlagAttributes.JSON_PROPERTY_TAGS,
  UpdateFeatureFlagAttributes.JSON_PROPERTY_VARIANTS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class UpdateFeatureFlagAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_DISTRIBUTION_CHANNEL = "distribution_channel";
  private FeatureFlagDistributionChannel distributionChannel;

  public static final String JSON_PROPERTY_JSON_SCHEMA = "json_schema";
  private JsonNullable<String> jsonSchema = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_REQUIRE_APPROVAL = "require_approval";
  private Boolean requireApproval;

  public static final String JSON_PROPERTY_STALENESS_STATUS = "staleness_status";
  private UpdateFeatureFlagStalenessStatus stalenessStatus;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = null;

  public static final String JSON_PROPERTY_VARIANTS = "variants";
  private List<CreateVariant> variants = null;

  public UpdateFeatureFlagAttributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * The description of the feature flag.
   *
   * @return description
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public UpdateFeatureFlagAttributes distributionChannel(
      FeatureFlagDistributionChannel distributionChannel) {
    this.distributionChannel = distributionChannel;
    this.unparsed |= !distributionChannel.isValid();
    return this;
  }

  /**
   * The distribution channel for the feature flag.
   *
   * @return distributionChannel
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DISTRIBUTION_CHANNEL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public FeatureFlagDistributionChannel getDistributionChannel() {
    return distributionChannel;
  }

  public void setDistributionChannel(FeatureFlagDistributionChannel distributionChannel) {
    if (!distributionChannel.isValid()) {
      this.unparsed = true;
    }
    this.distributionChannel = distributionChannel;
  }

  public UpdateFeatureFlagAttributes jsonSchema(String jsonSchema) {
    this.jsonSchema = JsonNullable.<String>of(jsonSchema);
    return this;
  }

  /**
   * JSON schema for validation when value_type is JSON.
   *
   * @return jsonSchema
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public String getJsonSchema() {
    return jsonSchema.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_JSON_SCHEMA)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getJsonSchema_JsonNullable() {
    return jsonSchema;
  }

  @JsonProperty(JSON_PROPERTY_JSON_SCHEMA)
  public void setJsonSchema_JsonNullable(JsonNullable<String> jsonSchema) {
    this.jsonSchema = jsonSchema;
  }

  public void setJsonSchema(String jsonSchema) {
    this.jsonSchema = JsonNullable.<String>of(jsonSchema);
  }

  public UpdateFeatureFlagAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the feature flag.
   *
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public UpdateFeatureFlagAttributes requireApproval(Boolean requireApproval) {
    this.requireApproval = requireApproval;
    return this;
  }

  /**
   * Whether changes to this feature flag require approval. Setting it to <code>false</code>
   * requires the Feature Flag Approvals Override permission.
   *
   * @return requireApproval
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_REQUIRE_APPROVAL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getRequireApproval() {
    return requireApproval;
  }

  public void setRequireApproval(Boolean requireApproval) {
    this.requireApproval = requireApproval;
  }

  public UpdateFeatureFlagAttributes stalenessStatus(
      UpdateFeatureFlagStalenessStatus stalenessStatus) {
    this.stalenessStatus = stalenessStatus;
    this.unparsed |= !stalenessStatus.isValid();
    return this;
  }

  /**
   * The lifecycle to set. <code>ACTIVE</code> makes the flag temporary; <code>PERMANENT</code>
   * excludes it from staleness detection. Either value clears any snooze; omit the field to keep
   * the lifecycle. Do not copy the top-level <code>staleness_status</code> from a response into
   * this field: that legacy response field is always <code>ACTIVE</code>.
   *
   * @return stalenessStatus
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_STALENESS_STATUS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UpdateFeatureFlagStalenessStatus getStalenessStatus() {
    return stalenessStatus;
  }

  public void setStalenessStatus(UpdateFeatureFlagStalenessStatus stalenessStatus) {
    if (!stalenessStatus.isValid()) {
      this.unparsed = true;
    }
    this.stalenessStatus = stalenessStatus;
  }

  public UpdateFeatureFlagAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public UpdateFeatureFlagAttributes addTagsItem(String tagsItem) {
    if (this.tags == null) {
      this.tags = new ArrayList<>();
    }
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Tags associated with the feature flag. This field replaces the full set of existing tags; omit
   * it to leave tags unchanged, or pass an empty array to clear all tags. The owning team is set by
   * including a tag of the form <code>team:&lt;team-handle&gt;</code> in this array.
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

  public UpdateFeatureFlagAttributes variants(List<CreateVariant> variants) {
    this.variants = variants;
    if (variants != null) {
      for (CreateVariant item : variants) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public UpdateFeatureFlagAttributes addVariantsItem(CreateVariant variantsItem) {
    if (this.variants == null) {
      this.variants = new ArrayList<>();
    }
    this.variants.add(variantsItem);
    this.unparsed |= variantsItem.unparsed;
    return this;
  }

  /**
   * The complete set of variants of the feature flag. Omit it to leave variants unchanged. Variants
   * are matched by <code>key</code>: stored variants missing from the array are deleted, new keys
   * are created, and existing variants keep their IDs. Moving a name from one surviving variant to
   * another surviving variant in one request (such as swapping or chaining renames) is not
   * supported and returns 409; names freed by variants omitted from the array can be reused in the
   * same request. Must contain at least one variant.
   *
   * @return variants
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VARIANTS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<CreateVariant> getVariants() {
    return variants;
  }

  public void setVariants(List<CreateVariant> variants) {
    this.variants = variants;
    if (variants != null) {
      for (CreateVariant item : variants) {
        this.unparsed |= item.unparsed;
      }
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
   * @return UpdateFeatureFlagAttributes
   */
  @JsonAnySetter
  public UpdateFeatureFlagAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this UpdateFeatureFlagAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UpdateFeatureFlagAttributes updateFeatureFlagAttributes = (UpdateFeatureFlagAttributes) o;
    return Objects.equals(this.description, updateFeatureFlagAttributes.description)
        && Objects.equals(this.distributionChannel, updateFeatureFlagAttributes.distributionChannel)
        && Objects.equals(this.jsonSchema, updateFeatureFlagAttributes.jsonSchema)
        && Objects.equals(this.name, updateFeatureFlagAttributes.name)
        && Objects.equals(this.requireApproval, updateFeatureFlagAttributes.requireApproval)
        && Objects.equals(this.stalenessStatus, updateFeatureFlagAttributes.stalenessStatus)
        && Objects.equals(this.tags, updateFeatureFlagAttributes.tags)
        && Objects.equals(this.variants, updateFeatureFlagAttributes.variants)
        && Objects.equals(
            this.additionalProperties, updateFeatureFlagAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        description,
        distributionChannel,
        jsonSchema,
        name,
        requireApproval,
        stalenessStatus,
        tags,
        variants,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UpdateFeatureFlagAttributes {\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    distributionChannel: ")
        .append(toIndentedString(distributionChannel))
        .append("\n");
    sb.append("    jsonSchema: ").append(toIndentedString(jsonSchema)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    requireApproval: ").append(toIndentedString(requireApproval)).append("\n");
    sb.append("    stalenessStatus: ").append(toIndentedString(stalenessStatus)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    variants: ").append(toIndentedString(variants)).append("\n");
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
