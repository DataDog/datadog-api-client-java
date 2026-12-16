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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Attributes for creating an incident postmortem. Send <code>title</code> and <code>document_url
 * </code> to link an existing document, or <code>postmortem_template_id</code> to generate one from
 * a template.
 */
@JsonPropertyOrder({
  IncidentPostmortemCreateAttributes.JSON_PROPERTY_CELLS,
  IncidentPostmortemCreateAttributes.JSON_PROPERTY_CONTENT,
  IncidentPostmortemCreateAttributes.JSON_PROPERTY_DOCUMENT_URL,
  IncidentPostmortemCreateAttributes.JSON_PROPERTY_POSTMORTEM_TEMPLATE_ID,
  IncidentPostmortemCreateAttributes.JSON_PROPERTY_TITLE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IncidentPostmortemCreateAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CELLS = "cells";
  private List<PostmortemCell> cells = null;

  public static final String JSON_PROPERTY_CONTENT = "content";
  private String content;

  public static final String JSON_PROPERTY_DOCUMENT_URL = "document_url";
  private String documentUrl;

  public static final String JSON_PROPERTY_POSTMORTEM_TEMPLATE_ID = "postmortem_template_id";
  private UUID postmortemTemplateId;

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public IncidentPostmortemCreateAttributes cells(List<PostmortemCell> cells) {
    this.cells = cells;
    if (cells != null) {
      for (PostmortemCell item : cells) {
        this.unparsed |= item.unparsed;
      }
    }
    return this;
  }

  public IncidentPostmortemCreateAttributes addCellsItem(PostmortemCell cellsItem) {
    if (this.cells == null) {
      this.cells = new ArrayList<>();
    }
    this.cells.add(cellsItem);
    this.unparsed |= cellsItem.unparsed;
    return this;
  }

  /**
   * The postmortem cells, for templates stored in Datadog Notebooks.
   *
   * @return cells
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CELLS)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<PostmortemCell> getCells() {
    return cells;
  }

  public void setCells(List<PostmortemCell> cells) {
    this.cells = cells;
    if (cells != null) {
      for (PostmortemCell item : cells) {
        this.unparsed |= item.unparsed;
      }
    }
  }

  public IncidentPostmortemCreateAttributes content(String content) {
    this.content = content;
    return this;
  }

  /**
   * The postmortem content in Markdown, for templates stored in Confluence, Google Docs, or Notion.
   *
   * @return content
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_CONTENT)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getContent() {
    return content;
  }

  public void setContent(String content) {
    this.content = content;
  }

  public IncidentPostmortemCreateAttributes documentUrl(String documentUrl) {
    this.documentUrl = documentUrl;
    return this;
  }

  /**
   * The URL of an existing postmortem document to link. Ignored when <code>postmortem_template_id
   * </code> is set.
   *
   * @return documentUrl
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DOCUMENT_URL)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getDocumentUrl() {
    return documentUrl;
  }

  public void setDocumentUrl(String documentUrl) {
    this.documentUrl = documentUrl;
  }

  public IncidentPostmortemCreateAttributes postmortemTemplateId(UUID postmortemTemplateId) {
    this.postmortemTemplateId = postmortemTemplateId;
    return this;
  }

  /**
   * The ID of the postmortem template to generate the document from.
   *
   * @return postmortemTemplateId
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_POSTMORTEM_TEMPLATE_ID)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public UUID getPostmortemTemplateId() {
    return postmortemTemplateId;
  }

  public void setPostmortemTemplateId(UUID postmortemTemplateId) {
    this.postmortemTemplateId = postmortemTemplateId;
  }

  public IncidentPostmortemCreateAttributes title(String title) {
    this.title = title;
    return this;
  }

  /**
   * The title of the postmortem. Required with <code>document_url</code>. Ignored for Datadog
   * Notebooks templates, which name the notebook after the incident.
   *
   * @return title
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_TITLE)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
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
   * @return IncidentPostmortemCreateAttributes
   */
  @JsonAnySetter
  public IncidentPostmortemCreateAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IncidentPostmortemCreateAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IncidentPostmortemCreateAttributes incidentPostmortemCreateAttributes =
        (IncidentPostmortemCreateAttributes) o;
    return Objects.equals(this.cells, incidentPostmortemCreateAttributes.cells)
        && Objects.equals(this.content, incidentPostmortemCreateAttributes.content)
        && Objects.equals(this.documentUrl, incidentPostmortemCreateAttributes.documentUrl)
        && Objects.equals(
            this.postmortemTemplateId, incidentPostmortemCreateAttributes.postmortemTemplateId)
        && Objects.equals(this.title, incidentPostmortemCreateAttributes.title)
        && Objects.equals(
            this.additionalProperties, incidentPostmortemCreateAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        cells, content, documentUrl, postmortemTemplateId, title, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IncidentPostmortemCreateAttributes {\n");
    sb.append("    cells: ").append(toIndentedString(cells)).append("\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
    sb.append("    documentUrl: ").append(toIndentedString(documentUrl)).append("\n");
    sb.append("    postmortemTemplateId: ")
        .append(toIndentedString(postmortemTemplateId))
        .append("\n");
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
