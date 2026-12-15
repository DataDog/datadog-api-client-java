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

/** Whether the contribution is applied as points or as a multiplier. */
@JsonSerialize(
    using = EntityRiskScoreContributionType.EntityRiskScoreContributionTypeSerializer.class)
public class EntityRiskScoreContributionType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("points", "multiplier"));

  public static final EntityRiskScoreContributionType POINTS =
      new EntityRiskScoreContributionType("points");
  public static final EntityRiskScoreContributionType MULTIPLIER =
      new EntityRiskScoreContributionType("multiplier");

  EntityRiskScoreContributionType(String value) {
    super(value, allowedValues);
  }

  public static class EntityRiskScoreContributionTypeSerializer
      extends StdSerializer<EntityRiskScoreContributionType> {
    public EntityRiskScoreContributionTypeSerializer(Class<EntityRiskScoreContributionType> t) {
      super(t);
    }

    public EntityRiskScoreContributionTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        EntityRiskScoreContributionType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static EntityRiskScoreContributionType fromValue(String value) {
    return new EntityRiskScoreContributionType(value);
  }
}
