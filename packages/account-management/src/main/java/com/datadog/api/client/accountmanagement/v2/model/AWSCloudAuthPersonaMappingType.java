/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.accountmanagement.v2.model;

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

/** Type identifier for AWS cloud authentication persona mapping */
@JsonSerialize(
    using = AWSCloudAuthPersonaMappingType.AWSCloudAuthPersonaMappingTypeSerializer.class)
public class AWSCloudAuthPersonaMappingType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("aws_cloud_auth_config"));

  public static final AWSCloudAuthPersonaMappingType AWS_CLOUD_AUTH_CONFIG =
      new AWSCloudAuthPersonaMappingType("aws_cloud_auth_config");

  AWSCloudAuthPersonaMappingType(String value) {
    super(value, allowedValues);
  }

  public static class AWSCloudAuthPersonaMappingTypeSerializer
      extends StdSerializer<AWSCloudAuthPersonaMappingType> {
    public AWSCloudAuthPersonaMappingTypeSerializer(Class<AWSCloudAuthPersonaMappingType> t) {
      super(t);
    }

    public AWSCloudAuthPersonaMappingTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        AWSCloudAuthPersonaMappingType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static AWSCloudAuthPersonaMappingType fromValue(String value) {
    return new AWSCloudAuthPersonaMappingType(value);
  }
}
