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

/** Data source for pattern-clustered list stream queries. */
@JsonSerialize(using = PatternListStreamDataSource.PatternListStreamDataSourceSerializer.class)
public class PatternListStreamDataSource extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("event_pattern_stream", "security_runtime_pattern_stream"));

  public static final PatternListStreamDataSource EVENT_PATTERN_STREAM =
      new PatternListStreamDataSource("event_pattern_stream");
  public static final PatternListStreamDataSource SECURITY_RUNTIME_PATTERN_STREAM =
      new PatternListStreamDataSource("security_runtime_pattern_stream");

  PatternListStreamDataSource(String value) {
    super(value, allowedValues);
  }

  public static class PatternListStreamDataSourceSerializer
      extends StdSerializer<PatternListStreamDataSource> {
    public PatternListStreamDataSourceSerializer(Class<PatternListStreamDataSource> t) {
      super(t);
    }

    public PatternListStreamDataSourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        PatternListStreamDataSource value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static PatternListStreamDataSource fromValue(String value) {
    return new PatternListStreamDataSource(value);
  }
}
