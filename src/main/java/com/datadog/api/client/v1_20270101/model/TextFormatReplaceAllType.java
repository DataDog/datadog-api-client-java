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
@JsonSerialize(using = TextFormatReplaceAllType.TextFormatReplaceAllTypeSerializer.class)
public class TextFormatReplaceAllType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("all"));

  public static final TextFormatReplaceAllType ALL = new TextFormatReplaceAllType("all");

  TextFormatReplaceAllType(String value) {
    super(value, allowedValues);
  }

  public static class TextFormatReplaceAllTypeSerializer
      extends StdSerializer<TextFormatReplaceAllType> {
    public TextFormatReplaceAllTypeSerializer(Class<TextFormatReplaceAllType> t) {
      super(t);
    }

    public TextFormatReplaceAllTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TextFormatReplaceAllType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TextFormatReplaceAllType fromValue(String value) {
    return new TextFormatReplaceAllType(value);
  }
}
