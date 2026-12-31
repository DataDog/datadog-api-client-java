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

/** Table Formula Variant2 Cell Display Mode. */
@JsonSerialize(
    using = TableFormulaVariant2CellDisplayMode.TableFormulaVariant2CellDisplayModeSerializer.class)
public class TableFormulaVariant2CellDisplayMode extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("trend"));

  public static final TableFormulaVariant2CellDisplayMode TREND =
      new TableFormulaVariant2CellDisplayMode("trend");

  TableFormulaVariant2CellDisplayMode(String value) {
    super(value, allowedValues);
  }

  public static class TableFormulaVariant2CellDisplayModeSerializer
      extends StdSerializer<TableFormulaVariant2CellDisplayMode> {
    public TableFormulaVariant2CellDisplayModeSerializer(
        Class<TableFormulaVariant2CellDisplayMode> t) {
      super(t);
    }

    public TableFormulaVariant2CellDisplayModeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TableFormulaVariant2CellDisplayMode value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static TableFormulaVariant2CellDisplayMode fromValue(String value) {
    return new TableFormulaVariant2CellDisplayMode(value);
  }
}
