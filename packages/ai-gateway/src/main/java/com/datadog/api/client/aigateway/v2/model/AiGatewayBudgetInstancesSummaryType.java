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

/** Budget instance summary resource type. */
@JsonSerialize(
    using = AiGatewayBudgetInstancesSummaryType.AiGatewayBudgetInstancesSummaryTypeSerializer.class)
public class AiGatewayBudgetInstancesSummaryType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("budget-instances-summary"));

  public static final AiGatewayBudgetInstancesSummaryType BUDGET_INSTANCES_SUMMARY =
      new AiGatewayBudgetInstancesSummaryType("budget-instances-summary");

  AiGatewayBudgetInstancesSummaryType(String value) {
    super(value, allowedValues);
  }

  public static class AiGatewayBudgetInstancesSummaryTypeSerializer
      extends StdSerializer<AiGatewayBudgetInstancesSummaryType> {
    public AiGatewayBudgetInstancesSummaryTypeSerializer(
        Class<AiGatewayBudgetInstancesSummaryType> t) {
      super(t);
    }

    public AiGatewayBudgetInstancesSummaryTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        AiGatewayBudgetInstancesSummaryType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static AiGatewayBudgetInstancesSummaryType fromValue(String value) {
    return new AiGatewayBudgetInstancesSummaryType(value);
  }
}
