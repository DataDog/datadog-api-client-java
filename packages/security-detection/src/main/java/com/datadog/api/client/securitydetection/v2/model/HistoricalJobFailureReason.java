/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.securitydetection.v2.model;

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

/** The reason why the job failed. */
@JsonSerialize(using = HistoricalJobFailureReason.HistoricalJobFailureReasonSerializer.class)
public class HistoricalJobFailureReason extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("rule_configuration", "query_too_expensive", "internal_error"));

  public static final HistoricalJobFailureReason RULE_CONFIGURATION =
      new HistoricalJobFailureReason("rule_configuration");
  public static final HistoricalJobFailureReason QUERY_TOO_EXPENSIVE =
      new HistoricalJobFailureReason("query_too_expensive");
  public static final HistoricalJobFailureReason INTERNAL_ERROR =
      new HistoricalJobFailureReason("internal_error");

  HistoricalJobFailureReason(String value) {
    super(value, allowedValues);
  }

  public static class HistoricalJobFailureReasonSerializer
      extends StdSerializer<HistoricalJobFailureReason> {
    public HistoricalJobFailureReasonSerializer(Class<HistoricalJobFailureReason> t) {
      super(t);
    }

    public HistoricalJobFailureReasonSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        HistoricalJobFailureReason value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static HistoricalJobFailureReason fromValue(String value) {
    return new HistoricalJobFailureReason(value);
  }
}
