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
 * Metric SLOs are measured using a ratio of good events to total events (SLO Status = Good Events /
 * Total Events * 100). For example, let's take a look at an example SLO definition: "99.9% of
 * requests to <my service> return successfully"
 *
 * <p>In this example, 'Good Events' refers to the count of successful requests to the service, and
 * 'Bad Events' refers to the count of failed/error requests to the service.
 */
@JsonSerialize(using = SloMeasureEvents.SloMeasureEventsSerializer.class)
public class SloMeasureEvents extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("good_events", "bad_events"));

  public static final SloMeasureEvents GOOD_EVENTS = new SloMeasureEvents("good_events");
  public static final SloMeasureEvents BAD_EVENTS = new SloMeasureEvents("bad_events");

  SloMeasureEvents(String value) {
    super(value, allowedValues);
  }

  public static class SloMeasureEventsSerializer extends StdSerializer<SloMeasureEvents> {
    public SloMeasureEventsSerializer(Class<SloMeasureEvents> t) {
      super(t);
    }

    public SloMeasureEventsSerializer() {
      this(null);
    }

    @Override
    public void serialize(SloMeasureEvents value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SloMeasureEvents fromValue(String value) {
    return new SloMeasureEvents(value);
  }
}
