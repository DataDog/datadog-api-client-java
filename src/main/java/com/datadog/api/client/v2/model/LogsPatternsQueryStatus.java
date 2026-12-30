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
 * Execution status of the query. While it is <code>running</code>, poll the query to get more
 * complete results.
 */
@JsonSerialize(using = LogsPatternsQueryStatus.LogsPatternsQueryStatusSerializer.class)
public class LogsPatternsQueryStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("running", "done", "cancelled"));

  public static final LogsPatternsQueryStatus RUNNING = new LogsPatternsQueryStatus("running");
  public static final LogsPatternsQueryStatus DONE = new LogsPatternsQueryStatus("done");
  public static final LogsPatternsQueryStatus CANCELLED = new LogsPatternsQueryStatus("cancelled");

  LogsPatternsQueryStatus(String value) {
    super(value, allowedValues);
  }

  public static class LogsPatternsQueryStatusSerializer
      extends StdSerializer<LogsPatternsQueryStatus> {
    public LogsPatternsQueryStatusSerializer(Class<LogsPatternsQueryStatus> t) {
      super(t);
    }

    public LogsPatternsQueryStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        LogsPatternsQueryStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static LogsPatternsQueryStatus fromValue(String value) {
    return new LogsPatternsQueryStatus(value);
  }
}
