/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.statuspages.v2.model;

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

/** Degradations resource type. */
@JsonSerialize(
    using = PatchDegradationRequestDataType.PatchDegradationRequestDataTypeSerializer.class)
public class PatchDegradationRequestDataType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("degradations"));

  public static final PatchDegradationRequestDataType DEGRADATIONS =
      new PatchDegradationRequestDataType("degradations");

  PatchDegradationRequestDataType(String value) {
    super(value, allowedValues);
  }

  public static class PatchDegradationRequestDataTypeSerializer
      extends StdSerializer<PatchDegradationRequestDataType> {
    public PatchDegradationRequestDataTypeSerializer(Class<PatchDegradationRequestDataType> t) {
      super(t);
    }

    public PatchDegradationRequestDataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        PatchDegradationRequestDataType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static PatchDegradationRequestDataType fromValue(String value) {
    return new PatchDegradationRequestDataType(value);
  }
}
