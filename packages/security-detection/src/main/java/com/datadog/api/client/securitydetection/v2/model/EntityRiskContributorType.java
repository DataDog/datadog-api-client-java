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

/** The contributor type. */
@JsonSerialize(using = EntityRiskContributorType.EntityRiskContributorTypeSerializer.class)
public class EntityRiskContributorType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("detection_rule", "misconfiguration", "identity_risk"));

  public static final EntityRiskContributorType DETECTION_RULE =
      new EntityRiskContributorType("detection_rule");
  public static final EntityRiskContributorType MISCONFIGURATION =
      new EntityRiskContributorType("misconfiguration");
  public static final EntityRiskContributorType IDENTITY_RISK =
      new EntityRiskContributorType("identity_risk");

  EntityRiskContributorType(String value) {
    super(value, allowedValues);
  }

  public static class EntityRiskContributorTypeSerializer
      extends StdSerializer<EntityRiskContributorType> {
    public EntityRiskContributorTypeSerializer(Class<EntityRiskContributorType> t) {
      super(t);
    }

    public EntityRiskContributorTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        EntityRiskContributorType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static EntityRiskContributorType fromValue(String value) {
    return new EntityRiskContributorType(value);
  }
}
