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
@JsonSerialize(
    using = ApmRecommendationsStreamGroupByType.ApmRecommendationsStreamGroupByTypeSerializer.class)
public class ApmRecommendationsStreamGroupByType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("custom_service_tag"));

  public static final ApmRecommendationsStreamGroupByType CUSTOM_SERVICE_TAG =
      new ApmRecommendationsStreamGroupByType("custom_service_tag");

  ApmRecommendationsStreamGroupByType(String value) {
    super(value, allowedValues);
  }

  public static class ApmRecommendationsStreamGroupByTypeSerializer
      extends StdSerializer<ApmRecommendationsStreamGroupByType> {
    public ApmRecommendationsStreamGroupByTypeSerializer(
        Class<ApmRecommendationsStreamGroupByType> t) {
      super(t);
    }

    public ApmRecommendationsStreamGroupByTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ApmRecommendationsStreamGroupByType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ApmRecommendationsStreamGroupByType fromValue(String value) {
    return new ApmRecommendationsStreamGroupByType(value);
  }
}
