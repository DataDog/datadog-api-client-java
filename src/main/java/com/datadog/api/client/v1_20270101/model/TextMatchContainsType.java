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
@JsonSerialize(using = TextMatchContainsType.TextMatchContainsTypeSerializer.class)
public class TextMatchContainsType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("contains"));

  public static final TextMatchContainsType CONTAINS = new TextMatchContainsType("contains");

  TextMatchContainsType(String value) {
    super(value, allowedValues);
  }

  public static class TextMatchContainsTypeSerializer extends StdSerializer<TextMatchContainsType> {
    public TextMatchContainsTypeSerializer(Class<TextMatchContainsType> t) {
      super(t);
    }

    public TextMatchContainsTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TextMatchContainsType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TextMatchContainsType fromValue(String value) {
    return new TextMatchContainsType(value);
  }
}
