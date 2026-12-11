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

/** Whether the skip reason indicates a problem to fix or expected behavior. */
@JsonSerialize(
    using = ErrorTrackingSkipReasonSeverity.ErrorTrackingSkipReasonSeveritySerializer.class)
public class ErrorTrackingSkipReasonSeverity extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("needs_attention", "by_design"));

  public static final ErrorTrackingSkipReasonSeverity NEEDS_ATTENTION =
      new ErrorTrackingSkipReasonSeverity("needs_attention");
  public static final ErrorTrackingSkipReasonSeverity BY_DESIGN =
      new ErrorTrackingSkipReasonSeverity("by_design");

  ErrorTrackingSkipReasonSeverity(String value) {
    super(value, allowedValues);
  }

  public static class ErrorTrackingSkipReasonSeveritySerializer
      extends StdSerializer<ErrorTrackingSkipReasonSeverity> {
    public ErrorTrackingSkipReasonSeveritySerializer(Class<ErrorTrackingSkipReasonSeverity> t) {
      super(t);
    }

    public ErrorTrackingSkipReasonSeveritySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ErrorTrackingSkipReasonSeverity value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ErrorTrackingSkipReasonSeverity fromValue(String value) {
    return new ErrorTrackingSkipReasonSeverity(value);
  }
}
