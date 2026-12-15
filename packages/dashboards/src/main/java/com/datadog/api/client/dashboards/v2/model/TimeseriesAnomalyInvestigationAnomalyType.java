/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.dashboards.v2.model;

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

/** Direction of an anomaly relative to its expected range. */
@JsonSerialize(
    using =
        TimeseriesAnomalyInvestigationAnomalyType
            .TimeseriesAnomalyInvestigationAnomalyTypeSerializer.class)
public class TimeseriesAnomalyInvestigationAnomalyType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("spike", "dip"));

  public static final TimeseriesAnomalyInvestigationAnomalyType SPIKE =
      new TimeseriesAnomalyInvestigationAnomalyType("spike");
  public static final TimeseriesAnomalyInvestigationAnomalyType DIP =
      new TimeseriesAnomalyInvestigationAnomalyType("dip");

  TimeseriesAnomalyInvestigationAnomalyType(String value) {
    super(value, allowedValues);
  }

  public static class TimeseriesAnomalyInvestigationAnomalyTypeSerializer
      extends StdSerializer<TimeseriesAnomalyInvestigationAnomalyType> {
    public TimeseriesAnomalyInvestigationAnomalyTypeSerializer(
        Class<TimeseriesAnomalyInvestigationAnomalyType> t) {
      super(t);
    }

    public TimeseriesAnomalyInvestigationAnomalyTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TimeseriesAnomalyInvestigationAnomalyType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TimeseriesAnomalyInvestigationAnomalyType fromValue(String value) {
    return new TimeseriesAnomalyInvestigationAnomalyType(value);
  }
}
