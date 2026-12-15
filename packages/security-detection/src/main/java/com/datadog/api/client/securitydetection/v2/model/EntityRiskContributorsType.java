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

/** Resource type. */
@JsonSerialize(using = EntityRiskContributorsType.EntityRiskContributorsTypeSerializer.class)
public class EntityRiskContributorsType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("entity_risk_contributors"));

  public static final EntityRiskContributorsType ENTITY_RISK_CONTRIBUTORS =
      new EntityRiskContributorsType("entity_risk_contributors");

  EntityRiskContributorsType(String value) {
    super(value, allowedValues);
  }

  public static class EntityRiskContributorsTypeSerializer
      extends StdSerializer<EntityRiskContributorsType> {
    public EntityRiskContributorsTypeSerializer(Class<EntityRiskContributorsType> t) {
      super(t);
    }

    public EntityRiskContributorsTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        EntityRiskContributorsType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static EntityRiskContributorsType fromValue(String value) {
    return new EntityRiskContributorsType(value);
  }
}
