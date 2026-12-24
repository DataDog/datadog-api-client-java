/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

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

/** Display or operating mode. */
@JsonSerialize(using = RumTargetSankeyQueryMode.RumTargetSankeyQueryModeSerializer.class)
public class RumTargetSankeyQueryMode extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("target"));

  public static final RumTargetSankeyQueryMode TARGET = new RumTargetSankeyQueryMode("target");

  RumTargetSankeyQueryMode(String value) {
    super(value, allowedValues);
  }

  public static class RumTargetSankeyQueryModeSerializer
      extends StdSerializer<RumTargetSankeyQueryMode> {
    public RumTargetSankeyQueryModeSerializer(Class<RumTargetSankeyQueryMode> t) {
      super(t);
    }

    public RumTargetSankeyQueryModeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RumTargetSankeyQueryMode value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RumTargetSankeyQueryMode fromValue(String value) {
    return new RumTargetSankeyQueryMode(value);
  }
}
