/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.securitydetection.v2.model;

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

/** The supported STIX specification version. */
@JsonSerialize(using = STIXSpecVersion.STIXSpecVersionSerializer.class)
public class STIXSpecVersion extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("2.1"));

  public static final STIXSpecVersion VERSION_2_1 = new STIXSpecVersion("2.1");

  STIXSpecVersion(String value) {
    super(value, allowedValues);
  }

  public static class STIXSpecVersionSerializer extends StdSerializer<STIXSpecVersion> {
    public STIXSpecVersionSerializer(Class<STIXSpecVersion> t) {
      super(t);
    }

    public STIXSpecVersionSerializer() {
      this(null);
    }

    @Override
    public void serialize(STIXSpecVersion value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static STIXSpecVersion fromValue(String value) {
    return new STIXSpecVersion(value);
  }
}
