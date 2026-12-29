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

/** Whether an Azure request covers a single product or all products. */
@JsonSerialize(using = CommitmentsProductScope.CommitmentsProductScopeSerializer.class)
public class CommitmentsProductScope extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("single", "all"));

  public static final CommitmentsProductScope SINGLE = new CommitmentsProductScope("single");
  public static final CommitmentsProductScope ALL = new CommitmentsProductScope("all");

  CommitmentsProductScope(String value) {
    super(value, allowedValues);
  }

  public static class CommitmentsProductScopeSerializer
      extends StdSerializer<CommitmentsProductScope> {
    public CommitmentsProductScopeSerializer(Class<CommitmentsProductScope> t) {
      super(t);
    }

    public CommitmentsProductScopeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CommitmentsProductScope value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CommitmentsProductScope fromValue(String value) {
    return new CommitmentsProductScope(value);
  }
}
