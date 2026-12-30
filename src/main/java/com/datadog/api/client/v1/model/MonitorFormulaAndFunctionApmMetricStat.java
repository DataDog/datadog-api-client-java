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

/** Statistic to compute for an APM metric query. */
@JsonSerialize(
    using =
        MonitorFormulaAndFunctionApmMetricStat.MonitorFormulaAndFunctionApmMetricStatSerializer
            .class)
public class MonitorFormulaAndFunctionApmMetricStat extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "error_rate",
              "errors_per_second",
              "hits_per_second",
              "apdex",
              "latency_avg",
              "latency_p50",
              "latency_p75",
              "latency_p90",
              "latency_p95",
              "latency_p99",
              "errors",
              "hits",
              "latency_max",
              "latency_p999",
              "latency_distribution",
              "total_time",
              "satisfied",
              "tolerating",
              "apdex_total"));

  public static final MonitorFormulaAndFunctionApmMetricStat ERROR_RATE =
      new MonitorFormulaAndFunctionApmMetricStat("error_rate");
  public static final MonitorFormulaAndFunctionApmMetricStat ERRORS_PER_SECOND =
      new MonitorFormulaAndFunctionApmMetricStat("errors_per_second");
  public static final MonitorFormulaAndFunctionApmMetricStat HITS_PER_SECOND =
      new MonitorFormulaAndFunctionApmMetricStat("hits_per_second");
  public static final MonitorFormulaAndFunctionApmMetricStat APDEX =
      new MonitorFormulaAndFunctionApmMetricStat("apdex");
  public static final MonitorFormulaAndFunctionApmMetricStat LATENCY_AVG =
      new MonitorFormulaAndFunctionApmMetricStat("latency_avg");
  public static final MonitorFormulaAndFunctionApmMetricStat LATENCY_P50 =
      new MonitorFormulaAndFunctionApmMetricStat("latency_p50");
  public static final MonitorFormulaAndFunctionApmMetricStat LATENCY_P75 =
      new MonitorFormulaAndFunctionApmMetricStat("latency_p75");
  public static final MonitorFormulaAndFunctionApmMetricStat LATENCY_P90 =
      new MonitorFormulaAndFunctionApmMetricStat("latency_p90");
  public static final MonitorFormulaAndFunctionApmMetricStat LATENCY_P95 =
      new MonitorFormulaAndFunctionApmMetricStat("latency_p95");
  public static final MonitorFormulaAndFunctionApmMetricStat LATENCY_P99 =
      new MonitorFormulaAndFunctionApmMetricStat("latency_p99");
  public static final MonitorFormulaAndFunctionApmMetricStat ERRORS =
      new MonitorFormulaAndFunctionApmMetricStat("errors");
  public static final MonitorFormulaAndFunctionApmMetricStat HITS =
      new MonitorFormulaAndFunctionApmMetricStat("hits");
  public static final MonitorFormulaAndFunctionApmMetricStat LATENCY_MAX =
      new MonitorFormulaAndFunctionApmMetricStat("latency_max");
  public static final MonitorFormulaAndFunctionApmMetricStat LATENCY_P999 =
      new MonitorFormulaAndFunctionApmMetricStat("latency_p999");
  public static final MonitorFormulaAndFunctionApmMetricStat LATENCY_DISTRIBUTION =
      new MonitorFormulaAndFunctionApmMetricStat("latency_distribution");
  public static final MonitorFormulaAndFunctionApmMetricStat TOTAL_TIME =
      new MonitorFormulaAndFunctionApmMetricStat("total_time");
  public static final MonitorFormulaAndFunctionApmMetricStat SATISFIED =
      new MonitorFormulaAndFunctionApmMetricStat("satisfied");
  public static final MonitorFormulaAndFunctionApmMetricStat TOLERATING =
      new MonitorFormulaAndFunctionApmMetricStat("tolerating");
  public static final MonitorFormulaAndFunctionApmMetricStat APDEX_TOTAL =
      new MonitorFormulaAndFunctionApmMetricStat("apdex_total");

  MonitorFormulaAndFunctionApmMetricStat(String value) {
    super(value, allowedValues);
  }

  public static class MonitorFormulaAndFunctionApmMetricStatSerializer
      extends StdSerializer<MonitorFormulaAndFunctionApmMetricStat> {
    public MonitorFormulaAndFunctionApmMetricStatSerializer(
        Class<MonitorFormulaAndFunctionApmMetricStat> t) {
      super(t);
    }

    public MonitorFormulaAndFunctionApmMetricStatSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MonitorFormulaAndFunctionApmMetricStat value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MonitorFormulaAndFunctionApmMetricStat fromValue(String value) {
    return new MonitorFormulaAndFunctionApmMetricStat(value);
  }
}
