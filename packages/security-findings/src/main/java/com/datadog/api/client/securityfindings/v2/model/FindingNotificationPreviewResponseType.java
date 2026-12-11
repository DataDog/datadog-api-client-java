/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.securityfindings.v2.model;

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

/** The type of the notification preview response. */
@JsonSerialize(
    using =
        FindingNotificationPreviewResponseType.FindingNotificationPreviewResponseTypeSerializer
            .class)
public class FindingNotificationPreviewResponseType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("notification_preview_response"));

  public static final FindingNotificationPreviewResponseType NOTIFICATION_PREVIEW_RESPONSE =
      new FindingNotificationPreviewResponseType("notification_preview_response");

  FindingNotificationPreviewResponseType(String value) {
    super(value, allowedValues);
  }

  public static class FindingNotificationPreviewResponseTypeSerializer
      extends StdSerializer<FindingNotificationPreviewResponseType> {
    public FindingNotificationPreviewResponseTypeSerializer(
        Class<FindingNotificationPreviewResponseType> t) {
      super(t);
    }

    public FindingNotificationPreviewResponseTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        FindingNotificationPreviewResponseType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static FindingNotificationPreviewResponseType fromValue(String value) {
    return new FindingNotificationPreviewResponseType(value);
  }
}
