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
 * The length of the quota window: <code>daily</code> or <code>monthly</code>. Set when the quota is
 * created; it can't be changed.
 */
@JsonSerialize(using = TelemetryQuotaGranularity.TelemetryQuotaGranularitySerializer.class)
public class TelemetryQuotaGranularity extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("daily", "monthly"));

  public static final TelemetryQuotaGranularity DAILY = new TelemetryQuotaGranularity("daily");
  public static final TelemetryQuotaGranularity MONTHLY = new TelemetryQuotaGranularity("monthly");

  TelemetryQuotaGranularity(String value) {
    super(value, allowedValues);
  }

  public static class TelemetryQuotaGranularitySerializer
      extends StdSerializer<TelemetryQuotaGranularity> {
    public TelemetryQuotaGranularitySerializer(Class<TelemetryQuotaGranularity> t) {
      super(t);
    }

    public TelemetryQuotaGranularitySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TelemetryQuotaGranularity value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TelemetryQuotaGranularity fromValue(String value) {
    return new TelemetryQuotaGranularity(value);
  }
}
