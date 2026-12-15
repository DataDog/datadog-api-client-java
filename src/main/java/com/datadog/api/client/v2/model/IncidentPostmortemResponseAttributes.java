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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Attributes of an incident postmortem. */
@JsonPropertyOrder({
  IncidentPostmortemResponseAttributes.JSON_PROPERTY_CREATED,
  IncidentPostmortemResponseAttributes.JSON_PROPERTY_DOCUMENT_ID,
  IncidentPostmortemResponseAttributes.JSON_PROPERTY_DOCUMENT_TYPE,
  IncidentPostmortemResponseAttributes.JSON_PROPERTY_DOCUMENT_URL,
  IncidentPostmortemResponseAttributes.JSON_PROPERTY_MODIFIED,
  IncidentPostmortemResponseAttributes.JSON_PROPERTY_STATUS,
  IncidentPostmortemResponseAttributes.JSON_PROPERTY_TITLE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IncidentPostmortemResponseAttributes {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_CREATED = "created";
  private OffsetDateTime created;

  public static final String JSON_PROPERTY_DOCUMENT_ID = "document_id";
  private String documentId;

  public static final String JSON_PROPERTY_DOCUMENT_TYPE = "document_type";
  private String documentType;

  public static final String JSON_PROPERTY_DOCUMENT_URL = "document_url";
  private String documentUrl;

  public static final String JSON_PROPERTY_MODIFIED = "modified";
  private OffsetDateTime modified;

  public static final String JSON_PROPERTY_STATUS = "status";
  private IncidentPostmortemStatus status;

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public IncidentPostmortemResponseAttributes() {}

  @JsonCreator
  public IncidentPostmortemResponseAttributes(
      @JsonProperty(required = true, value = JSON_PROPERTY_CREATED) OffsetDateTime created,
      @JsonProperty(required = true, value = JSON_PROPERTY_DOCUMENT_ID) String documentId,
      @JsonProperty(required = true, value = JSON_PROPERTY_DOCUMENT_TYPE) String documentType,
      @JsonProperty(required = true, value = JSON_PROPERTY_DOCUMENT_URL) String documentUrl,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODIFIED) OffsetDateTime modified,
      @JsonProperty(required = true, value = JSON_PROPERTY_STATUS) IncidentPostmortemStatus status,
      @JsonProperty(required = true, value = JSON_PROPERTY_TITLE) String title) {
    this.created = created;
    this.documentId = documentId;
    this.documentType = documentType;
    this.documentUrl = documentUrl;
    this.modified = modified;
    this.status = status;
    this.unparsed |= !status.isValid();
    this.title = title;
  }

  public IncidentPostmortemResponseAttributes created(OffsetDateTime created) {
    this.created = created;
    return this;
  }

  /**
   * Timestamp when the postmortem was created.
   *
   * @return created
   */
  @JsonProperty(JSON_PROPERTY_CREATED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getCreated() {
    return created;
  }

  public void setCreated(OffsetDateTime created) {
    this.created = created;
  }

  public IncidentPostmortemResponseAttributes documentId(String documentId) {
    this.documentId = documentId;
    return this;
  }

  /**
   * The ID of the postmortem document in the platform that stores it. Empty when the platform is
   * not recognized.
   *
   * @return documentId
   */
  @JsonProperty(JSON_PROPERTY_DOCUMENT_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDocumentId() {
    return documentId;
  }

  public void setDocumentId(String documentId) {
    this.documentId = documentId;
  }

  public IncidentPostmortemResponseAttributes documentType(String documentType) {
    this.documentType = documentType;
    return this;
  }

  /**
   * The platform that stores the postmortem document: <code>datadog_notebooks</code>, <code>
   * confluence</code>, <code>google_docs</code>, or <code>notion</code>. Empty when the platform is
   * not recognized.
   *
   * @return documentType
   */
  @JsonProperty(JSON_PROPERTY_DOCUMENT_TYPE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDocumentType() {
    return documentType;
  }

  public void setDocumentType(String documentType) {
    this.documentType = documentType;
  }

  public IncidentPostmortemResponseAttributes documentUrl(String documentUrl) {
    this.documentUrl = documentUrl;
    return this;
  }

  /**
   * The URL of the postmortem document.
   *
   * @return documentUrl
   */
  @JsonProperty(JSON_PROPERTY_DOCUMENT_URL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDocumentUrl() {
    return documentUrl;
  }

  public void setDocumentUrl(String documentUrl) {
    this.documentUrl = documentUrl;
  }

  public IncidentPostmortemResponseAttributes modified(OffsetDateTime modified) {
    this.modified = modified;
    return this;
  }

  /**
   * Timestamp when the postmortem was last modified.
   *
   * @return modified
   */
  @JsonProperty(JSON_PROPERTY_MODIFIED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getModified() {
    return modified;
  }

  public void setModified(OffsetDateTime modified) {
    this.modified = modified;
  }

  public IncidentPostmortemResponseAttributes status(IncidentPostmortemStatus status) {
    this.status = status;
    this.unparsed |= !status.isValid();
    return this;
  }

  /**
   * The review status of the postmortem.
   *
   * @return status
   */
  @JsonProperty(JSON_PROPERTY_STATUS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public IncidentPostmortemStatus getStatus() {
    return status;
  }

  public void setStatus(IncidentPostmortemStatus status) {
    if (!status.isValid()) {
      this.unparsed = true;
    }
    this.status = status;
  }

  public IncidentPostmortemResponseAttributes title(String title) {
    this.title = title;
    return this;
  }

  /**
   * The title of the postmortem document.
   *
   * @return title
   */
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
   * @return IncidentPostmortemResponseAttributes
   */
  @JsonAnySetter
  public IncidentPostmortemResponseAttributes putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IncidentPostmortemResponseAttributes object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IncidentPostmortemResponseAttributes incidentPostmortemResponseAttributes =
        (IncidentPostmortemResponseAttributes) o;
    return Objects.equals(this.created, incidentPostmortemResponseAttributes.created)
        && Objects.equals(this.documentId, incidentPostmortemResponseAttributes.documentId)
        && Objects.equals(this.documentType, incidentPostmortemResponseAttributes.documentType)
        && Objects.equals(this.documentUrl, incidentPostmortemResponseAttributes.documentUrl)
        && Objects.equals(this.modified, incidentPostmortemResponseAttributes.modified)
        && Objects.equals(this.status, incidentPostmortemResponseAttributes.status)
        && Objects.equals(this.title, incidentPostmortemResponseAttributes.title)
        && Objects.equals(
            this.additionalProperties, incidentPostmortemResponseAttributes.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        created,
        documentId,
        documentType,
        documentUrl,
        modified,
        status,
        title,
        additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IncidentPostmortemResponseAttributes {\n");
    sb.append("    created: ").append(toIndentedString(created)).append("\n");
    sb.append("    documentId: ").append(toIndentedString(documentId)).append("\n");
    sb.append("    documentType: ").append(toIndentedString(documentType)).append("\n");
    sb.append("    documentUrl: ").append(toIndentedString(documentUrl)).append("\n");
    sb.append("    modified: ").append(toIndentedString(modified)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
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
