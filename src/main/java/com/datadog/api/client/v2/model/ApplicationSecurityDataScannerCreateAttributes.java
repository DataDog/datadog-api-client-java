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
 * The attributes of a new custom API data scanner. At least one of <code>key</code> or <code>value
 * </code> is required. New scanners start enabled.
 */
@JsonPropertyOrder({
  ApplicationSecurityDataScannerCreateAttributes.JSON_PROPERTY_DESCRIPTION,
  ApplicationSecurityDataScannerCreateAttributes.JSON_PROPERTY_KEY,
  ApplicationSecurityDataScannerCreateAttributes.JSON_PROPERTY_NAME,
  ApplicationSecurityDataScannerCreateAttributes.JSON_PROPERTY_TAGS,
  ApplicationSecurityDataScannerCreateAttributes.JSON_PROPERTY_VALUE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ApplicationSecurityDataScannerCreateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_KEY = "key";
  private ApplicationSecurityDataScannerCondition key;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private ApplicationSecurityDataScannerTags tags;

  public static final String JSON_PROPERTY_VALUE = "value";
  private ApplicationSecurityDataScannerCondition value;

  public ApplicationSecurityDataScannerCreateAttributes() {}

  @JsonCreator
  public ApplicationSecurityDataScannerCreateAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_TAGS)
          ApplicationSecurityDataScannerTags tags) {
    this.name = name;
    this.tags = tags;
    this.unparsed |= tags.unparsed;
  }

  public ApplicationSecurityDataScannerCreateAttributes description(String description) {
    this.description = description;
    return this;
  }

  /**
   * The description of the API data scanner.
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

  public ApplicationSecurityDataScannerCreateAttributes key(
      ApplicationSecurityDataScannerCondition key) {
    this.key = key;
    this.unparsed |= key.unparsed;
    return this;
  }

  /**
   * A condition matched by an API data scanner.
   *
   * @return key
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_KEY)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ApplicationSecurityDataScannerCondition getKey() {
    return key;
  }

  public void setKey(ApplicationSecurityDataScannerCondition key) {
    this.key = key;
    if (key != null) {
      this.unparsed |= key.unparsed;
    }
  }

  public ApplicationSecurityDataScannerCreateAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the API data scanner.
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

  public ApplicationSecurityDataScannerCreateAttributes tags(
      ApplicationSecurityDataScannerTags tags) {
    this.tags = tags;
    this.unparsed |= tags.unparsed;
    return this;
  }

  /**
   * The tags of the API data scanner. <code>category</code> and <code>type</code> are required;
   * other tags are kept as given.
   *
   * @return tags
   */
  @JsonProperty(JSON_PROPERTY_TAGS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ApplicationSecurityDataScannerTags getTags() {
    return tags;
  }

  public void setTags(ApplicationSecurityDataScannerTags tags) {
    this.tags = tags;
    if (tags != null) {
      this.unparsed |= tags.unparsed;
    }
  }

  public ApplicationSecurityDataScannerCreateAttributes value(
      ApplicationSecurityDataScannerCondition value) {
    this.value = value;
    this.unparsed |= value.unparsed;
    return this;
  }

  /**
   * A condition matched by an API data scanner.
   *
   * @return value
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VALUE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public ApplicationSecurityDataScannerCondition getValue() {
    return value;
  }

  public void setValue(ApplicationSecurityDataScannerCondition value) {
    this.value = value;
    if (value != null) {
      this.unparsed |= value.unparsed;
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
   * @return ApplicationSecurityDataScannerCreateAttributes
   */
  @JsonAnySetter
  public ApplicationSecurityDataScannerCreateAttributes putAdditionalProperty(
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

  /** Return true if this ApplicationSecurityDataScannerCreateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ApplicationSecurityDataScannerCreateAttributes applicationSecurityDataScannerCreateAttributes =
        (ApplicationSecurityDataScannerCreateAttributes) o;
    return Objects.equals(
            this.description, applicationSecurityDataScannerCreateAttributes.description)
        && Objects.equals(this.key, applicationSecurityDataScannerCreateAttributes.key)
        && Objects.equals(this.name, applicationSecurityDataScannerCreateAttributes.name)
        && Objects.equals(this.tags, applicationSecurityDataScannerCreateAttributes.tags)
        && Objects.equals(this.value, applicationSecurityDataScannerCreateAttributes.value)
        && Objects.equals(
            this.additionalProperties,
            applicationSecurityDataScannerCreateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(description, key, name, tags, value, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ApplicationSecurityDataScannerCreateAttributes {\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    key: ").append(toIndentedString(key)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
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
