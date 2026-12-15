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

/**
 * The notification status for the given finding type. <code>success</code> means a matching finding
 * was found and the test notification was queued. <code>default</code> means no matching finding
 * was found and a placeholder test notification was queued instead. <code>error</code> means the
 * test notification couldn't be built or queued. A queued notification can still fail to reach its
 * target later; the response doesn't report it.
 */
@JsonSerialize(
    using = FindingNotificationPreviewStatus.FindingNotificationPreviewStatusSerializer.class)
public class FindingNotificationPreviewStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("success", "default", "error"));

  public static final FindingNotificationPreviewStatus SUCCESS =
      new FindingNotificationPreviewStatus("success");
  public static final FindingNotificationPreviewStatus DEFAULT =
      new FindingNotificationPreviewStatus("default");
  public static final FindingNotificationPreviewStatus ERROR =
      new FindingNotificationPreviewStatus("error");

  FindingNotificationPreviewStatus(String value) {
    super(value, allowedValues);
  }

  public static class FindingNotificationPreviewStatusSerializer
      extends StdSerializer<FindingNotificationPreviewStatus> {
    public FindingNotificationPreviewStatusSerializer(Class<FindingNotificationPreviewStatus> t) {
      super(t);
    }

    public FindingNotificationPreviewStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        FindingNotificationPreviewStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static FindingNotificationPreviewStatus fromValue(String value) {
    return new FindingNotificationPreviewStatus(value);
  }
}
