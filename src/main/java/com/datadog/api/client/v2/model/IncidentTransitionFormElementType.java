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
 * The kind of input the form element asks for. <code>user_defined_field</code> asks for the value
 * of an incident field; <code>responder_role</code> asks for a responder to fill a role.
 */
@JsonSerialize(
    using = IncidentTransitionFormElementType.IncidentTransitionFormElementTypeSerializer.class)
public class IncidentTransitionFormElementType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("user_defined_field", "responder_role"));

  public static final IncidentTransitionFormElementType USER_DEFINED_FIELD =
      new IncidentTransitionFormElementType("user_defined_field");
  public static final IncidentTransitionFormElementType RESPONDER_ROLE =
      new IncidentTransitionFormElementType("responder_role");

  IncidentTransitionFormElementType(String value) {
    super(value, allowedValues);
  }

  public static class IncidentTransitionFormElementTypeSerializer
      extends StdSerializer<IncidentTransitionFormElementType> {
    public IncidentTransitionFormElementTypeSerializer(Class<IncidentTransitionFormElementType> t) {
      super(t);
    }

    public IncidentTransitionFormElementTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IncidentTransitionFormElementType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IncidentTransitionFormElementType fromValue(String value) {
    return new IncidentTransitionFormElementType(value);
  }
}
