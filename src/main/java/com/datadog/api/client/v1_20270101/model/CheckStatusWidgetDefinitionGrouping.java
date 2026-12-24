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

/** Check Status Widget Definition Grouping. */
@JsonSerialize(
    using = CheckStatusWidgetDefinitionGrouping.CheckStatusWidgetDefinitionGroupingSerializer.class)
public class CheckStatusWidgetDefinitionGrouping extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("check", "cluster"));

  public static final CheckStatusWidgetDefinitionGrouping CHECK =
      new CheckStatusWidgetDefinitionGrouping("check");
  public static final CheckStatusWidgetDefinitionGrouping CLUSTER =
      new CheckStatusWidgetDefinitionGrouping("cluster");

  CheckStatusWidgetDefinitionGrouping(String value) {
    super(value, allowedValues);
  }

  public static class CheckStatusWidgetDefinitionGroupingSerializer
      extends StdSerializer<CheckStatusWidgetDefinitionGrouping> {
    public CheckStatusWidgetDefinitionGroupingSerializer(
        Class<CheckStatusWidgetDefinitionGrouping> t) {
      super(t);
    }

    public CheckStatusWidgetDefinitionGroupingSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CheckStatusWidgetDefinitionGrouping value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CheckStatusWidgetDefinitionGrouping fromValue(String value) {
    return new CheckStatusWidgetDefinitionGrouping(value);
  }
}
