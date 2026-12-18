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

/** Sort order of a filtering rule list. Prefix with <code>-</code> for descending order. */
@JsonSerialize(using = MetricFilteringRuleSort.MetricFilteringRuleSortSerializer.class)
public class MetricFilteringRuleSort extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("-modified_at", "modified_at", "name", "-name"));

  public static final MetricFilteringRuleSort MODIFIED_AT_DESCENDING =
      new MetricFilteringRuleSort("-modified_at");
  public static final MetricFilteringRuleSort MODIFIED_AT_ASCENDING =
      new MetricFilteringRuleSort("modified_at");
  public static final MetricFilteringRuleSort NAME_ASCENDING = new MetricFilteringRuleSort("name");
  public static final MetricFilteringRuleSort NAME_DESCENDING =
      new MetricFilteringRuleSort("-name");

  MetricFilteringRuleSort(String value) {
    super(value, allowedValues);
  }

  public static class MetricFilteringRuleSortSerializer
      extends StdSerializer<MetricFilteringRuleSort> {
    public MetricFilteringRuleSortSerializer(Class<MetricFilteringRuleSort> t) {
      super(t);
    }

    public MetricFilteringRuleSortSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MetricFilteringRuleSort value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MetricFilteringRuleSort fromValue(String value) {
    return new MetricFilteringRuleSort(value);
  }
}
