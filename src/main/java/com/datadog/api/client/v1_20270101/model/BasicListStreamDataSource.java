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

/** Data source for basic list stream queries. */
@JsonSerialize(using = BasicListStreamDataSource.BasicListStreamDataSourceSerializer.class)
public class BasicListStreamDataSource extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "case_stream",
              "watchdog_alerts",
              "incidents_stream",
              "detection_rules",
              "data_observability_assets"));

  public static final BasicListStreamDataSource CASE_STREAM =
      new BasicListStreamDataSource("case_stream");
  public static final BasicListStreamDataSource WATCHDOG_ALERTS =
      new BasicListStreamDataSource("watchdog_alerts");
  public static final BasicListStreamDataSource INCIDENTS_STREAM =
      new BasicListStreamDataSource("incidents_stream");
  public static final BasicListStreamDataSource DETECTION_RULES =
      new BasicListStreamDataSource("detection_rules");
  public static final BasicListStreamDataSource DATA_OBSERVABILITY_ASSETS =
      new BasicListStreamDataSource("data_observability_assets");

  BasicListStreamDataSource(String value) {
    super(value, allowedValues);
  }

  public static class BasicListStreamDataSourceSerializer
      extends StdSerializer<BasicListStreamDataSource> {
    public BasicListStreamDataSourceSerializer(Class<BasicListStreamDataSource> t) {
      super(t);
    }

    public BasicListStreamDataSourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        BasicListStreamDataSource value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static BasicListStreamDataSource fromValue(String value) {
    return new BasicListStreamDataSource(value);
  }
}
