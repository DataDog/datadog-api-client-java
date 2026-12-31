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

/**
 * Alignment behavior by window type: - month is calendar aligned (months are not uniformly sized
 * due to leap years, February, etc) - week is calendar aligned (starts on Monday), rather than
 * using the same weekday as today - days are calculated relative to midnight
 */
@JsonSerialize(using = CohortWindowSize.CohortWindowSizeSerializer.class)
public class CohortWindowSize extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("day", "week", "month"));

  public static final CohortWindowSize DAY = new CohortWindowSize("day");
  public static final CohortWindowSize WEEK = new CohortWindowSize("week");
  public static final CohortWindowSize MONTH = new CohortWindowSize("month");

  CohortWindowSize(String value) {
    super(value, allowedValues);
  }

  public static class CohortWindowSizeSerializer extends StdSerializer<CohortWindowSize> {
    public CohortWindowSizeSerializer(Class<CohortWindowSize> t) {
      super(t);
    }

    public CohortWindowSizeSerializer() {
      this(null);
    }

    @Override
    public void serialize(CohortWindowSize value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CohortWindowSize fromValue(String value) {
    return new CohortWindowSize(value);
  }
}
