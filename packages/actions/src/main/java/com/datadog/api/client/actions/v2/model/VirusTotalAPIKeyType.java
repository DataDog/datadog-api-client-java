/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.actions.v2.model;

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

/** The definition of the <code>VirusTotalAPIKey</code> object. */
@JsonSerialize(using = VirusTotalAPIKeyType.VirusTotalAPIKeyTypeSerializer.class)
public class VirusTotalAPIKeyType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("VirusTotalAPIKey"));

  public static final VirusTotalAPIKeyType VIRUSTOTALAPIKEY =
      new VirusTotalAPIKeyType("VirusTotalAPIKey");

  VirusTotalAPIKeyType(String value) {
    super(value, allowedValues);
  }

  public static class VirusTotalAPIKeyTypeSerializer extends StdSerializer<VirusTotalAPIKeyType> {
    public VirusTotalAPIKeyTypeSerializer(Class<VirusTotalAPIKeyType> t) {
      super(t);
    }

    public VirusTotalAPIKeyTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        VirusTotalAPIKeyType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static VirusTotalAPIKeyType fromValue(String value) {
    return new VirusTotalAPIKeyType(value);
  }
}
