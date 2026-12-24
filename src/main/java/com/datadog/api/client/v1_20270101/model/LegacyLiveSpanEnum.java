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

/** Legacy Live Span Enum. */
@JsonSerialize(using = LegacyLiveSpanEnum.LegacyLiveSpanEnumSerializer.class)
public class LegacyLiveSpanEnum extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList(
              "global",
              "alert",
              "full_week",
              "full_month",
              "week_to_date",
              "month_to_date",
              "year_to_date"));

  public static final LegacyLiveSpanEnum GLOBAL = new LegacyLiveSpanEnum("global");
  public static final LegacyLiveSpanEnum ALERT = new LegacyLiveSpanEnum("alert");
  public static final LegacyLiveSpanEnum FULL_WEEK = new LegacyLiveSpanEnum("full_week");
  public static final LegacyLiveSpanEnum FULL_MONTH = new LegacyLiveSpanEnum("full_month");
  public static final LegacyLiveSpanEnum WEEK_TO_DATE = new LegacyLiveSpanEnum("week_to_date");
  public static final LegacyLiveSpanEnum MONTH_TO_DATE = new LegacyLiveSpanEnum("month_to_date");
  public static final LegacyLiveSpanEnum YEAR_TO_DATE = new LegacyLiveSpanEnum("year_to_date");

  LegacyLiveSpanEnum(String value) {
    super(value, allowedValues);
  }

  public static class LegacyLiveSpanEnumSerializer extends StdSerializer<LegacyLiveSpanEnum> {
    public LegacyLiveSpanEnumSerializer(Class<LegacyLiveSpanEnum> t) {
      super(t);
    }

    public LegacyLiveSpanEnumSerializer() {
      this(null);
    }

    @Override
    public void serialize(LegacyLiveSpanEnum value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static LegacyLiveSpanEnum fromValue(String value) {
    return new LegacyLiveSpanEnum(value);
  }
}
