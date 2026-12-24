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
@JsonSerialize(using = TextMatchDoesNotContainType.TextMatchDoesNotContainTypeSerializer.class)
public class TextMatchDoesNotContainType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("does_not_contain"));

  public static final TextMatchDoesNotContainType DOES_NOT_CONTAIN =
      new TextMatchDoesNotContainType("does_not_contain");

  TextMatchDoesNotContainType(String value) {
    super(value, allowedValues);
  }

  public static class TextMatchDoesNotContainTypeSerializer
      extends StdSerializer<TextMatchDoesNotContainType> {
    public TextMatchDoesNotContainTypeSerializer(Class<TextMatchDoesNotContainType> t) {
      super(t);
    }

    public TextMatchDoesNotContainTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TextMatchDoesNotContainType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TextMatchDoesNotContainType fromValue(String value) {
    return new TextMatchDoesNotContainType(value);
  }
}
