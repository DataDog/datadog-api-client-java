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

/** Request type discriminator. */
@JsonSerialize(
    using = RetentionCurveRequestRequestType.RetentionCurveRequestRequestTypeSerializer.class)
public class RetentionCurveRequestRequestType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("retention_curve"));

  public static final RetentionCurveRequestRequestType RETENTION_CURVE =
      new RetentionCurveRequestRequestType("retention_curve");

  RetentionCurveRequestRequestType(String value) {
    super(value, allowedValues);
  }

  public static class RetentionCurveRequestRequestTypeSerializer
      extends StdSerializer<RetentionCurveRequestRequestType> {
    public RetentionCurveRequestRequestTypeSerializer(Class<RetentionCurveRequestRequestType> t) {
      super(t);
    }

    public RetentionCurveRequestRequestTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RetentionCurveRequestRequestType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RetentionCurveRequestRequestType fromValue(String value) {
    return new RetentionCurveRequestRequestType(value);
  }
}
