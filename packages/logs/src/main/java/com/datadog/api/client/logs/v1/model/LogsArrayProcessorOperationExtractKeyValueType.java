/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.logs.v1.model;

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

/** Operation type. */
@JsonSerialize(
    using =
        LogsArrayProcessorOperationExtractKeyValueType
            .LogsArrayProcessorOperationExtractKeyValueTypeSerializer.class)
public class LogsArrayProcessorOperationExtractKeyValueType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("key-value"));

  public static final LogsArrayProcessorOperationExtractKeyValueType KEY_VALUE =
      new LogsArrayProcessorOperationExtractKeyValueType("key-value");

  LogsArrayProcessorOperationExtractKeyValueType(String value) {
    super(value, allowedValues);
  }

  public static class LogsArrayProcessorOperationExtractKeyValueTypeSerializer
      extends StdSerializer<LogsArrayProcessorOperationExtractKeyValueType> {
    public LogsArrayProcessorOperationExtractKeyValueTypeSerializer(
        Class<LogsArrayProcessorOperationExtractKeyValueType> t) {
      super(t);
    }

    public LogsArrayProcessorOperationExtractKeyValueTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        LogsArrayProcessorOperationExtractKeyValueType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static LogsArrayProcessorOperationExtractKeyValueType fromValue(String value) {
    return new LogsArrayProcessorOperationExtractKeyValueType(value);
  }
}
