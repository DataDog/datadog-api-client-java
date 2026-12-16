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
 * The telemetry source the quota applies to. Set when the quota is created; it can't be changed.
 */
@JsonSerialize(using = TelemetryQuotaOrigin.TelemetryQuotaOriginSerializer.class)
public class TelemetryQuotaOrigin extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("logs", "spans", "metrics"));

  public static final TelemetryQuotaOrigin LOGS = new TelemetryQuotaOrigin("logs");
  public static final TelemetryQuotaOrigin SPANS = new TelemetryQuotaOrigin("spans");
  public static final TelemetryQuotaOrigin METRICS = new TelemetryQuotaOrigin("metrics");

  TelemetryQuotaOrigin(String value) {
    super(value, allowedValues);
  }

  public static class TelemetryQuotaOriginSerializer extends StdSerializer<TelemetryQuotaOrigin> {
    public TelemetryQuotaOriginSerializer(Class<TelemetryQuotaOrigin> t) {
      super(t);
    }

    public TelemetryQuotaOriginSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TelemetryQuotaOrigin value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TelemetryQuotaOrigin fromValue(String value) {
    return new TelemetryQuotaOrigin(value);
  }
}
