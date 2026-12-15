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

/** The type identifier for a serialized regex. Always <code>regex</code>. */
@JsonSerialize(
    using = RUMSdkConfigSerializedRegexType.RUMSdkConfigSerializedRegexTypeSerializer.class)
public class RUMSdkConfigSerializedRegexType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("regex"));

  public static final RUMSdkConfigSerializedRegexType REGEX =
      new RUMSdkConfigSerializedRegexType("regex");

  RUMSdkConfigSerializedRegexType(String value) {
    super(value, allowedValues);
  }

  public static class RUMSdkConfigSerializedRegexTypeSerializer
      extends StdSerializer<RUMSdkConfigSerializedRegexType> {
    public RUMSdkConfigSerializedRegexTypeSerializer(Class<RUMSdkConfigSerializedRegexType> t) {
      super(t);
    }

    public RUMSdkConfigSerializedRegexTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RUMSdkConfigSerializedRegexType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RUMSdkConfigSerializedRegexType fromValue(String value) {
    return new RUMSdkConfigSerializedRegexType(value);
  }
}
