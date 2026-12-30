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

/** Sort direction for muted indicators. */
@JsonSerialize(using = MutedIndicatorSortOrder.MutedIndicatorSortOrderSerializer.class)
public class MutedIndicatorSortOrder extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("asc", "desc"));

  public static final MutedIndicatorSortOrder ASC = new MutedIndicatorSortOrder("asc");
  public static final MutedIndicatorSortOrder DESC = new MutedIndicatorSortOrder("desc");

  MutedIndicatorSortOrder(String value) {
    super(value, allowedValues);
  }

  public static class MutedIndicatorSortOrderSerializer
      extends StdSerializer<MutedIndicatorSortOrder> {
    public MutedIndicatorSortOrderSerializer(Class<MutedIndicatorSortOrder> t) {
      super(t);
    }

    public MutedIndicatorSortOrderSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        MutedIndicatorSortOrder value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static MutedIndicatorSortOrder fromValue(String value) {
    return new MutedIndicatorSortOrder(value);
  }
}
