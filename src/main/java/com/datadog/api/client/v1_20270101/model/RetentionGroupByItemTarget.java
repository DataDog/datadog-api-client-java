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

/** Retention Group By Item Target. */
@JsonSerialize(using = RetentionGroupByItemTarget.RetentionGroupByItemTargetSerializer.class)
public class RetentionGroupByItemTarget extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("cohort", "return_period"));

  public static final RetentionGroupByItemTarget COHORT = new RetentionGroupByItemTarget("cohort");
  public static final RetentionGroupByItemTarget RETURN_PERIOD =
      new RetentionGroupByItemTarget("return_period");

  RetentionGroupByItemTarget(String value) {
    super(value, allowedValues);
  }

  public static class RetentionGroupByItemTargetSerializer
      extends StdSerializer<RetentionGroupByItemTarget> {
    public RetentionGroupByItemTargetSerializer(Class<RetentionGroupByItemTarget> t) {
      super(t);
    }

    public RetentionGroupByItemTargetSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RetentionGroupByItemTarget value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RetentionGroupByItemTarget fromValue(String value) {
    return new RetentionGroupByItemTarget(value);
  }
}
