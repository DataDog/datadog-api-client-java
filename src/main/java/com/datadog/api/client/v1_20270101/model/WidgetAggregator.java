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

/** Widget Aggregator. */
@JsonSerialize(using = WidgetAggregator.WidgetAggregatorSerializer.class)
public class WidgetAggregator extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "min",
              "avg",
              "sum",
              "max",
              "last",
              "area",
              "l2norm",
              "percentile",
              "stddev",
              "count_unique"));

  public static final WidgetAggregator MIN = new WidgetAggregator("min");
  public static final WidgetAggregator AVG = new WidgetAggregator("avg");
  public static final WidgetAggregator SUM = new WidgetAggregator("sum");
  public static final WidgetAggregator MAX = new WidgetAggregator("max");
  public static final WidgetAggregator LAST = new WidgetAggregator("last");
  public static final WidgetAggregator AREA = new WidgetAggregator("area");
  public static final WidgetAggregator L2NORM = new WidgetAggregator("l2norm");
  public static final WidgetAggregator PERCENTILE = new WidgetAggregator("percentile");
  public static final WidgetAggregator STDDEV = new WidgetAggregator("stddev");
  public static final WidgetAggregator COUNT_UNIQUE = new WidgetAggregator("count_unique");

  WidgetAggregator(String value) {
    super(value, allowedValues);
  }

  public static class WidgetAggregatorSerializer extends StdSerializer<WidgetAggregator> {
    public WidgetAggregatorSerializer(Class<WidgetAggregator> t) {
      super(t);
    }

    public WidgetAggregatorSerializer() {
      this(null);
    }

    @Override
    public void serialize(WidgetAggregator value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static WidgetAggregator fromValue(String value) {
    return new WidgetAggregator(value);
  }
}
