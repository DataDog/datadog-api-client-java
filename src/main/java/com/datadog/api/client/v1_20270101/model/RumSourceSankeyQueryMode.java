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
@JsonSerialize(using = RumSourceSankeyQueryMode.RumSourceSankeyQueryModeSerializer.class)
public class RumSourceSankeyQueryMode extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("source"));

  public static final RumSourceSankeyQueryMode SOURCE = new RumSourceSankeyQueryMode("source");

  RumSourceSankeyQueryMode(String value) {
    super(value, allowedValues);
  }

  public static class RumSourceSankeyQueryModeSerializer
      extends StdSerializer<RumSourceSankeyQueryMode> {
    public RumSourceSankeyQueryModeSerializer(Class<RumSourceSankeyQueryMode> t) {
      super(t);
    }

    public RumSourceSankeyQueryModeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RumSourceSankeyQueryMode value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RumSourceSankeyQueryMode fromValue(String value) {
    return new RumSourceSankeyQueryMode(value);
  }
}
