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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.openapitools.jackson.nullable.JsonNullable;

/** Pagination details. */
@JsonPropertyOrder({
  ConfigurationPolicyViolationGroupsResponseMetaPage.JSON_PROPERTY_FIRST_NUMBER,
  ConfigurationPolicyViolationGroupsResponseMetaPage.JSON_PROPERTY_LAST_NUMBER,
  ConfigurationPolicyViolationGroupsResponseMetaPage.JSON_PROPERTY_NEXT_NUMBER,
  ConfigurationPolicyViolationGroupsResponseMetaPage.JSON_PROPERTY_NUMBER,
  ConfigurationPolicyViolationGroupsResponseMetaPage.JSON_PROPERTY_PREV_NUMBER,
  ConfigurationPolicyViolationGroupsResponseMetaPage.JSON_PROPERTY_SIZE,
  ConfigurationPolicyViolationGroupsResponseMetaPage.JSON_PROPERTY_TOTAL,
  ConfigurationPolicyViolationGroupsResponseMetaPage.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ConfigurationPolicyViolationGroupsResponseMetaPage {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FIRST_NUMBER = "first_number";
  private Long firstNumber;

  public static final String JSON_PROPERTY_LAST_NUMBER = "last_number";
  private JsonNullable<Long> lastNumber = JsonNullable.<Long>undefined();

  public static final String JSON_PROPERTY_NEXT_NUMBER = "next_number";
  private JsonNullable<Long> nextNumber = JsonNullable.<Long>undefined();

  public static final String JSON_PROPERTY_NUMBER = "number";
  private Long number;

  public static final String JSON_PROPERTY_PREV_NUMBER = "prev_number";
  private JsonNullable<Long> prevNumber = JsonNullable.<Long>undefined();

  public static final String JSON_PROPERTY_SIZE = "size";
  private Long size;

  public static final String JSON_PROPERTY_TOTAL = "total";
  private JsonNullable<Long> total = JsonNullable.<Long>undefined();

  public static final String JSON_PROPERTY_TYPE = "type";
  private String type;

  public ConfigurationPolicyViolationGroupsResponseMetaPage firstNumber(Long firstNumber) {
    this.firstNumber = firstNumber;
    return this;
  }

  /**
   * The first page number.
   *
   * @return firstNumber
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FIRST_NUMBER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getFirstNumber() {
    return firstNumber;
  }

  public void setFirstNumber(Long firstNumber) {
    this.firstNumber = firstNumber;
  }

  public ConfigurationPolicyViolationGroupsResponseMetaPage lastNumber(Long lastNumber) {
    this.lastNumber = JsonNullable.<Long>of(lastNumber);
    return this;
  }

  /**
   * The last page number.
   *
   * @return lastNumber
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Long getLastNumber() {
    return lastNumber.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_LAST_NUMBER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Long> getLastNumber_JsonNullable() {
    return lastNumber;
  }

  @JsonProperty(JSON_PROPERTY_LAST_NUMBER)
  public void setLastNumber_JsonNullable(JsonNullable<Long> lastNumber) {
    this.lastNumber = lastNumber;
  }

  public void setLastNumber(Long lastNumber) {
    this.lastNumber = JsonNullable.<Long>of(lastNumber);
  }

  public ConfigurationPolicyViolationGroupsResponseMetaPage nextNumber(Long nextNumber) {
    this.nextNumber = JsonNullable.<Long>of(nextNumber);
    return this;
  }

  /**
   * The next page number.
   *
   * @return nextNumber
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Long getNextNumber() {
    return nextNumber.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_NEXT_NUMBER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Long> getNextNumber_JsonNullable() {
    return nextNumber;
  }

  @JsonProperty(JSON_PROPERTY_NEXT_NUMBER)
  public void setNextNumber_JsonNullable(JsonNullable<Long> nextNumber) {
    this.nextNumber = nextNumber;
  }

  public void setNextNumber(Long nextNumber) {
    this.nextNumber = JsonNullable.<Long>of(nextNumber);
  }

  public ConfigurationPolicyViolationGroupsResponseMetaPage number(Long number) {
    this.number = number;
    return this;
  }

  /**
   * The current page number.
   *
   * @return number
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NUMBER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getNumber() {
    return number;
  }

  public void setNumber(Long number) {
    this.number = number;
  }

  public ConfigurationPolicyViolationGroupsResponseMetaPage prevNumber(Long prevNumber) {
    this.prevNumber = JsonNullable.<Long>of(prevNumber);
    return this;
  }

  /**
   * The previous page number.
   *
   * @return prevNumber
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Long getPrevNumber() {
    return prevNumber.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_PREV_NUMBER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Long> getPrevNumber_JsonNullable() {
    return prevNumber;
  }

  @JsonProperty(JSON_PROPERTY_PREV_NUMBER)
  public void setPrevNumber_JsonNullable(JsonNullable<Long> prevNumber) {
    this.prevNumber = prevNumber;
  }

  public void setPrevNumber(Long prevNumber) {
    this.prevNumber = JsonNullable.<Long>of(prevNumber);
  }

  public ConfigurationPolicyViolationGroupsResponseMetaPage size(Long size) {
    this.size = size;
    return this;
  }

  /**
   * The page size.
   *
   * @return size
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_SIZE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getSize() {
    return size;
  }

  public void setSize(Long size) {
    this.size = size;
  }

  public ConfigurationPolicyViolationGroupsResponseMetaPage total(Long total) {
    this.total = JsonNullable.<Long>of(total);
    return this;
  }

  /**
   * The total number of groups.
   *
   * @return total
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Long getTotal() {
    return total.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_TOTAL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Long> getTotal_JsonNullable() {
    return total;
  }

  @JsonProperty(JSON_PROPERTY_TOTAL)
  public void setTotal_JsonNullable(JsonNullable<Long> total) {
    this.total = total;
  }

  public void setTotal(Long total) {
    this.total = JsonNullable.<Long>of(total);
  }

  public ConfigurationPolicyViolationGroupsResponseMetaPage type(String type) {
    this.type = type;
    return this;
  }

  /**
   * The pagination type.
   *
   * @return type
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getType() {
    return type;
  }

  public void setType(String type) {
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
   * @return ConfigurationPolicyViolationGroupsResponseMetaPage
   */
  @JsonAnySetter
  public ConfigurationPolicyViolationGroupsResponseMetaPage putAdditionalProperty(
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

  /**
   * Return true if this ConfigurationPolicyViolationGroupsResponseMetaPage object is equal to o.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ConfigurationPolicyViolationGroupsResponseMetaPage
        configurationPolicyViolationGroupsResponseMetaPage =
            (ConfigurationPolicyViolationGroupsResponseMetaPage) o;
    return Objects.equals(
            this.firstNumber, configurationPolicyViolationGroupsResponseMetaPage.firstNumber)
        && Objects.equals(
            this.lastNumber, configurationPolicyViolationGroupsResponseMetaPage.lastNumber)
        && Objects.equals(
            this.nextNumber, configurationPolicyViolationGroupsResponseMetaPage.nextNumber)
        && Objects.equals(this.number, configurationPolicyViolationGroupsResponseMetaPage.number)
        && Objects.equals(
            this.prevNumber, configurationPolicyViolationGroupsResponseMetaPage.prevNumber)
        && Objects.equals(this.size, configurationPolicyViolationGroupsResponseMetaPage.size)
        && Objects.equals(this.total, configurationPolicyViolationGroupsResponseMetaPage.total)
        && Objects.equals(this.type, configurationPolicyViolationGroupsResponseMetaPage.type)
        && Objects.equals(
            this.additionalProperties,
            configurationPolicyViolationGroupsResponseMetaPage.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        firstNumber,
        lastNumber,
        nextNumber,
        number,
        prevNumber,
        size,
        total,
        type,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ConfigurationPolicyViolationGroupsResponseMetaPage {\n");
    sb.append("    firstNumber: ").append(toIndentedString(firstNumber)).append("\n");
    sb.append("    lastNumber: ").append(toIndentedString(lastNumber)).append("\n");
    sb.append("    nextNumber: ").append(toIndentedString(nextNumber)).append("\n");
    sb.append("    number: ").append(toIndentedString(number)).append("\n");
    sb.append("    prevNumber: ").append(toIndentedString(prevNumber)).append("\n");
    sb.append("    size: ").append(toIndentedString(size)).append("\n");
    sb.append("    total: ").append(toIndentedString(total)).append("\n");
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
