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

/** Resource type. */
@JsonSerialize(using = ActionPlatformSavedActionType.ActionPlatformSavedActionTypeSerializer.class)
public class ActionPlatformSavedActionType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("saved_actions"));

  public static final ActionPlatformSavedActionType SAVED_ACTIONS =
      new ActionPlatformSavedActionType("saved_actions");

  ActionPlatformSavedActionType(String value) {
    super(value, allowedValues);
  }

  public static class ActionPlatformSavedActionTypeSerializer
      extends StdSerializer<ActionPlatformSavedActionType> {
    public ActionPlatformSavedActionTypeSerializer(Class<ActionPlatformSavedActionType> t) {
      super(t);
    }

    public ActionPlatformSavedActionTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ActionPlatformSavedActionType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ActionPlatformSavedActionType fromValue(String value) {
    return new ActionPlatformSavedActionType(value);
  }
}
