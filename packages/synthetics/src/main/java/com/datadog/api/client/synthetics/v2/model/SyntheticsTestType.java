/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.synthetics.v2.model;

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

/** Type of the Synthetic test that produced this result. */
@JsonSerialize(using = SyntheticsTestType.SyntheticsTestTypeSerializer.class)
public class SyntheticsTestType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("api", "browser", "mobile", "network"));

  public static final SyntheticsTestType API = new SyntheticsTestType("api");
  public static final SyntheticsTestType BROWSER = new SyntheticsTestType("browser");
  public static final SyntheticsTestType MOBILE = new SyntheticsTestType("mobile");
  public static final SyntheticsTestType NETWORK = new SyntheticsTestType("network");

  SyntheticsTestType(String value) {
    super(value, allowedValues);
  }

  public static class SyntheticsTestTypeSerializer extends StdSerializer<SyntheticsTestType> {
    public SyntheticsTestTypeSerializer(Class<SyntheticsTestType> t) {
      super(t);
    }

    public SyntheticsTestTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(SyntheticsTestType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SyntheticsTestType fromValue(String value) {
    return new SyntheticsTestType(value);
  }
}
