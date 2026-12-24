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
 * How to read an estimated count: <code>exact</code> when the count is exact, <code>approximate
 * </code> when it is about <code>value</code>, and <code>less_than</code> when it is below <code>
 * value</code>.
 */
@JsonSerialize(using = LogsPatternCountEstimateKind.LogsPatternCountEstimateKindSerializer.class)
public class LogsPatternCountEstimateKind extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("exact", "approximate", "less_than"));

  public static final LogsPatternCountEstimateKind EXACT =
      new LogsPatternCountEstimateKind("exact");
  public static final LogsPatternCountEstimateKind APPROXIMATE =
      new LogsPatternCountEstimateKind("approximate");
  public static final LogsPatternCountEstimateKind LESS_THAN =
      new LogsPatternCountEstimateKind("less_than");

  LogsPatternCountEstimateKind(String value) {
    super(value, allowedValues);
  }

  public static class LogsPatternCountEstimateKindSerializer
      extends StdSerializer<LogsPatternCountEstimateKind> {
    public LogsPatternCountEstimateKindSerializer(Class<LogsPatternCountEstimateKind> t) {
      super(t);
    }

    public LogsPatternCountEstimateKindSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        LogsPatternCountEstimateKind value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static LogsPatternCountEstimateKind fromValue(String value) {
    return new LogsPatternCountEstimateKind(value);
  }
}
