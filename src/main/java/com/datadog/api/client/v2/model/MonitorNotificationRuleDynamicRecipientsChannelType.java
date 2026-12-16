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

/** A notification channel type that dynamic recipients can route to. */
@JsonSerialize(
    using =
        MonitorNotificationRuleDynamicRecipientsChannelType
            .MonitorNotificationRuleDynamicRecipientsChannelTypeSerializer.class)
public class MonitorNotificationRuleDynamicRecipientsChannelType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("slack", "email", "microsoft-teams", "pagerduty", "servicenow", "oncall"));

  public static final MonitorNotificationRuleDynamicRecipientsChannelType SLACK =
      new MonitorNotificationRuleDynamicRecipientsChannelType("slack");
  public static final MonitorNotificationRuleDynamicRecipientsChannelType EMAIL =
      new MonitorNotificationRuleDynamicRecipientsChannelType("email");
  public static final MonitorNotificationRuleDynamicRecipientsChannelType MICROSOFT_TEAMS =
      new MonitorNotificationRuleDynamicRecipientsChannelType("microsoft-teams");
  public static final MonitorNotificationRuleDynamicRecipientsChannelType PAGERDUTY =
      new MonitorNotificationRuleDynamicRecipientsChannelType("pagerduty");
  public static final MonitorNotificationRuleDynamicRecipientsChannelType SERVICENOW =
      new MonitorNotificationRuleDynamicRecipientsChannelType("servicenow");
  public static final MonitorNotificationRuleDynamicRecipientsChannelType ONCALL =
      new MonitorNotificationRuleDynamicRecipientsChannelType("oncall");

  MonitorNotificationRuleDynamicRecipientsChannelType(String value) {
    super(value, allowedValues);
  }

  public static class MonitorNotificationRuleDynamicRecipientsChannelTypeSerializer
      extends StdSerializer<MonitorNotificationRuleDynamicRecipientsChannelType> {
    public MonitorNotificationRuleDynamicRecipientsChannelTypeSerializer(
        Class<MonitorNotificationRuleDynamicRecipientsChannelType> t) {
      super(t);
    }

    public MonitorNotificationRuleDynamicRecipientsChannelTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MonitorNotificationRuleDynamicRecipientsChannelType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MonitorNotificationRuleDynamicRecipientsChannelType fromValue(String value) {
    return new MonitorNotificationRuleDynamicRecipientsChannelType(value);
  }
}
