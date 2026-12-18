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

/** Active holdout lifecycle status filter value. */
@JsonSerialize(
    using = ExperimentsHoldoutFilterStatus.ExperimentsHoldoutFilterStatusSerializer.class)
public class ExperimentsHoldoutFilterStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("PENDING", "INCLUDING", "WAITING_FOR_ANALYSIS", "ANALYSING", "COMPLETE"));

  public static final ExperimentsHoldoutFilterStatus PENDING =
      new ExperimentsHoldoutFilterStatus("PENDING");
  public static final ExperimentsHoldoutFilterStatus INCLUDING =
      new ExperimentsHoldoutFilterStatus("INCLUDING");
  public static final ExperimentsHoldoutFilterStatus WAITING_FOR_ANALYSIS =
      new ExperimentsHoldoutFilterStatus("WAITING_FOR_ANALYSIS");
  public static final ExperimentsHoldoutFilterStatus ANALYSING =
      new ExperimentsHoldoutFilterStatus("ANALYSING");
  public static final ExperimentsHoldoutFilterStatus COMPLETE =
      new ExperimentsHoldoutFilterStatus("COMPLETE");

  ExperimentsHoldoutFilterStatus(String value) {
    super(value, allowedValues);
  }

  public static class ExperimentsHoldoutFilterStatusSerializer
      extends StdSerializer<ExperimentsHoldoutFilterStatus> {
    public ExperimentsHoldoutFilterStatusSerializer(Class<ExperimentsHoldoutFilterStatus> t) {
      super(t);
    }

    public ExperimentsHoldoutFilterStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ExperimentsHoldoutFilterStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ExperimentsHoldoutFilterStatus fromValue(String value) {
    return new ExperimentsHoldoutFilterStatus(value);
  }
}
