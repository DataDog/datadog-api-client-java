/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;

/** Apm Recommendations Stream Group By. */
@JsonPropertyOrder({
  ApmRecommendationsStreamGroupBy.JSON_PROPERTY_KEY,
  ApmRecommendationsStreamGroupBy.JSON_PROPERTY_TYPE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class ApmRecommendationsStreamGroupBy {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_KEY = "key";
  private String key;

  public static final String JSON_PROPERTY_TYPE = "type";
  private ApmRecommendationsStreamGroupByType type;

  public ApmRecommendationsStreamGroupBy() {}

  @JsonCreator
  public ApmRecommendationsStreamGroupBy(
      @JsonProperty(required = true, value = JSON_PROPERTY_KEY) String key,
      @JsonProperty(required = true, value = JSON_PROPERTY_TYPE)
          ApmRecommendationsStreamGroupByType type) {
    this.key = key;
    this.type = type;
    this.unparsed |= !type.isValid();
  }

  public ApmRecommendationsStreamGroupBy key(String key) {
    this.key = key;
    return this;
  }

  /**
   * The Software Catalog tag key.
   *
   * @return key
   */
  @JsonProperty(JSON_PROPERTY_KEY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getKey() {
    return key;
  }

  public void setKey(String key) {
    this.key = key;
  }

  public ApmRecommendationsStreamGroupBy type(ApmRecommendationsStreamGroupByType type) {
    this.type = type;
    this.unparsed |= !type.isValid();
    return this;
  }

  /**
   * Type discriminator.
   *
   * @return type
   */
  @JsonProperty(JSON_PROPERTY_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ApmRecommendationsStreamGroupByType getType() {
    return type;
  }

  public void setType(ApmRecommendationsStreamGroupByType type) {
    if (!type.isValid()) {
      this.unparsed = true;
    }
    this.type = type;
  }

  /** Return true if this ApmRecommendationsStreamGroupBy object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ApmRecommendationsStreamGroupBy apmRecommendationsStreamGroupBy =
        (ApmRecommendationsStreamGroupBy) o;
    return Objects.equals(this.key, apmRecommendationsStreamGroupBy.key)
        && Objects.equals(this.type, apmRecommendationsStreamGroupBy.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(key, type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ApmRecommendationsStreamGroupBy {\n");
    sb.append("    key: ").append(toIndentedString(key)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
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
