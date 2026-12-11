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

/** JSON:API resource type for RUM session timeseries. */
@JsonSerialize(using = RUMTimeseriesType.RUMTimeseriesTypeSerializer.class)
public class RUMTimeseriesType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("timeseries"));

  public static final RUMTimeseriesType TIMESERIES = new RUMTimeseriesType("timeseries");

  RUMTimeseriesType(String value) {
    super(value, allowedValues);
  }

  public static class RUMTimeseriesTypeSerializer extends StdSerializer<RUMTimeseriesType> {
    public RUMTimeseriesTypeSerializer(Class<RUMTimeseriesType> t) {
      super(t);
    }

    public RUMTimeseriesTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(RUMTimeseriesType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RUMTimeseriesType fromValue(String value) {
    return new RUMTimeseriesType(value);
  }
}
