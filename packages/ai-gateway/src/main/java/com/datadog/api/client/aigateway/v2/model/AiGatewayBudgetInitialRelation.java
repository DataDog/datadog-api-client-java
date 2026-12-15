/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.aigateway.v2.model;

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

/** View or Edit access granted to restriction policy principals. */
@JsonSerialize(
    using = AiGatewayBudgetInitialRelation.AiGatewayBudgetInitialRelationSerializer.class)
public class AiGatewayBudgetInitialRelation extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("viewer", "editor"));

  public static final AiGatewayBudgetInitialRelation VIEWER =
      new AiGatewayBudgetInitialRelation("viewer");
  public static final AiGatewayBudgetInitialRelation EDITOR =
      new AiGatewayBudgetInitialRelation("editor");

  AiGatewayBudgetInitialRelation(String value) {
    super(value, allowedValues);
  }

  public static class AiGatewayBudgetInitialRelationSerializer
      extends StdSerializer<AiGatewayBudgetInitialRelation> {
    public AiGatewayBudgetInitialRelationSerializer(Class<AiGatewayBudgetInitialRelation> t) {
      super(t);
    }

    public AiGatewayBudgetInitialRelationSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        AiGatewayBudgetInitialRelation value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static AiGatewayBudgetInitialRelation fromValue(String value) {
    return new AiGatewayBudgetInitialRelation(value);
  }
}
