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
 * Grouping for process-memory treemaps: <code>process</code>, <code>user</code>, or <code>family
 * </code>.
 */
@JsonSerialize(
    using = TreeMapWidgetDefinitionGroupBy.TreeMapWidgetDefinitionGroupBySerializer.class)
public class TreeMapWidgetDefinitionGroupBy extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("process", "user", "family"));

  public static final TreeMapWidgetDefinitionGroupBy PROCESS =
      new TreeMapWidgetDefinitionGroupBy("process");
  public static final TreeMapWidgetDefinitionGroupBy USER =
      new TreeMapWidgetDefinitionGroupBy("user");
  public static final TreeMapWidgetDefinitionGroupBy FAMILY =
      new TreeMapWidgetDefinitionGroupBy("family");

  TreeMapWidgetDefinitionGroupBy(String value) {
    super(value, allowedValues);
  }

  public static class TreeMapWidgetDefinitionGroupBySerializer
      extends StdSerializer<TreeMapWidgetDefinitionGroupBy> {
    public TreeMapWidgetDefinitionGroupBySerializer(Class<TreeMapWidgetDefinitionGroupBy> t) {
      super(t);
    }

    public TreeMapWidgetDefinitionGroupBySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TreeMapWidgetDefinitionGroupBy value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TreeMapWidgetDefinitionGroupBy fromValue(String value) {
    return new TreeMapWidgetDefinitionGroupBy(value);
  }
}
