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

/** Events Aggregator Enum. */
@JsonSerialize(using = EventsAggregatorEnum.EventsAggregatorEnumSerializer.class)
public class EventsAggregatorEnum extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "min",
              "avg",
              "sum",
              "max",
              "median",
              "delta",
              "latest",
              "cardinality",
              "earliest",
              "most_frequent",
              "count",
              "any"));

  public static final EventsAggregatorEnum MIN = new EventsAggregatorEnum("min");
  public static final EventsAggregatorEnum AVG = new EventsAggregatorEnum("avg");
  public static final EventsAggregatorEnum SUM = new EventsAggregatorEnum("sum");
  public static final EventsAggregatorEnum MAX = new EventsAggregatorEnum("max");
  public static final EventsAggregatorEnum MEDIAN = new EventsAggregatorEnum("median");
  public static final EventsAggregatorEnum DELTA = new EventsAggregatorEnum("delta");
  public static final EventsAggregatorEnum LATEST = new EventsAggregatorEnum("latest");
  public static final EventsAggregatorEnum CARDINALITY = new EventsAggregatorEnum("cardinality");
  public static final EventsAggregatorEnum EARLIEST = new EventsAggregatorEnum("earliest");
  public static final EventsAggregatorEnum MOST_FREQUENT =
      new EventsAggregatorEnum("most_frequent");
  public static final EventsAggregatorEnum COUNT = new EventsAggregatorEnum("count");
  public static final EventsAggregatorEnum ANY = new EventsAggregatorEnum("any");

  EventsAggregatorEnum(String value) {
    super(value, allowedValues);
  }

  public static class EventsAggregatorEnumSerializer extends StdSerializer<EventsAggregatorEnum> {
    public EventsAggregatorEnumSerializer(Class<EventsAggregatorEnum> t) {
      super(t);
    }

    public EventsAggregatorEnumSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        EventsAggregatorEnum value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static EventsAggregatorEnum fromValue(String value) {
    return new EventsAggregatorEnum(value);
  }
}
