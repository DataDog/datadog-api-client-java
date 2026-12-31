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
 * Defines the condition for a successful return: - conversion_on: The entity returned exactly
 * within the return period - conversion_on_or_after: The entity returned on or after the specified
 * return period
 */
@JsonSerialize(
    using = RetentionSearchReturnCondition.RetentionSearchReturnConditionSerializer.class)
public class RetentionSearchReturnCondition extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("conversion_on", "conversion_on_or_after"));

  public static final RetentionSearchReturnCondition CONVERSION_ON =
      new RetentionSearchReturnCondition("conversion_on");
  public static final RetentionSearchReturnCondition CONVERSION_ON_OR_AFTER =
      new RetentionSearchReturnCondition("conversion_on_or_after");

  RetentionSearchReturnCondition(String value) {
    super(value, allowedValues);
  }

  public static class RetentionSearchReturnConditionSerializer
      extends StdSerializer<RetentionSearchReturnCondition> {
    public RetentionSearchReturnConditionSerializer(Class<RetentionSearchReturnCondition> t) {
      super(t);
    }

    public RetentionSearchReturnConditionSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RetentionSearchReturnCondition value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RetentionSearchReturnCondition fromValue(String value) {
    return new RetentionSearchReturnCondition(value);
  }
}
