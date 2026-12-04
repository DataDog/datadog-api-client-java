/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.dashboards.v1.model;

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

/** Use <code>"*"</code> to query all indexes. */
@JsonSerialize(
    using =
        FormulaAndFunctionProductAnalyticsExtendedQueryDefinitionIndexesItems
            .FormulaAndFunctionProductAnalyticsExtendedQueryDefinitionIndexesItemsSerializer.class)
public class FormulaAndFunctionProductAnalyticsExtendedQueryDefinitionIndexesItems
    extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("*"));

  public static final FormulaAndFunctionProductAnalyticsExtendedQueryDefinitionIndexesItems ALL =
      new FormulaAndFunctionProductAnalyticsExtendedQueryDefinitionIndexesItems("*");

  FormulaAndFunctionProductAnalyticsExtendedQueryDefinitionIndexesItems(String value) {
    super(value, allowedValues);
  }

  public static
  class FormulaAndFunctionProductAnalyticsExtendedQueryDefinitionIndexesItemsSerializer
      extends StdSerializer<FormulaAndFunctionProductAnalyticsExtendedQueryDefinitionIndexesItems> {
    public FormulaAndFunctionProductAnalyticsExtendedQueryDefinitionIndexesItemsSerializer(
        Class<FormulaAndFunctionProductAnalyticsExtendedQueryDefinitionIndexesItems> t) {
      super(t);
    }

    public FormulaAndFunctionProductAnalyticsExtendedQueryDefinitionIndexesItemsSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        FormulaAndFunctionProductAnalyticsExtendedQueryDefinitionIndexesItems value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static FormulaAndFunctionProductAnalyticsExtendedQueryDefinitionIndexesItems fromValue(
      String value) {
    return new FormulaAndFunctionProductAnalyticsExtendedQueryDefinitionIndexesItems(value);
  }
}
