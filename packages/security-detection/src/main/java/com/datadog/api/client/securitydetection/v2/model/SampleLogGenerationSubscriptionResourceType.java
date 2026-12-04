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

/** The type of the resource. The value should always be <code>subscriptions</code>. */
@JsonSerialize(
    using =
        SampleLogGenerationSubscriptionResourceType
            .SampleLogGenerationSubscriptionResourceTypeSerializer.class)
public class SampleLogGenerationSubscriptionResourceType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("subscriptions"));

  public static final SampleLogGenerationSubscriptionResourceType SUBSCRIPTIONS =
      new SampleLogGenerationSubscriptionResourceType("subscriptions");

  SampleLogGenerationSubscriptionResourceType(String value) {
    super(value, allowedValues);
  }

  public static class SampleLogGenerationSubscriptionResourceTypeSerializer
      extends StdSerializer<SampleLogGenerationSubscriptionResourceType> {
    public SampleLogGenerationSubscriptionResourceTypeSerializer(
        Class<SampleLogGenerationSubscriptionResourceType> t) {
      super(t);
    }

    public SampleLogGenerationSubscriptionResourceTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SampleLogGenerationSubscriptionResourceType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SampleLogGenerationSubscriptionResourceType fromValue(String value) {
    return new SampleLogGenerationSubscriptionResourceType(value);
  }
}
