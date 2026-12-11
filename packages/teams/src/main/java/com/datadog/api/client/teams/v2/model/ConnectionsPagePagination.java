/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.teams.v2.model;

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

/** Page-based pagination metadata. */
@JsonPropertyOrder({
  ConnectionsPagePagination.JSON_PROPERTY_FIRST_NUMBER,
  ConnectionsPagePagination.JSON_PROPERTY_FIRST_OFFSET,
  ConnectionsPagePagination.JSON_PROPERTY_LAST_NUMBER,
  ConnectionsPagePagination.JSON_PROPERTY_LAST_OFFSET,
  ConnectionsPagePagination.JSON_PROPERTY_LIMIT,
  ConnectionsPagePagination.JSON_PROPERTY_NEXT_NUMBER,
  ConnectionsPagePagination.JSON_PROPERTY_NEXT_OFFSET,
  ConnectionsPagePagination.JSON_PROPERTY_NUMBER,
  ConnectionsPagePagination.JSON_PROPERTY_OFFSET,
  ConnectionsPagePagination.JSON_PROPERTY_PREV_NUMBER,
  ConnectionsPagePagination.JSON_PROPERTY_PREV_OFFSET,
  ConnectionsPagePagination.JSON_PROPERTY_SIZE,
  ConnectionsPagePagination.JSON_PROPERTY_TOTAL,
  ConnectionsPagePagination.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ConnectionsPagePagination {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FIRST_NUMBER = "first_number";
  private Long firstNumber;

  public static final String JSON_PROPERTY_FIRST_OFFSET = "first_offset";
  private Long firstOffset;

  public static final String JSON_PROPERTY_LAST_NUMBER = "last_number";
  private Long lastNumber;

  public static final String JSON_PROPERTY_LAST_OFFSET = "last_offset";
  private JsonNullable<Long> lastOffset = JsonNullable.<Long>undefined();

  public static final String JSON_PROPERTY_LIMIT = "limit";
  private Long limit;

  public static final String JSON_PROPERTY_NEXT_NUMBER = "next_number";
  private JsonNullable<Long> nextNumber = JsonNullable.<Long>undefined();

  public static final String JSON_PROPERTY_NEXT_OFFSET = "next_offset";
  private JsonNullable<Long> nextOffset = JsonNullable.<Long>undefined();

  public static final String JSON_PROPERTY_NUMBER = "number";
  private Long number;

  public static final String JSON_PROPERTY_OFFSET = "offset";
  private Long offset;

  public static final String JSON_PROPERTY_PREV_NUMBER = "prev_number";
  private JsonNullable<Long> prevNumber = JsonNullable.<Long>undefined();

  public static final String JSON_PROPERTY_PREV_OFFSET = "prev_offset";
  private JsonNullable<Long> prevOffset = JsonNullable.<Long>undefined();

  public static final String JSON_PROPERTY_SIZE = "size";
  private Long size;

  public static final String JSON_PROPERTY_TOTAL = "total";
  private Long total;

  public static final String JSON_PROPERTY_TYPE = "type";
  private String type;

  public ConnectionsPagePagination firstNumber(Long firstNumber) {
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

  public ConnectionsPagePagination firstOffset(Long firstOffset) {
    this.firstOffset = firstOffset;
    return this;
  }

  /**
   * The first offset.
   *
   * @return firstOffset
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_FIRST_OFFSET)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getFirstOffset() {
    return firstOffset;
  }

  public void setFirstOffset(Long firstOffset) {
    this.firstOffset = firstOffset;
  }

  public ConnectionsPagePagination lastNumber(Long lastNumber) {
    this.lastNumber = lastNumber;
    return this;
  }

  /**
   * The last page number.
   *
   * @return lastNumber
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_LAST_NUMBER)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getLastNumber() {
    return lastNumber;
  }

  public void setLastNumber(Long lastNumber) {
    this.lastNumber = lastNumber;
  }

  public ConnectionsPagePagination lastOffset(Long lastOffset) {
    this.lastOffset = JsonNullable.<Long>of(lastOffset);
    return this;
  }

  /**
   * The last offset.
   *
   * @return lastOffset
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Long getLastOffset() {
    return lastOffset.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_LAST_OFFSET)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Long> getLastOffset_JsonNullable() {
    return lastOffset;
  }

  @JsonProperty(JSON_PROPERTY_LAST_OFFSET)
  public void setLastOffset_JsonNullable(JsonNullable<Long> lastOffset) {
    this.lastOffset = lastOffset;
  }

  public void setLastOffset(Long lastOffset) {
    this.lastOffset = JsonNullable.<Long>of(lastOffset);
  }

  public ConnectionsPagePagination limit(Long limit) {
    this.limit = limit;
    return this;
  }

  /**
   * The page limit, when offset pagination is used.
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

  public ConnectionsPagePagination nextNumber(Long nextNumber) {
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

  public ConnectionsPagePagination nextOffset(Long nextOffset) {
    this.nextOffset = JsonNullable.<Long>of(nextOffset);
    return this;
  }

  /**
   * The next offset.
   *
   * @return nextOffset
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Long getNextOffset() {
    return nextOffset.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_NEXT_OFFSET)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Long> getNextOffset_JsonNullable() {
    return nextOffset;
  }

  @JsonProperty(JSON_PROPERTY_NEXT_OFFSET)
  public void setNextOffset_JsonNullable(JsonNullable<Long> nextOffset) {
    this.nextOffset = nextOffset;
  }

  public void setNextOffset(Long nextOffset) {
    this.nextOffset = JsonNullable.<Long>of(nextOffset);
  }

  public ConnectionsPagePagination number(Long number) {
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

  public ConnectionsPagePagination offset(Long offset) {
    this.offset = offset;
    return this;
  }

  /**
   * The current offset, when offset pagination is used.
   *
   * @return offset
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_OFFSET)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getOffset() {
    return offset;
  }

  public void setOffset(Long offset) {
    this.offset = offset;
  }

  public ConnectionsPagePagination prevNumber(Long prevNumber) {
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

  public ConnectionsPagePagination prevOffset(Long prevOffset) {
    this.prevOffset = JsonNullable.<Long>of(prevOffset);
    return this;
  }

  /**
   * The previous offset.
   *
   * @return prevOffset
   */
  @jakarta.annotation.Nullable
  @JsonIgnore
  public Long getPrevOffset() {
    return prevOffset.orElse(null);
  }

  @JsonProperty(JSON_PROPERTY_PREV_OFFSET)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Long> getPrevOffset_JsonNullable() {
    return prevOffset;
  }

  @JsonProperty(JSON_PROPERTY_PREV_OFFSET)
  public void setPrevOffset_JsonNullable(JsonNullable<Long> prevOffset) {
    this.prevOffset = prevOffset;
  }

  public void setPrevOffset(Long prevOffset) {
    this.prevOffset = JsonNullable.<Long>of(prevOffset);
  }

  public ConnectionsPagePagination size(Long size) {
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

  public ConnectionsPagePagination total(Long total) {
    this.total = total;
    return this;
  }

  /**
   * Total connections matching request.
   *
   * @return total
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TOTAL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Long getTotal() {
    return total;
  }

  public void setTotal(Long total) {
    this.total = total;
  }

  public ConnectionsPagePagination type(String type) {
    this.type = type;
    return this;
  }

  /**
   * Pagination type.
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
   * @return ConnectionsPagePagination
   */
  @JsonAnySetter
  public ConnectionsPagePagination putAdditionalProperty(String key, Object value) {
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

  /** Return true if this ConnectionsPagePagination object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ConnectionsPagePagination connectionsPagePagination = (ConnectionsPagePagination) o;
    return Objects.equals(this.firstNumber, connectionsPagePagination.firstNumber)
        && Objects.equals(this.firstOffset, connectionsPagePagination.firstOffset)
        && Objects.equals(this.lastNumber, connectionsPagePagination.lastNumber)
        && Objects.equals(this.lastOffset, connectionsPagePagination.lastOffset)
        && Objects.equals(this.limit, connectionsPagePagination.limit)
        && Objects.equals(this.nextNumber, connectionsPagePagination.nextNumber)
        && Objects.equals(this.nextOffset, connectionsPagePagination.nextOffset)
        && Objects.equals(this.number, connectionsPagePagination.number)
        && Objects.equals(this.offset, connectionsPagePagination.offset)
        && Objects.equals(this.prevNumber, connectionsPagePagination.prevNumber)
        && Objects.equals(this.prevOffset, connectionsPagePagination.prevOffset)
        && Objects.equals(this.size, connectionsPagePagination.size)
        && Objects.equals(this.total, connectionsPagePagination.total)
        && Objects.equals(this.type, connectionsPagePagination.type)
        && Objects.equals(
            this.additionalProperties, connectionsPagePagination.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        firstNumber,
        firstOffset,
        lastNumber,
        lastOffset,
        limit,
        nextNumber,
        nextOffset,
        number,
        offset,
        prevNumber,
        prevOffset,
        size,
        total,
        type,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ConnectionsPagePagination {\n");
    sb.append("    firstNumber: ").append(toIndentedString(firstNumber)).append("\n");
    sb.append("    firstOffset: ").append(toIndentedString(firstOffset)).append("\n");
    sb.append("    lastNumber: ").append(toIndentedString(lastNumber)).append("\n");
    sb.append("    lastOffset: ").append(toIndentedString(lastOffset)).append("\n");
    sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
    sb.append("    nextNumber: ").append(toIndentedString(nextNumber)).append("\n");
    sb.append("    nextOffset: ").append(toIndentedString(nextOffset)).append("\n");
    sb.append("    number: ").append(toIndentedString(number)).append("\n");
    sb.append("    offset: ").append(toIndentedString(offset)).append("\n");
    sb.append("    prevNumber: ").append(toIndentedString(prevNumber)).append("\n");
    sb.append("    prevOffset: ").append(toIndentedString(prevOffset)).append("\n");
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
