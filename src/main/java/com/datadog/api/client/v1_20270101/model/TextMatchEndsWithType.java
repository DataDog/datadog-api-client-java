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
@JsonSerialize(using = TextMatchEndsWithType.TextMatchEndsWithTypeSerializer.class)
public class TextMatchEndsWithType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("ends_with"));

  public static final TextMatchEndsWithType ENDS_WITH = new TextMatchEndsWithType("ends_with");

  TextMatchEndsWithType(String value) {
    super(value, allowedValues);
  }

  public static class TextMatchEndsWithTypeSerializer extends StdSerializer<TextMatchEndsWithType> {
    public TextMatchEndsWithTypeSerializer(Class<TextMatchEndsWithType> t) {
      super(t);
    }

    public TextMatchEndsWithTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TextMatchEndsWithType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TextMatchEndsWithType fromValue(String value) {
    return new TextMatchEndsWithType(value);
  }
}
