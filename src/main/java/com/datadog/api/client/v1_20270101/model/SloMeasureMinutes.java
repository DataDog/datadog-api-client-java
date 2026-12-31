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
 * Time Slice SLOs are measured by comparing the value of a metric to a threshold over discrete
 * chunks of time ('time slices'), usually 5 min each. SLO Status is calculated with the formula:
 * Good Minutes / Total Minutes * 100. For example, let's take a look at an example SLO definition:
 * "p99 latency for <my service> is less than 500ms"
 *
 * <p>In this example, 'Good Minutes' refers to the number of minutes where the p99 latency was less
 * than 500ms for the service, and 'Bad Minutes' refers to the number of minutes where the p99
 * latency was over 500ms for the service.
 *
 * <p>Monitor SLOs are computed similarly using monitor evaluation results, and thus share the same
 * measurement types and units as time slice SLOs.
 */
@JsonSerialize(using = SloMeasureMinutes.SloMeasureMinutesSerializer.class)
public class SloMeasureMinutes extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("good_minutes", "bad_minutes"));

  public static final SloMeasureMinutes GOOD_MINUTES = new SloMeasureMinutes("good_minutes");
  public static final SloMeasureMinutes BAD_MINUTES = new SloMeasureMinutes("bad_minutes");

  SloMeasureMinutes(String value) {
    super(value, allowedValues);
  }

  public static class SloMeasureMinutesSerializer extends StdSerializer<SloMeasureMinutes> {
    public SloMeasureMinutesSerializer(Class<SloMeasureMinutes> t) {
      super(t);
    }

    public SloMeasureMinutesSerializer() {
      this(null);
    }

    @Override
    public void serialize(SloMeasureMinutes value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SloMeasureMinutes fromValue(String value) {
    return new SloMeasureMinutes(value);
  }
}
