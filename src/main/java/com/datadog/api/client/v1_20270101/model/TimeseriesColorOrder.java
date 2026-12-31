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

/**
 * Options for ordering timeseries gradient color palettes 'monotonic' - colors ordered by
 * lightness/darkness 'shuffled' - colors are staggered, consecutive series don't have consecutive
 * colors
 */
@JsonSerialize(using = TimeseriesColorOrder.TimeseriesColorOrderSerializer.class)
public class TimeseriesColorOrder extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("monotonic", "shuffled"));

  public static final TimeseriesColorOrder MONOTONIC = new TimeseriesColorOrder("monotonic");
  public static final TimeseriesColorOrder SHUFFLED = new TimeseriesColorOrder("shuffled");

  TimeseriesColorOrder(String value) {
    super(value, allowedValues);
  }

  public static class TimeseriesColorOrderSerializer extends StdSerializer<TimeseriesColorOrder> {
    public TimeseriesColorOrderSerializer(Class<TimeseriesColorOrder> t) {
      super(t);
    }

    public TimeseriesColorOrderSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TimeseriesColorOrder value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TimeseriesColorOrder fromValue(String value) {
    return new TimeseriesColorOrder(value);
  }
}
