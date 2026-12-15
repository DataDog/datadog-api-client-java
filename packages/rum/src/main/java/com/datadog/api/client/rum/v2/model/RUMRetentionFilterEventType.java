/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.rum.v2.model;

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

/** The type of RUM events to filter on. */
@JsonSerialize(using = RUMRetentionFilterEventType.RUMRetentionFilterEventTypeSerializer.class)
public class RUMRetentionFilterEventType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "session",
              "view",
              "action",
              "error",
              "resource",
              "long_task",
              "vital",
              "operation",
              "execution_context"));

  public static final RUMRetentionFilterEventType SESSION =
      new RUMRetentionFilterEventType("session");
  public static final RUMRetentionFilterEventType VIEW = new RUMRetentionFilterEventType("view");
  public static final RUMRetentionFilterEventType ACTION =
      new RUMRetentionFilterEventType("action");
  public static final RUMRetentionFilterEventType ERROR = new RUMRetentionFilterEventType("error");
  public static final RUMRetentionFilterEventType RESOURCE =
      new RUMRetentionFilterEventType("resource");
  public static final RUMRetentionFilterEventType LONG_TASK =
      new RUMRetentionFilterEventType("long_task");
  public static final RUMRetentionFilterEventType VITAL = new RUMRetentionFilterEventType("vital");
  public static final RUMRetentionFilterEventType OPERATION =
      new RUMRetentionFilterEventType("operation");
  public static final RUMRetentionFilterEventType EXECUTION_CONTEXT =
      new RUMRetentionFilterEventType("execution_context");

  RUMRetentionFilterEventType(String value) {
    super(value, allowedValues);
  }

  public static class RUMRetentionFilterEventTypeSerializer
      extends StdSerializer<RUMRetentionFilterEventType> {
    public RUMRetentionFilterEventTypeSerializer(Class<RUMRetentionFilterEventType> t) {
      super(t);
    }

    public RUMRetentionFilterEventTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RUMRetentionFilterEventType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RUMRetentionFilterEventType fromValue(String value) {
    return new RUMRetentionFilterEventType(value);
  }
}
