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

/** Topology Map Network Path Query Test Ids Item. */
@JsonPropertyOrder({
  TopologyMapNetworkPathQueryTestIdsItem.JSON_PROPERTY_ID_TYPE,
  TopologyMapNetworkPathQueryTestIdsItem.JSON_PROPERTY_VALUE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class TopologyMapNetworkPathQueryTestIdsItem {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ID_TYPE = "id_type";
  private TopologyMapNetworkPathQueryTestIdsItemIdType idType;

  public static final String JSON_PROPERTY_VALUE = "value";
  private String value;

  public TopologyMapNetworkPathQueryTestIdsItem() {}

  @JsonCreator
  public TopologyMapNetworkPathQueryTestIdsItem(
      @JsonProperty(required = true, value = JSON_PROPERTY_ID_TYPE)
          TopologyMapNetworkPathQueryTestIdsItemIdType idType,
      @JsonProperty(required = true, value = JSON_PROPERTY_VALUE) String value) {
    this.idType = idType;
    this.unparsed |= !idType.isValid();
    this.value = value;
  }

  public TopologyMapNetworkPathQueryTestIdsItem idType(
      TopologyMapNetworkPathQueryTestIdsItemIdType idType) {
    this.idType = idType;
    this.unparsed |= !idType.isValid();
    return this;
  }

  /**
   * Topology Map Network Path Query Test Ids Item Id Type.
   *
   * @return idType
   */
  @JsonProperty(JSON_PROPERTY_ID_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public TopologyMapNetworkPathQueryTestIdsItemIdType getIdType() {
    return idType;
  }

  public void setIdType(TopologyMapNetworkPathQueryTestIdsItemIdType idType) {
    if (!idType.isValid()) {
      this.unparsed = true;
    }
    this.idType = idType;
  }

  public TopologyMapNetworkPathQueryTestIdsItem value(String value) {
    this.value = value;
    return this;
  }

  /**
   * Value.
   *
   * @return value
   */
  @JsonProperty(JSON_PROPERTY_VALUE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getValue() {
    return value;
  }

  public void setValue(String value) {
    this.value = value;
  }

  /** Return true if this TopologyMapNetworkPathQueryTestIdsItem object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TopologyMapNetworkPathQueryTestIdsItem topologyMapNetworkPathQueryTestIdsItem =
        (TopologyMapNetworkPathQueryTestIdsItem) o;
    return Objects.equals(this.idType, topologyMapNetworkPathQueryTestIdsItem.idType)
        && Objects.equals(this.value, topologyMapNetworkPathQueryTestIdsItem.value);
  }

  @Override
  public int hashCode() {
    return Objects.hash(idType, value);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TopologyMapNetworkPathQueryTestIdsItem {\n");
    sb.append("    idType: ").append(toIndentedString(idType)).append("\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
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
