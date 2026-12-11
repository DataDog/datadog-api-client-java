/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.errortracking.v2.model;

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

/** The pull request event that changed the state. */
@JsonPropertyOrder({
  IssueStateChangePullRequest.JSON_PROPERTY_EVENT,
  IssueStateChangePullRequest.JSON_PROPERTY_ID,
  IssueStateChangePullRequest.JSON_PROPERTY_URL
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class IssueStateChangePullRequest {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_EVENT = "event";
  private IssueStateChangePullRequestEvent event;

  public static final String JSON_PROPERTY_ID = "id";
  private String id;

  public static final String JSON_PROPERTY_URL = "url";
  private String url;

  public IssueStateChangePullRequest() {}

  @JsonCreator
  public IssueStateChangePullRequest(
      @JsonProperty(required = true, value = JSON_PROPERTY_EVENT)
          IssueStateChangePullRequestEvent event,
      @JsonProperty(required = true, value = JSON_PROPERTY_ID) String id,
      @JsonProperty(required = true, value = JSON_PROPERTY_URL) String url) {
    this.event = event;
    this.unparsed |= !event.isValid();
    this.id = id;
    this.url = url;
  }

  public IssueStateChangePullRequest event(IssueStateChangePullRequestEvent event) {
    this.event = event;
    this.unparsed |= !event.isValid();
    return this;
  }

  /**
   * What happened to the pull request.
   *
   * @return event
   */
  @JsonProperty(JSON_PROPERTY_EVENT)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public IssueStateChangePullRequestEvent getEvent() {
    return event;
  }

  public void setEvent(IssueStateChangePullRequestEvent event) {
    if (!event.isValid()) {
      this.unparsed = true;
    }
    this.event = event;
  }

  public IssueStateChangePullRequest id(String id) {
    this.id = id;
    return this;
  }

  /**
   * Pull request identifier.
   *
   * @return id
   */
  @JsonProperty(JSON_PROPERTY_ID)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public IssueStateChangePullRequest url(String url) {
    this.url = url;
    return this;
  }

  /**
   * URL of the pull request.
   *
   * @return url
   */
  @JsonProperty(JSON_PROPERTY_URL)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getUrl() {
    return url;
  }

  public void setUrl(String url) {
    this.url = url;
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
   * @return IssueStateChangePullRequest
   */
  @JsonAnySetter
  public IssueStateChangePullRequest putAdditionalProperty(String key, Object value) {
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

  /** Return true if this IssueStateChangePullRequest object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IssueStateChangePullRequest issueStateChangePullRequest = (IssueStateChangePullRequest) o;
    return Objects.equals(this.event, issueStateChangePullRequest.event)
        && Objects.equals(this.id, issueStateChangePullRequest.id)
        && Objects.equals(this.url, issueStateChangePullRequest.url)
        && Objects.equals(
            this.additionalProperties, issueStateChangePullRequest.additionalProperties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(event, id, url, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IssueStateChangePullRequest {\n");
    sb.append("    event: ").append(toIndentedString(event)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    url: ").append(toIndentedString(url)).append("\n");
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
