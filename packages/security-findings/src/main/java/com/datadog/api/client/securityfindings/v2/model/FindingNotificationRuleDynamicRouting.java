/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.securityfindings.v2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Objects;

/**
 * Dynamic routing: notifications are sent to the Slack or Microsoft Teams channel of the team
 * attached to the finding through its <code>team</code> tag; the team's other targets are not used.
 * When the finding has no single <code>team</code> tag, or the team has no such channel, the
 * fallback target is notified instead. See <a
 * href="https://docs.datadoghq.com/security/notifications/rules/#dynamic-routing">Dynamic
 * routing</a> for how teams configure their channels. The aggregation window must be <code>0</code>
 * with dynamic routing.
 */
@JsonPropertyOrder({
  FindingNotificationRuleDynamicRouting.JSON_PROPERTY_FALLBACK,
  FindingNotificationRuleDynamicRouting.JSON_PROPERTY_MODE
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FindingNotificationRuleDynamicRouting {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_FALLBACK = "fallback";
  private String fallback;

  public static final String JSON_PROPERTY_MODE = "mode";
  private FindingNotificationRuleRoutingMode mode;

  public FindingNotificationRuleDynamicRouting() {}

  @JsonCreator
  public FindingNotificationRuleDynamicRouting(
      @JsonProperty(required = true, value = JSON_PROPERTY_FALLBACK) String fallback,
      @JsonProperty(required = true, value = JSON_PROPERTY_MODE)
          FindingNotificationRuleRoutingMode mode) {
    this.fallback = fallback;
    this.mode = mode;
    this.unparsed |= !mode.isValid();
  }

  public FindingNotificationRuleDynamicRouting fallback(String fallback) {
    this.fallback = fallback;
    return this;
  }

  /**
   * The target notified when the finding cannot be routed to a team. It accepts the same target
   * types as <code>targets</code>. Case, incident, Jira, and Linear targets are not supported.
   * Webhook targets are not available to organizations with HIPAA security restrictions enabled:
   * the request returns 403. Datadog can lift the restriction on request.
   *
   * @return fallback
   */
  @JsonProperty(JSON_PROPERTY_FALLBACK)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getFallback() {
    return fallback;
  }

  public void setFallback(String fallback) {
    this.fallback = fallback;
  }

  public FindingNotificationRuleDynamicRouting mode(FindingNotificationRuleRoutingMode mode) {
    this.mode = mode;
    this.unparsed |= !mode.isValid();
    return this;
  }

  /**
   * The routing mode for the notification rule: <code>manual</code> sends notifications to the
   * configured targets, <code>dynamic</code> sends them to the team attached to the finding.
   *
   * @return mode
   */
  @JsonProperty(JSON_PROPERTY_MODE)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public FindingNotificationRuleRoutingMode getMode() {
    return mode;
  }

  public void setMode(FindingNotificationRuleRoutingMode mode) {
    if (!mode.isValid()) {
      this.unparsed = true;
    }
    this.mode = mode;
  }

  /** Return true if this FindingNotificationRuleDynamicRouting object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FindingNotificationRuleDynamicRouting findingNotificationRuleDynamicRouting =
        (FindingNotificationRuleDynamicRouting) o;
    return Objects.equals(this.fallback, findingNotificationRuleDynamicRouting.fallback)
        && Objects.equals(this.mode, findingNotificationRuleDynamicRouting.mode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(fallback, mode);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FindingNotificationRuleDynamicRouting {\n");
    sb.append("    fallback: ").append(toIndentedString(fallback)).append("\n");
    sb.append("    mode: ").append(toIndentedString(mode)).append("\n");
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
