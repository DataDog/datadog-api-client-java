/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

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

/** Server filtering entry type. */
@JsonSerialize(
    using = MetricServerFilteringEntryType.MetricServerFilteringEntryTypeSerializer.class)
public class MetricServerFilteringEntryType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "metric_server_filtering_metric_names",
              "metric_server_filtering_prefixes",
              "metric_server_filtering_except_prefixes",
              "metric_server_filtering_except_metric_names"));

  public static final MetricServerFilteringEntryType METRIC_SERVER_FILTERING_METRIC_NAMES =
      new MetricServerFilteringEntryType("metric_server_filtering_metric_names");
  public static final MetricServerFilteringEntryType METRIC_SERVER_FILTERING_PREFIXES =
      new MetricServerFilteringEntryType("metric_server_filtering_prefixes");
  public static final MetricServerFilteringEntryType METRIC_SERVER_FILTERING_EXCEPT_PREFIXES =
      new MetricServerFilteringEntryType("metric_server_filtering_except_prefixes");
  public static final MetricServerFilteringEntryType METRIC_SERVER_FILTERING_EXCEPT_METRIC_NAMES =
      new MetricServerFilteringEntryType("metric_server_filtering_except_metric_names");

  MetricServerFilteringEntryType(String value) {
    super(value, allowedValues);
  }

  public static class MetricServerFilteringEntryTypeSerializer
      extends StdSerializer<MetricServerFilteringEntryType> {
    public MetricServerFilteringEntryTypeSerializer(Class<MetricServerFilteringEntryType> t) {
      super(t);
    }

    public MetricServerFilteringEntryTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MetricServerFilteringEntryType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MetricServerFilteringEntryType fromValue(String value) {
    return new MetricServerFilteringEntryType(value);
  }
}
