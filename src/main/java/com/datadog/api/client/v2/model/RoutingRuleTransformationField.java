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

/** The Page text field to transform. */
@JsonSerialize(
    using = RoutingRuleTransformationField.RoutingRuleTransformationFieldSerializer.class)
public class RoutingRuleTransformationField extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("title", "description"));

  public static final RoutingRuleTransformationField TITLE =
      new RoutingRuleTransformationField("title");
  public static final RoutingRuleTransformationField DESCRIPTION =
      new RoutingRuleTransformationField("description");

  RoutingRuleTransformationField(String value) {
    super(value, allowedValues);
  }

  public static class RoutingRuleTransformationFieldSerializer
      extends StdSerializer<RoutingRuleTransformationField> {
    public RoutingRuleTransformationFieldSerializer(Class<RoutingRuleTransformationField> t) {
      super(t);
    }

    public RoutingRuleTransformationFieldSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RoutingRuleTransformationField value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RoutingRuleTransformationField fromValue(String value) {
    return new RoutingRuleTransformationField(value);
  }
}
