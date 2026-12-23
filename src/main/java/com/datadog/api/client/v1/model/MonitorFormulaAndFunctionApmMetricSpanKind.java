/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1.model;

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
 * Span kind to query. Required when <code>operation_mode</code> is <code>union</code>. Must not be
 * set when <code>operation_mode</code> is <code>primary</code>.
 */
@JsonSerialize(
    using =
        MonitorFormulaAndFunctionApmMetricSpanKind
            .MonitorFormulaAndFunctionApmMetricSpanKindSerializer.class)
public class MonitorFormulaAndFunctionApmMetricSpanKind extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("server", "client", "producer", "consumer", "internal"));

  public static final MonitorFormulaAndFunctionApmMetricSpanKind SERVER =
      new MonitorFormulaAndFunctionApmMetricSpanKind("server");
  public static final MonitorFormulaAndFunctionApmMetricSpanKind CLIENT =
      new MonitorFormulaAndFunctionApmMetricSpanKind("client");
  public static final MonitorFormulaAndFunctionApmMetricSpanKind PRODUCER =
      new MonitorFormulaAndFunctionApmMetricSpanKind("producer");
  public static final MonitorFormulaAndFunctionApmMetricSpanKind CONSUMER =
      new MonitorFormulaAndFunctionApmMetricSpanKind("consumer");
  public static final MonitorFormulaAndFunctionApmMetricSpanKind INTERNAL =
      new MonitorFormulaAndFunctionApmMetricSpanKind("internal");

  MonitorFormulaAndFunctionApmMetricSpanKind(String value) {
    super(value, allowedValues);
  }

  public static class MonitorFormulaAndFunctionApmMetricSpanKindSerializer
      extends StdSerializer<MonitorFormulaAndFunctionApmMetricSpanKind> {
    public MonitorFormulaAndFunctionApmMetricSpanKindSerializer(
        Class<MonitorFormulaAndFunctionApmMetricSpanKind> t) {
      super(t);
    }

    public MonitorFormulaAndFunctionApmMetricSpanKindSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MonitorFormulaAndFunctionApmMetricSpanKind value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MonitorFormulaAndFunctionApmMetricSpanKind fromValue(String value) {
    return new MonitorFormulaAndFunctionApmMetricSpanKind(value);
  }
}
