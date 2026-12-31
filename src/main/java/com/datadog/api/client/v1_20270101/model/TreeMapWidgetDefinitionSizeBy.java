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

/** Tree Map Widget Definition Size By. */
@JsonSerialize(using = TreeMapWidgetDefinitionSizeBy.TreeMapWidgetDefinitionSizeBySerializer.class)
public class TreeMapWidgetDefinitionSizeBy extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("pct_cpu", "pct_mem"));

  public static final TreeMapWidgetDefinitionSizeBy PCT_CPU =
      new TreeMapWidgetDefinitionSizeBy("pct_cpu");
  public static final TreeMapWidgetDefinitionSizeBy PCT_MEM =
      new TreeMapWidgetDefinitionSizeBy("pct_mem");

  TreeMapWidgetDefinitionSizeBy(String value) {
    super(value, allowedValues);
  }

  public static class TreeMapWidgetDefinitionSizeBySerializer
      extends StdSerializer<TreeMapWidgetDefinitionSizeBy> {
    public TreeMapWidgetDefinitionSizeBySerializer(Class<TreeMapWidgetDefinitionSizeBy> t) {
      super(t);
    }

    public TreeMapWidgetDefinitionSizeBySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TreeMapWidgetDefinitionSizeBy value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TreeMapWidgetDefinitionSizeBy fromValue(String value) {
    return new TreeMapWidgetDefinitionSizeBy(value);
  }
}
