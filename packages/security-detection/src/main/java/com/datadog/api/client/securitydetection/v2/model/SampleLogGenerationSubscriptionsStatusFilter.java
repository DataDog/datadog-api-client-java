/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.securitydetection.v2.model;

import com.datadog.api.client.core.ModelEnum;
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
 * Filter that controls whether to return only active subscriptions or every subscription on record.
 */
@JsonSerialize(
    using =
        SampleLogGenerationSubscriptionsStatusFilter
            .SampleLogGenerationSubscriptionsStatusFilterSerializer.class)
public class SampleLogGenerationSubscriptionsStatusFilter extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("active", "all"));

  public static final SampleLogGenerationSubscriptionsStatusFilter ACTIVE =
      new SampleLogGenerationSubscriptionsStatusFilter("active");
  public static final SampleLogGenerationSubscriptionsStatusFilter ALL =
      new SampleLogGenerationSubscriptionsStatusFilter("all");

  SampleLogGenerationSubscriptionsStatusFilter(String value) {
    super(value, allowedValues);
  }

  public static class SampleLogGenerationSubscriptionsStatusFilterSerializer
      extends StdSerializer<SampleLogGenerationSubscriptionsStatusFilter> {
    public SampleLogGenerationSubscriptionsStatusFilterSerializer(
        Class<SampleLogGenerationSubscriptionsStatusFilter> t) {
      super(t);
    }

    public SampleLogGenerationSubscriptionsStatusFilterSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SampleLogGenerationSubscriptionsStatusFilter value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SampleLogGenerationSubscriptionsStatusFilter fromValue(String value) {
    return new SampleLogGenerationSubscriptionsStatusFilter(value);
  }
}
