/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.rum.v2.model;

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

/** The product whose events the retention filter applies to. */
@JsonSerialize(using = RumRetentionFilterTrack.RumRetentionFilterTrackSerializer.class)
public class RumRetentionFilterTrack extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("rum", "product_analytics"));

  public static final RumRetentionFilterTrack RUM = new RumRetentionFilterTrack("rum");
  public static final RumRetentionFilterTrack PRODUCT_ANALYTICS =
      new RumRetentionFilterTrack("product_analytics");

  RumRetentionFilterTrack(String value) {
    super(value, allowedValues);
  }

  public static class RumRetentionFilterTrackSerializer
      extends StdSerializer<RumRetentionFilterTrack> {
    public RumRetentionFilterTrackSerializer(Class<RumRetentionFilterTrack> t) {
      super(t);
    }

    public RumRetentionFilterTrackSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RumRetentionFilterTrack value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RumRetentionFilterTrack fromValue(String value) {
    return new RumRetentionFilterTrack(value);
  }
}
