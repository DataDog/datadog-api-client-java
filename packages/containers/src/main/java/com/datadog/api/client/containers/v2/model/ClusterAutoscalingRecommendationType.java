/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.containers.v2.model;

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

/** The JSON:API resource type for a node pool recommendation. */
@JsonSerialize(
    using =
        ClusterAutoscalingRecommendationType.ClusterAutoscalingRecommendationTypeSerializer.class)
public class ClusterAutoscalingRecommendationType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("recommendation"));

  public static final ClusterAutoscalingRecommendationType RECOMMENDATION =
      new ClusterAutoscalingRecommendationType("recommendation");

  ClusterAutoscalingRecommendationType(String value) {
    super(value, allowedValues);
  }

  public static class ClusterAutoscalingRecommendationTypeSerializer
      extends StdSerializer<ClusterAutoscalingRecommendationType> {
    public ClusterAutoscalingRecommendationTypeSerializer(
        Class<ClusterAutoscalingRecommendationType> t) {
      super(t);
    }

    public ClusterAutoscalingRecommendationTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ClusterAutoscalingRecommendationType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ClusterAutoscalingRecommendationType fromValue(String value) {
    return new ClusterAutoscalingRecommendationType(value);
  }
}
