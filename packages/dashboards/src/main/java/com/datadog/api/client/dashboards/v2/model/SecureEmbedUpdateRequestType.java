/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.dashboards.v2.model;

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

/** Resource type for secure embed update requests. */
@JsonSerialize(using = SecureEmbedUpdateRequestType.SecureEmbedUpdateRequestTypeSerializer.class)
public class SecureEmbedUpdateRequestType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("secure_embed_update_request"));

  public static final SecureEmbedUpdateRequestType SECURE_EMBED_UPDATE_REQUEST =
      new SecureEmbedUpdateRequestType("secure_embed_update_request");

  SecureEmbedUpdateRequestType(String value) {
    super(value, allowedValues);
  }

  public static class SecureEmbedUpdateRequestTypeSerializer
      extends StdSerializer<SecureEmbedUpdateRequestType> {
    public SecureEmbedUpdateRequestTypeSerializer(Class<SecureEmbedUpdateRequestType> t) {
      super(t);
    }

    public SecureEmbedUpdateRequestTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SecureEmbedUpdateRequestType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static SecureEmbedUpdateRequestType fromValue(String value) {
    return new SecureEmbedUpdateRequestType(value);
  }
}
