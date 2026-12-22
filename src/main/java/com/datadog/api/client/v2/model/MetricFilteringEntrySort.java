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

/** Sort order of a filtering entry list. Prefix with <code>-</code> for descending order. */
@JsonSerialize(using = MetricFilteringEntrySort.MetricFilteringEntrySortSerializer.class)
public class MetricFilteringEntrySort extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("value", "-value", "updated_timestamp", "-updated_timestamp"));

  public static final MetricFilteringEntrySort VALUE_ASCENDING =
      new MetricFilteringEntrySort("value");
  public static final MetricFilteringEntrySort VALUE_DESCENDING =
      new MetricFilteringEntrySort("-value");
  public static final MetricFilteringEntrySort UPDATED_TIMESTAMP_ASCENDING =
      new MetricFilteringEntrySort("updated_timestamp");
  public static final MetricFilteringEntrySort UPDATED_TIMESTAMP_DESCENDING =
      new MetricFilteringEntrySort("-updated_timestamp");

  MetricFilteringEntrySort(String value) {
    super(value, allowedValues);
  }

  public static class MetricFilteringEntrySortSerializer
      extends StdSerializer<MetricFilteringEntrySort> {
    public MetricFilteringEntrySortSerializer(Class<MetricFilteringEntrySort> t) {
      super(t);
    }

    public MetricFilteringEntrySortSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MetricFilteringEntrySort value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MetricFilteringEntrySort fromValue(String value) {
    return new MetricFilteringEntrySort(value);
  }
}
