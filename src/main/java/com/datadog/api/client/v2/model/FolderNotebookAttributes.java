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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Public notebook metadata returned when listing or including direct folder contents. */
@JsonPropertyOrder({
  FolderNotebookAttributes.JSON_PROPERTY_AUTHOR,
  FolderNotebookAttributes.JSON_PROPERTY_MODIFIED_AT,
  FolderNotebookAttributes.JSON_PROPERTY_NOTEBOOK_TYPE,
  FolderNotebookAttributes.JSON_PROPERTY_TAGS,
  FolderNotebookAttributes.JSON_PROPERTY_TITLE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FolderNotebookAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AUTHOR = "author";
  private FolderAuthor author;

  public static final String JSON_PROPERTY_MODIFIED_AT = "modified_at";
  private OffsetDateTime modifiedAt;

  public static final String JSON_PROPERTY_NOTEBOOK_TYPE = "notebook_type";
  private String notebookType;

  public static final String JSON_PROPERTY_TAGS = "tags";
  private List<String> tags = new ArrayList<>();

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public FolderNotebookAttributes() {}

  @JsonCreator
  public FolderNotebookAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_AUTHOR) FolderAuthor author,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODIFIED_AT) OffsetDateTime modifiedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_NOTEBOOK_TYPE) String notebookType,
      @JsonProperty(required = true, value = JSON_PROPERTY_TAGS) List<String> tags,
      @JsonProperty(required = true, value = JSON_PROPERTY_TITLE) String title) {
    this.author = author;
    if (author != null) {
      this.unparsed |= author.unparsed;
    }
    this.modifiedAt = modifiedAt;
    if (modifiedAt != null) {}
    this.notebookType = notebookType;
    if (notebookType != null) {}
    this.tags = tags;
    if (tags != null) {}
    this.title = title;
    if (title != null) {}
  }

  public FolderNotebookAttributes author(FolderAuthor author) {
    this.author = author;
    if (author != null) {
      this.unparsed |= author.unparsed;
    }
    return this;
  }

  /**
   * The user who created the notebook folder.
   *
   * @return author
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_AUTHOR)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public FolderAuthor getAuthor() {
    return author;
  }

  public void setAuthor(FolderAuthor author) {
    this.author = author;
    if (author != null) {
      this.unparsed |= author.unparsed;
    }
  }

  public FolderNotebookAttributes modifiedAt(OffsetDateTime modifiedAt) {
    this.modifiedAt = modifiedAt;
    if (modifiedAt != null) {}
    return this;
  }

  /**
   * The notebook's last modification time, when available.
   *
   * @return modifiedAt
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_MODIFIED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getModifiedAt() {
    return modifiedAt;
  }

  public void setModifiedAt(OffsetDateTime modifiedAt) {
    this.modifiedAt = modifiedAt;
  }

  public FolderNotebookAttributes notebookType(String notebookType) {
    this.notebookType = notebookType;
    if (notebookType != null) {}
    return this;
  }

  /**
   * The notebook type.
   *
   * @return notebookType
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NOTEBOOK_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getNotebookType() {
    return notebookType;
  }

  public void setNotebookType(String notebookType) {
    this.notebookType = notebookType;
  }

  public FolderNotebookAttributes tags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  public FolderNotebookAttributes addTagsItem(String tagsItem) {
    this.tags.add(tagsItem);
    return this;
  }

  /**
   * Tags associated with a notebook in a folder.
   *
   * @return tags
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TAGS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getTags() {
    return tags;
  }

  public void setTags(List<String> tags) {
    this.tags = tags;
  }

  public FolderNotebookAttributes title(String title) {
    this.title = title;
    if (title != null) {}
    return this;
  }

  /**
   * The notebook title, when visible.
   *
   * @return title
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TITLE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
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
   * @return FolderNotebookAttributes
   */
  @JsonAnySetter
  public FolderNotebookAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this FolderNotebookAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FolderNotebookAttributes folderNotebookAttributes = (FolderNotebookAttributes) o;
    return Objects.equals(this.author, folderNotebookAttributes.author)
        && Objects.equals(this.modifiedAt, folderNotebookAttributes.modifiedAt)
        && Objects.equals(this.notebookType, folderNotebookAttributes.notebookType)
        && Objects.equals(this.tags, folderNotebookAttributes.tags)
        && Objects.equals(this.title, folderNotebookAttributes.title)
        && Objects.equals(this.additionalProperties, folderNotebookAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(author, modifiedAt, notebookType, tags, title, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FolderNotebookAttributes {\n");
    sb.append("    author: ").append(toIndentedString(author)).append("\n");
    sb.append("    modifiedAt: ").append(toIndentedString(modifiedAt)).append("\n");
    sb.append("    notebookType: ").append(toIndentedString(notebookType)).append("\n");
    sb.append("    tags: ").append(toIndentedString(tags)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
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
