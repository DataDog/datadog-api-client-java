/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v2.model;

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

/** Field to sort muted indicators by. */
@JsonSerialize(using = MutedIndicatorSortField.MutedIndicatorSortFieldSerializer.class)
public class MutedIndicatorSortField extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("indicator", "indicator_type", "source", "reason"));

  public static final MutedIndicatorSortField INDICATOR = new MutedIndicatorSortField("indicator");
  public static final MutedIndicatorSortField INDICATOR_TYPE =
      new MutedIndicatorSortField("indicator_type");
  public static final MutedIndicatorSortField SOURCE = new MutedIndicatorSortField("source");
  public static final MutedIndicatorSortField REASON = new MutedIndicatorSortField("reason");

  MutedIndicatorSortField(String value) {
    super(value, allowedValues);
  }

  public static class MutedIndicatorSortFieldSerializer
      extends StdSerializer<MutedIndicatorSortField> {
    public MutedIndicatorSortFieldSerializer(Class<MutedIndicatorSortField> t) {
      super(t);
    }

    public MutedIndicatorSortFieldSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MutedIndicatorSortField value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MutedIndicatorSortField fromValue(String value) {
    return new MutedIndicatorSortField(value);
  }
}
