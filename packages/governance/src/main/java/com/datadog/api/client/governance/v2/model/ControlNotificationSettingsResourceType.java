/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.governance.v2.model;

import com.datadog.api.client.core.ModelEnum;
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

/** Control notification settings resource type. */
@JsonSerialize(
    using =
        ControlNotificationSettingsResourceType.ControlNotificationSettingsResourceTypeSerializer
            .class)
public class ControlNotificationSettingsResourceType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("control_notification_settings"));

  public static final ControlNotificationSettingsResourceType CONTROL_NOTIFICATION_SETTINGS =
      new ControlNotificationSettingsResourceType("control_notification_settings");

  ControlNotificationSettingsResourceType(String value) {
    super(value, allowedValues);
  }

  public static class ControlNotificationSettingsResourceTypeSerializer
      extends StdSerializer<ControlNotificationSettingsResourceType> {
    public ControlNotificationSettingsResourceTypeSerializer(
        Class<ControlNotificationSettingsResourceType> t) {
      super(t);
    }

    public ControlNotificationSettingsResourceTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ControlNotificationSettingsResourceType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ControlNotificationSettingsResourceType fromValue(String value) {
    return new ControlNotificationSettingsResourceType(value);
  }
}
