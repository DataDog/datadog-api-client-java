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

/** Coverage type for a <code>MANAGED</code> holdout. */
@JsonSerialize(using = ExperimentsHoldoutFilterType.ExperimentsHoldoutFilterTypeSerializer.class)
public class ExperimentsHoldoutFilterType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("GLOBAL", "SELECTIVE"));

  public static final ExperimentsHoldoutFilterType GLOBAL =
      new ExperimentsHoldoutFilterType("GLOBAL");
  public static final ExperimentsHoldoutFilterType SELECTIVE =
      new ExperimentsHoldoutFilterType("SELECTIVE");

  ExperimentsHoldoutFilterType(String value) {
    super(value, allowedValues);
  }

  public static class ExperimentsHoldoutFilterTypeSerializer
      extends StdSerializer<ExperimentsHoldoutFilterType> {
    public ExperimentsHoldoutFilterTypeSerializer(Class<ExperimentsHoldoutFilterType> t) {
      super(t);
    }

    public ExperimentsHoldoutFilterTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ExperimentsHoldoutFilterType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ExperimentsHoldoutFilterType fromValue(String value) {
    return new ExperimentsHoldoutFilterType(value);
  }
}
