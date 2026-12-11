/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.rum.v2.model;

import com.datadog.api.client.core.ModelEnum;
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

/** The type of source map. Always <code>ios</code> for iOS dSYM source maps. */
@JsonSerialize(using = IOSSourcemapMapKind.IOSSourcemapMapKindSerializer.class)
public class IOSSourcemapMapKind extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("ios"));

  public static final IOSSourcemapMapKind IOS = new IOSSourcemapMapKind("ios");

  IOSSourcemapMapKind(String value) {
    super(value, allowedValues);
  }

  public static class IOSSourcemapMapKindSerializer extends StdSerializer<IOSSourcemapMapKind> {
    public IOSSourcemapMapKindSerializer(Class<IOSSourcemapMapKind> t) {
      super(t);
    }

    public IOSSourcemapMapKindSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IOSSourcemapMapKind value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IOSSourcemapMapKind fromValue(String value) {
    return new IOSSourcemapMapKind(value);
  }
}
