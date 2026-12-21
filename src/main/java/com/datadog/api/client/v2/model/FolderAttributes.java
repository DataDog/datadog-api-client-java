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
import java.util.UUID;

/** Notebook folder metadata. */
@JsonPropertyOrder({
  FolderAttributes.JSON_PROPERTY_AUTHOR,
  FolderAttributes.JSON_PROPERTY_AUTHOR_ID,
  FolderAttributes.JSON_PROPERTY_BREADCRUMBS,
  FolderAttributes.JSON_PROPERTY_CREATED_AT,
  FolderAttributes.JSON_PROPERTY_DESCRIPTION,
  FolderAttributes.JSON_PROPERTY_FOLDER_COUNT,
  FolderAttributes.JSON_PROPERTY_IS_FAVORITED,
  FolderAttributes.JSON_PROPERTY_MODIFIED_AT,
  FolderAttributes.JSON_PROPERTY_NAME,
  FolderAttributes.JSON_PROPERTY_NOTEBOOK_COUNT,
  FolderAttributes.JSON_PROPERTY_QUERY,
  FolderAttributes.JSON_PROPERTY_ROOT_FOLDER_ID
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FolderAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_AUTHOR = "author";
  private FolderAuthor author;

  public static final String JSON_PROPERTY_AUTHOR_ID = "author_id";
  private UUID authorId;

  public static final String JSON_PROPERTY_BREADCRUMBS = "breadcrumbs";
  private List<FolderBreadcrumb> breadcrumbs = new ArrayList<>();

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  private String description;

  public static final String JSON_PROPERTY_FOLDER_COUNT = "folder_count";
  private Long folderCount;

  public static final String JSON_PROPERTY_IS_FAVORITED = "is_favorited";
  private Boolean isFavorited;

  public static final String JSON_PROPERTY_MODIFIED_AT = "modified_at";
  private OffsetDateTime modifiedAt;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_NOTEBOOK_COUNT = "notebook_count";
  private Long notebookCount;

  public static final String JSON_PROPERTY_QUERY = "query";
  private Map<String, Object> query = new HashMap<String, Object>();

  public static final String JSON_PROPERTY_ROOT_FOLDER_ID = "root_folder_id";
  private UUID rootFolderId;

  public FolderAttributes() {}

  @JsonCreator
  public FolderAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_AUTHOR) FolderAuthor author,
      @JsonProperty(required = true, value = JSON_PROPERTY_AUTHOR_ID) UUID authorId,
      @JsonProperty(required = true, value = JSON_PROPERTY_BREADCRUMBS)
          List<FolderBreadcrumb> breadcrumbs,
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED_AT) OffsetDateTime createdAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_DESCRIPTION) String description,
      @JsonProperty(required = true, value = JSON_PROPERTY_FOLDER_COUNT) Long folderCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_IS_FAVORITED) Boolean isFavorited,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODIFIED_AT) OffsetDateTime modifiedAt,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_NOTEBOOK_COUNT) Long notebookCount,
      @JsonProperty(required = true, value = JSON_PROPERTY_QUERY) Map<String, Object> query,
      @JsonProperty(required = true, value = JSON_PROPERTY_ROOT_FOLDER_ID) UUID rootFolderId) {
    this.author = author;
    if (author != null) {
      this.unparsed |= author.unparsed;
    }
    this.authorId = authorId;
    this.breadcrumbs = breadcrumbs;
    for (FolderBreadcrumb item : breadcrumbs) {
      this.unparsed |= item.unparsed;
    }
    this.createdAt = createdAt;
    this.description = description;
    if (description != null) {}
    this.folderCount = folderCount;
    this.isFavorited = isFavorited;
    this.modifiedAt = modifiedAt;
    this.name = name;
    this.notebookCount = notebookCount;
    if (notebookCount != null) {}
    this.query = query;
    if (query != null) {}
    this.rootFolderId = rootFolderId;
    if (rootFolderId != null) {}
  }

  public FolderAttributes author(FolderAuthor author) {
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

  public FolderAttributes authorId(UUID authorId) {
    this.authorId = authorId;
    return this;
  }

  /**
   * The UUID of the user who created the notebook folder.
   *
   * @return authorId
   */
  @JsonProperty(JSON_PROPERTY_AUTHOR_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getAuthorId() {
    return authorId;
  }

  public void setAuthorId(UUID authorId) {
    this.authorId = authorId;
  }

  public FolderAttributes breadcrumbs(List<FolderBreadcrumb> breadcrumbs) {
    this.breadcrumbs = breadcrumbs;
    for (FolderBreadcrumb item : breadcrumbs) {
      this.unparsed |= item.unparsed;
    }
    return this;
  }

  public FolderAttributes addBreadcrumbsItem(FolderBreadcrumb breadcrumbsItem) {
    this.breadcrumbs.add(breadcrumbsItem);
    this.unparsed |= breadcrumbsItem.unparsed;
    return this;
  }

  /**
   * Notebook folder ancestors ordered from the root folder to the immediate parent.
   *
   * @return breadcrumbs
   */
  @JsonProperty(JSON_PROPERTY_BREADCRUMBS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<FolderBreadcrumb> getBreadcrumbs() {
    return breadcrumbs;
  }

  public void setBreadcrumbs(List<FolderBreadcrumb> breadcrumbs) {
    this.breadcrumbs = breadcrumbs;
    if (breadcrumbs != null) {
      for (FolderBreadcrumb item : breadcrumbs) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public FolderAttributes createdAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * The notebook folder creation time.
   *
   * @return createdAt
   */
  @JsonProperty(JSON_PROPERTY_CREATED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public FolderAttributes description(String description) {
    this.description = description;
    if (description != null) {}
    return this;
  }

  /**
   * Optional freeform text describing the notebook folder.
   *
   * @return description
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DESCRIPTION)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public FolderAttributes folderCount(Long folderCount) {
    this.folderCount = folderCount;
    return this;
  }

  /**
   * The number of active nested notebook folders. minimum: 0
   *
   * @return folderCount
   */
  @JsonProperty(JSON_PROPERTY_FOLDER_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getFolderCount() {
    return folderCount;
  }

  public void setFolderCount(Long folderCount) {
    this.folderCount = folderCount;
  }

  public FolderAttributes isFavorited(Boolean isFavorited) {
    this.isFavorited = isFavorited;
    return this;
  }

  /**
   * Whether the requesting user has favorited the notebook folder.
   *
   * @return isFavorited
   */
  @JsonProperty(JSON_PROPERTY_IS_FAVORITED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getIsFavorited() {
    return isFavorited;
  }

  public void setIsFavorited(Boolean isFavorited) {
    this.isFavorited = isFavorited;
  }

  public FolderAttributes modifiedAt(OffsetDateTime modifiedAt) {
    this.modifiedAt = modifiedAt;
    return this;
  }

  /**
   * The notebook folder last modification time.
   *
   * @return modifiedAt
   */
  @JsonProperty(JSON_PROPERTY_MODIFIED_AT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getModifiedAt() {
    return modifiedAt;
  }

  public void setModifiedAt(OffsetDateTime modifiedAt) {
    this.modifiedAt = modifiedAt;
  }

  public FolderAttributes name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The notebook folder display name.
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

  public FolderAttributes notebookCount(Long notebookCount) {
    this.notebookCount = notebookCount;
    if (notebookCount != null) {}
    return this;
  }

  /**
   * The non-negative count of notebooks visible to the requesting user. Mutation responses can
   * return null when the operation does not hydrate authorization-aware counts.
   *
   * @return notebookCount
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NOTEBOOK_COUNT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getNotebookCount() {
    return notebookCount;
  }

  public void setNotebookCount(Long notebookCount) {
    this.notebookCount = notebookCount;
  }

  public FolderAttributes query(Map<String, Object> query) {
    this.query = query;
    if (query != null) {}
    return this;
  }

  public FolderAttributes putQueryItem(String key, Object queryItem) {
    this.query.put(key, queryItem);
    return this;
  }

  /**
   * A saved query associated with a notebook folder.
   *
   * @return query
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_QUERY)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Map<String, Object> getQuery() {
    return query;
  }

  public void setQuery(Map<String, Object> query) {
    this.query = query;
  }

  public FolderAttributes rootFolderId(UUID rootFolderId) {
    this.rootFolderId = rootFolderId;
    if (rootFolderId != null) {}
    return this;
  }

  /**
   * The root ancestor UUID, or null when this notebook folder is a root.
   *
   * @return rootFolderId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ROOT_FOLDER_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getRootFolderId() {
    return rootFolderId;
  }

  public void setRootFolderId(UUID rootFolderId) {
    this.rootFolderId = rootFolderId;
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
   * @return FolderAttributes
   */
  @JsonAnySetter
  public FolderAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this FolderAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FolderAttributes folderAttributes = (FolderAttributes) o;
    return Objects.equals(this.author, folderAttributes.author)
        && Objects.equals(this.authorId, folderAttributes.authorId)
        && Objects.equals(this.breadcrumbs, folderAttributes.breadcrumbs)
        && Objects.equals(this.createdAt, folderAttributes.createdAt)
        && Objects.equals(this.description, folderAttributes.description)
        && Objects.equals(this.folderCount, folderAttributes.folderCount)
        && Objects.equals(this.isFavorited, folderAttributes.isFavorited)
        && Objects.equals(this.modifiedAt, folderAttributes.modifiedAt)
        && Objects.equals(this.name, folderAttributes.name)
        && Objects.equals(this.notebookCount, folderAttributes.notebookCount)
        && Objects.equals(this.query, folderAttributes.query)
        && Objects.equals(this.rootFolderId, folderAttributes.rootFolderId)
        && Objects.equals(this.additionalProperties, folderAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        author,
        authorId,
        breadcrumbs,
        createdAt,
        description,
        folderCount,
        isFavorited,
        modifiedAt,
        name,
        notebookCount,
        query,
        rootFolderId,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FolderAttributes {\n");
    sb.append("    author: ").append(toIndentedString(author)).append("\n");
    sb.append("    authorId: ").append(toIndentedString(authorId)).append("\n");
    sb.append("    breadcrumbs: ").append(toIndentedString(breadcrumbs)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    folderCount: ").append(toIndentedString(folderCount)).append("\n");
    sb.append("    isFavorited: ").append(toIndentedString(isFavorited)).append("\n");
    sb.append("    modifiedAt: ").append(toIndentedString(modifiedAt)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    notebookCount: ").append(toIndentedString(notebookCount)).append("\n");
    sb.append("    query: ").append(toIndentedString(query)).append("\n");
    sb.append("    rootFolderId: ").append(toIndentedString(rootFolderId)).append("\n");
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
