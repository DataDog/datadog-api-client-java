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

/** Type discriminator. */
@JsonSerialize(using = SloListQueryRollupType.SloListQueryRollupTypeSerializer.class)
public class SloListQueryRollupType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("day", "week", "month"));

  public static final SloListQueryRollupType DAY = new SloListQueryRollupType("day");
  public static final SloListQueryRollupType WEEK = new SloListQueryRollupType("week");
  public static final SloListQueryRollupType MONTH = new SloListQueryRollupType("month");

  SloListQueryRollupType(String value) {
    super(value, allowedValues);
  }

  public static class SloListQueryRollupTypeSerializer
      extends StdSerializer<SloListQueryRollupType> {
    public SloListQueryRollupTypeSerializer(Class<SloListQueryRollupType> t) {
      super(t);
    }

    public SloListQueryRollupTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SloListQueryRollupType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SloListQueryRollupType fromValue(String value) {
    return new SloListQueryRollupType(value);
  }
}
