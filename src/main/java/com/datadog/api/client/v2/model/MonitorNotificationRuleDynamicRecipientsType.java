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
 * How owners are resolved: <code>team</code> routes to the teams in the alert's <code>team</code>
 * tag, and <code>service</code> routes to the owners of the service in the alert's <code>service
 * </code> tag.
 */
@JsonSerialize(
    using =
        MonitorNotificationRuleDynamicRecipientsType
            .MonitorNotificationRuleDynamicRecipientsTypeSerializer.class)
public class MonitorNotificationRuleDynamicRecipientsType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("team", "service"));

  public static final MonitorNotificationRuleDynamicRecipientsType TEAM =
      new MonitorNotificationRuleDynamicRecipientsType("team");
  public static final MonitorNotificationRuleDynamicRecipientsType SERVICE =
      new MonitorNotificationRuleDynamicRecipientsType("service");

  MonitorNotificationRuleDynamicRecipientsType(String value) {
    super(value, allowedValues);
  }

  public static class MonitorNotificationRuleDynamicRecipientsTypeSerializer
      extends StdSerializer<MonitorNotificationRuleDynamicRecipientsType> {
    public MonitorNotificationRuleDynamicRecipientsTypeSerializer(
        Class<MonitorNotificationRuleDynamicRecipientsType> t) {
      super(t);
    }

    public MonitorNotificationRuleDynamicRecipientsTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MonitorNotificationRuleDynamicRecipientsType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MonitorNotificationRuleDynamicRecipientsType fromValue(String value) {
    return new MonitorNotificationRuleDynamicRecipientsType(value);
  }
}
