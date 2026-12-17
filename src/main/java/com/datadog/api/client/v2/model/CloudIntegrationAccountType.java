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

/** The type of the cloud integration account resource. Always <code>account</code>. */
@JsonSerialize(using = CloudIntegrationAccountType.CloudIntegrationAccountTypeSerializer.class)
public class CloudIntegrationAccountType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("account"));

  public static final CloudIntegrationAccountType ACCOUNT =
      new CloudIntegrationAccountType("account");

  CloudIntegrationAccountType(String value) {
    super(value, allowedValues);
  }

  public static class CloudIntegrationAccountTypeSerializer
      extends StdSerializer<CloudIntegrationAccountType> {
    public CloudIntegrationAccountTypeSerializer(Class<CloudIntegrationAccountType> t) {
      super(t);
    }

    public CloudIntegrationAccountTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CloudIntegrationAccountType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CloudIntegrationAccountType fromValue(String value) {
    return new CloudIntegrationAccountType(value);
  }
}
