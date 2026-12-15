/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.errortracking.v2.model;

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

/** Error Tracking ingestion source. */
@JsonSerialize(using = ErrorTrackingIngestionSource.ErrorTrackingIngestionSourceSerializer.class)
public class ErrorTrackingIngestionSource extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("apm", "logs", "rum", "llmobs"));

  public static final ErrorTrackingIngestionSource APM = new ErrorTrackingIngestionSource("apm");
  public static final ErrorTrackingIngestionSource LOGS = new ErrorTrackingIngestionSource("logs");
  public static final ErrorTrackingIngestionSource RUM = new ErrorTrackingIngestionSource("rum");
  public static final ErrorTrackingIngestionSource LLMOBS =
      new ErrorTrackingIngestionSource("llmobs");

  ErrorTrackingIngestionSource(String value) {
    super(value, allowedValues);
  }

  public static class ErrorTrackingIngestionSourceSerializer
      extends StdSerializer<ErrorTrackingIngestionSource> {
    public ErrorTrackingIngestionSourceSerializer(Class<ErrorTrackingIngestionSource> t) {
      super(t);
    }

    public ErrorTrackingIngestionSourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ErrorTrackingIngestionSource value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ErrorTrackingIngestionSource fromValue(String value) {
    return new ErrorTrackingIngestionSource(value);
  }
}
