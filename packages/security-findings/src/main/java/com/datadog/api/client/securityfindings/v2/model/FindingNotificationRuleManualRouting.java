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
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Manual routing: notifications are sent to the configured targets. */
@JsonPropertyOrder({
  FindingNotificationRuleManualRouting.JSON_PROPERTY_MODE,
  FindingNotificationRuleManualRouting.JSON_PROPERTY_TARGETS
})
@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
public class FindingNotificationRuleManualRouting {
  @JsonIgnore public boolean unparsed = false;
  public static final String JSON_PROPERTY_MODE = "mode";
  private FindingNotificationRuleRoutingMode mode;

  public static final String JSON_PROPERTY_TARGETS = "targets";
  private List<String> targets = new ArrayList<>();

  public FindingNotificationRuleManualRouting() {}

  @JsonCreator
  public FindingNotificationRuleManualRouting(
      @JsonProperty(required = true, value = JSON_PROPERTY_MODE)
          FindingNotificationRuleRoutingMode mode,
      @JsonProperty(required = true, value = JSON_PROPERTY_TARGETS) List<String> targets) {
    this.mode = mode;
    this.unparsed |= !mode.isValid();
    this.targets = targets;
  }

  public FindingNotificationRuleManualRouting mode(FindingNotificationRuleRoutingMode mode) {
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

  public FindingNotificationRuleManualRouting targets(List<String> targets) {
    this.targets = targets;
    return this;
  }

  public FindingNotificationRuleManualRouting addTargetsItem(String targetsItem) {
    this.targets.add(targetsItem);
    return this;
  }

  /**
   * The targets to notify when the routing mode is <code>manual</code>. Target types include email
   * addresses, Slack channels, and PagerDuty services. Targets that rely on an integration only
   * receive notifications when it is set up. Case, incident, Jira, and Linear targets are not
   * supported; to create tickets automatically, use <code>
   * CreateSecurityFindingsAutomationTicketCreationRule</code>. Workflow targets are not allowed
   * when the aggregation window is not <code>0</code>. Webhook targets are not available to
   * organizations with HIPAA security restrictions enabled: the request returns 403. Datadog can
   * lift the restriction on request. Required when the mode is <code>manual</code>, not allowed
   * when the mode is <code>dynamic</code>.
   *
   * @return targets
   */
  @JsonProperty(JSON_PROPERTY_TARGETS)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getTargets() {
    return targets;
  }

  public void setTargets(List<String> targets) {
    this.targets = targets;
  }

  /** Return true if this FindingNotificationRuleManualRouting object is equal to o. */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FindingNotificationRuleManualRouting findingNotificationRuleManualRouting =
        (FindingNotificationRuleManualRouting) o;
    return Objects.equals(this.mode, findingNotificationRuleManualRouting.mode)
        && Objects.equals(this.targets, findingNotificationRuleManualRouting.targets);
  }

  @Override
  public int hashCode() {
    return Objects.hash(mode, targets);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FindingNotificationRuleManualRouting {\n");
    sb.append("    mode: ").append(toIndentedString(mode)).append("\n");
    sb.append("    targets: ").append(toIndentedString(targets)).append("\n");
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
