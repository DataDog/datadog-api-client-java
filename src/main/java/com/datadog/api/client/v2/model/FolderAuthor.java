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
import java.util.UUID;

/** The user who created the notebook folder. */
@JsonPropertyOrder({
  FolderAuthor.JSON_PROPERTY_DISABLED,
  FolderAuthor.JSON_PROPERTY_EMAIL,
  FolderAuthor.JSON_PROPERTY_HANDLE,
  FolderAuthor.JSON_PROPERTY_ICON,
  FolderAuthor.JSON_PROPERTY_ID,
  FolderAuthor.JSON_PROPERTY_NAME,
  FolderAuthor.JSON_PROPERTY_TITLE,
  FolderAuthor.JSON_PROPERTY_UUID,
  FolderAuthor.JSON_PROPERTY_VERIFIED
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FolderAuthor {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_DISABLED = "disabled";
  private Boolean disabled;

  public static final String JSON_PROPERTY_EMAIL = "email";
  private String email;

  public static final String JSON_PROPERTY_HANDLE = "handle";
  private String handle;

  public static final String JSON_PROPERTY_ICON = "icon";
  private String icon;

  public static final String JSON_PROPERTY_ID = "id";
  private Long id;

  public static final String JSON_PROPERTY_NAME = "name";
  private String name;

  public static final String JSON_PROPERTY_TITLE = "title";
  private String title;

  public static final String JSON_PROPERTY_UUID = "uuid";
  private UUID uuid;

  public static final String JSON_PROPERTY_VERIFIED = "verified";
  private Boolean verified;

  public FolderAuthor() {}

  @JsonCreator
  public FolderAuthor(
      @JsonProperty(required = true, value = JSON_PROPERTY_DISABLED) Boolean disabled,
      @JsonProperty(required = true, value = JSON_PROPERTY_EMAIL) String email,
      @JsonProperty(required = true, value = JSON_PROPERTY_HANDLE) String handle,
      @JsonProperty(required = true, value = JSON_PROPERTY_ICON) String icon,
      @JsonProperty(required = true, value = JSON_PROPERTY_ID) Long id,
      @JsonProperty(required = true, value = JSON_PROPERTY_NAME) String name,
      @JsonProperty(required = true, value = JSON_PROPERTY_TITLE) String title,
      @JsonProperty(required = true, value = JSON_PROPERTY_UUID) UUID uuid,
      @JsonProperty(required = true, value = JSON_PROPERTY_VERIFIED) Boolean verified) {
    this.disabled = disabled;
    if (disabled != null) {}
    this.email = email;
    if (email != null) {}
    this.handle = handle;
    if (handle != null) {}
    this.icon = icon;
    if (icon != null) {}
    this.id = id;
    if (id != null) {}
    this.name = name;
    if (name != null) {}
    this.title = title;
    if (title != null) {}
    this.uuid = uuid;
    if (uuid != null) {}
    this.verified = verified;
    if (verified != null) {}
  }

  public FolderAuthor disabled(Boolean disabled) {
    this.disabled = disabled;
    if (disabled != null) {}
    return this;
  }

  /**
   * Whether the user is disabled.
   *
   * @return disabled
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_DISABLED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getDisabled() {
    return disabled;
  }

  public void setDisabled(Boolean disabled) {
    this.disabled = disabled;
  }

  public FolderAuthor email(String email) {
    this.email = email;
    if (email != null) {}
    return this;
  }

  /**
   * The user's email address.
   *
   * @return email
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_EMAIL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public FolderAuthor handle(String handle) {
    this.handle = handle;
    if (handle != null) {}
    return this;
  }

  /**
   * The user's handle.
   *
   * @return handle
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_HANDLE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getHandle() {
    return handle;
  }

  public void setHandle(String handle) {
    this.handle = handle;
  }

  public FolderAuthor icon(String icon) {
    this.icon = icon;
    if (icon != null) {}
    return this;
  }

  /**
   * The URL of the user's icon.
   *
   * @return icon
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ICON)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getIcon() {
    return icon;
  }

  public void setIcon(String icon) {
    this.icon = icon;
  }

  public FolderAuthor id(Long id) {
    this.id = id;
    if (id != null) {}
    return this;
  }

  /**
   * The numeric user ID.
   *
   * @return id
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public FolderAuthor name(String name) {
    this.name = name;
    if (name != null) {}
    return this;
  }

  /**
   * The user's display name.
   *
   * @return name
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_NAME)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public FolderAuthor title(String title) {
    this.title = title;
    if (title != null) {}
    return this;
  }

  /**
   * The user's title.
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

  public FolderAuthor uuid(UUID uuid) {
    this.uuid = uuid;
    if (uuid != null) {}
    return this;
  }

  /**
   * The user UUID.
   *
   * @return uuid
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_UUID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public UUID getUuid() {
    return uuid;
  }

  public void setUuid(UUID uuid) {
    this.uuid = uuid;
  }

  public FolderAuthor verified(Boolean verified) {
    this.verified = verified;
    if (verified != null) {}
    return this;
  }

  /**
   * Whether the user is verified.
   *
   * @return verified
   */
  @jakarta.annotation.Nullable
  @JsonProperty(JSON_PROPERTY_VERIFIED)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getVerified() {
    return verified;
  }

  public void setVerified(Boolean verified) {
    this.verified = verified;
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
   * @return FolderAuthor
   */
  @JsonAnySetter
  public FolderAuthor putAdditionalProperty(String key, Object value) {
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

  /** Return true if this FolderAuthor object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FolderAuthor folderAuthor = (FolderAuthor) o;
    return Objects.equals(this.disabled, folderAuthor.disabled)
        && Objects.equals(this.email, folderAuthor.email)
        && Objects.equals(this.handle, folderAuthor.handle)
        && Objects.equals(this.icon, folderAuthor.icon)
        && Objects.equals(this.id, folderAuthor.id)
        && Objects.equals(this.name, folderAuthor.name)
        && Objects.equals(this.title, folderAuthor.title)
        && Objects.equals(this.uuid, folderAuthor.uuid)
        && Objects.equals(this.verified, folderAuthor.verified)
        && Objects.equals(this.additionalProperties, folderAuthor.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(
        disabled, email, handle, icon, id, name, title, uuid, verified, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FolderAuthor {\n");
    sb.append("    disabled: ").append(toIndentedString(disabled)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    handle: ").append(toIndentedString(handle)).append("\n");
    sb.append("    icon: ").append(toIndentedString(icon)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    uuid: ").append(toIndentedString(uuid)).append("\n");
    sb.append("    verified: ").append(toIndentedString(verified)).append("\n");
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
