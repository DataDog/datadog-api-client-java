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

/** User Journey Funnel Query Compute Metric. */
@JsonSerialize(
    using = UserJourneyFunnelQueryComputeMetric.UserJourneyFunnelQueryComputeMetricSerializer.class)
public class UserJourneyFunnelQueryComputeMetric extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("@usr.id", "@session.id", "__dd.conversion_rate", "__dd.conversion"));

  public static final UserJourneyFunnelQueryComputeMetric USR_ID =
      new UserJourneyFunnelQueryComputeMetric("@usr.id");
  public static final UserJourneyFunnelQueryComputeMetric SESSION_ID =
      new UserJourneyFunnelQueryComputeMetric("@session.id");
  public static final UserJourneyFunnelQueryComputeMetric DD_CONVERSION_RATE =
      new UserJourneyFunnelQueryComputeMetric("__dd.conversion_rate");
  public static final UserJourneyFunnelQueryComputeMetric DD_CONVERSION =
      new UserJourneyFunnelQueryComputeMetric("__dd.conversion");

  UserJourneyFunnelQueryComputeMetric(String value) {
    super(value, allowedValues);
  }

  public static class UserJourneyFunnelQueryComputeMetricSerializer
      extends StdSerializer<UserJourneyFunnelQueryComputeMetric> {
    public UserJourneyFunnelQueryComputeMetricSerializer(
        Class<UserJourneyFunnelQueryComputeMetric> t) {
      super(t);
    }

    public UserJourneyFunnelQueryComputeMetricSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        UserJourneyFunnelQueryComputeMetric value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static UserJourneyFunnelQueryComputeMetric fromValue(String value) {
    return new UserJourneyFunnelQueryComputeMetric(value);
  }
}
