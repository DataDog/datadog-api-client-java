/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.integrations.v2.model;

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

/** Slack user binding resource type. */
@JsonSerialize(using = SlackUserBindingType.SlackUserBindingTypeSerializer.class)
public class SlackUserBindingType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("team_id"));

  public static final SlackUserBindingType TEAM_ID = new SlackUserBindingType("team_id");

  SlackUserBindingType(String value) {
    super(value, allowedValues);
  }

  public static class SlackUserBindingTypeSerializer extends StdSerializer<SlackUserBindingType> {
    public SlackUserBindingTypeSerializer(Class<SlackUserBindingType> t) {
      super(t);
    }

    public SlackUserBindingTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SlackUserBindingType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SlackUserBindingType fromValue(String value) {
    return new SlackUserBindingType(value);
  }
}
