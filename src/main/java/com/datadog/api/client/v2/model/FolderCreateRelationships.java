/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;

/** Existing notebooks and folders to add to the new folder. */
@JsonPropertyOrder({FolderCreateRelationships.JSON_PROPERTY_ITEMS})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FolderCreateRelationships {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_ITEMS = "items";
  private FolderItemsRequest items;

  public FolderCreateRelationships items(FolderItemsRequest items) {
    this.items = items;
    this.unparsed |= items.unparsed;
    return this;
  }

  /**
   * Notebook and nested folder resource identifiers for a create, add, or remove operation.
   *
   * @return items
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ITEMS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public FolderItemsRequest getItems() {
    return items;
  }

  public void setItems(FolderItemsRequest items) {
    this.items = items;
    if (items != null) {
      this.unparsed |= items.unparsed;
    }
  }

  /** Return true if this FolderCreateRelationships object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FolderCreateRelationships folderCreateRelationships = (FolderCreateRelationships) o;
    return Objects.equals(this.items, folderCreateRelationships.items);
  }

  @Override
  public int hashCode() {
    return Objects.hash(items);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FolderCreateRelationships {\n");
    sb.append("    items: ").append(toIndentedString(items)).append("\n");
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
