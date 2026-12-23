/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

import com.datadog.api.client.ModelEnum;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Why the Page has a scheduled release or re-trigger. Read together with <code>release_at</code>.
 * Set with <code>release_at</code> while a support-hours hold, manual snooze, or acknowledgment
 * re-trigger timer is active in the Page state. Both fields are omitted when none of these states
 * is active.
 *
 * <ul>
 *   <li><code>team_rules_active_hours</code>: Execution of the routing rule's policy is held until
 *       the next support-hours window unless a user releases it earlier. Other routing actions can
 *       run immediately.
 *   <li><code>manual_snooze</code>: A user snoozed the Page.
 *   <li><code>ack_timeout</code>: An acknowledgment timeout re-triggers the Page. This value does
 *       not indicate an initial support-hours hold or confirm notification delivery.
 * </ul>
 */
@JsonSerialize(using = OnCallPageReleaseOrigin.OnCallPageReleaseOriginSerializer.class)
public class OnCallPageReleaseOrigin extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("ack_timeout", "team_rules_active_hours", "manual_snooze"));

  public static final OnCallPageReleaseOrigin ACK_TIMEOUT =
      new OnCallPageReleaseOrigin("ack_timeout");
  public static final OnCallPageReleaseOrigin TEAM_RULES_ACTIVE_HOURS =
      new OnCallPageReleaseOrigin("team_rules_active_hours");
  public static final OnCallPageReleaseOrigin MANUAL_SNOOZE =
      new OnCallPageReleaseOrigin("manual_snooze");

  OnCallPageReleaseOrigin(String value) {
    super(value, allowedValues);
  }

  public static class OnCallPageReleaseOriginSerializer
      extends StdSerializer<OnCallPageReleaseOrigin> {
    public OnCallPageReleaseOriginSerializer(Class<OnCallPageReleaseOrigin> t) {
      super(t);
    }

    public OnCallPageReleaseOriginSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        OnCallPageReleaseOrigin value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static OnCallPageReleaseOrigin fromValue(String value) {
    return new OnCallPageReleaseOrigin(value);
  }
}
