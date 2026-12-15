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

/** The contributor type these statistics describe. */
@JsonSerialize(
    using =
        EntityRiskContributorStatsElementType.EntityRiskContributorStatsElementTypeSerializer.class)
public class EntityRiskContributorStatsElementType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("signals", "misconfigurations", "identity_risks"));

  public static final EntityRiskContributorStatsElementType SIGNALS =
      new EntityRiskContributorStatsElementType("signals");
  public static final EntityRiskContributorStatsElementType MISCONFIGURATIONS =
      new EntityRiskContributorStatsElementType("misconfigurations");
  public static final EntityRiskContributorStatsElementType IDENTITY_RISKS =
      new EntityRiskContributorStatsElementType("identity_risks");

  EntityRiskContributorStatsElementType(String value) {
    super(value, allowedValues);
  }

  public static class EntityRiskContributorStatsElementTypeSerializer
      extends StdSerializer<EntityRiskContributorStatsElementType> {
    public EntityRiskContributorStatsElementTypeSerializer(
        Class<EntityRiskContributorStatsElementType> t) {
      super(t);
    }

    public EntityRiskContributorStatsElementTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        EntityRiskContributorStatsElementType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static EntityRiskContributorStatsElementType fromValue(String value) {
    return new EntityRiskContributorStatsElementType(value);
  }
}
