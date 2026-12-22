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

/** Identifies a deletion review. */
@JsonSerialize(using = AiGatewayDeletionReviewType.AiGatewayDeletionReviewTypeSerializer.class)
public class AiGatewayDeletionReviewType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("deletion-reviews"));

  public static final AiGatewayDeletionReviewType DELETION_REVIEWS =
      new AiGatewayDeletionReviewType("deletion-reviews");

  AiGatewayDeletionReviewType(String value) {
    super(value, allowedValues);
  }

  public static class AiGatewayDeletionReviewTypeSerializer
      extends StdSerializer<AiGatewayDeletionReviewType> {
    public AiGatewayDeletionReviewTypeSerializer(Class<AiGatewayDeletionReviewType> t) {
      super(t);
    }

    public AiGatewayDeletionReviewTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        AiGatewayDeletionReviewType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static AiGatewayDeletionReviewType fromValue(String value) {
    return new AiGatewayDeletionReviewType(value);
  }
}
