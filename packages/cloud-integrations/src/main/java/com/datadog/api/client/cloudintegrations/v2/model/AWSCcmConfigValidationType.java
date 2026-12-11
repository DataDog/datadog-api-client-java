/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.cloudintegrations.v2.model;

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

/** AWS CCM config validation resource type. */
@JsonSerialize(using = AWSCcmConfigValidationType.AWSCcmConfigValidationTypeSerializer.class)
public class AWSCcmConfigValidationType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("ccm_config_validation"));

  public static final AWSCcmConfigValidationType CCM_CONFIG_VALIDATION =
      new AWSCcmConfigValidationType("ccm_config_validation");

  AWSCcmConfigValidationType(String value) {
    super(value, allowedValues);
  }

  public static class AWSCcmConfigValidationTypeSerializer
      extends StdSerializer<AWSCcmConfigValidationType> {
    public AWSCcmConfigValidationTypeSerializer(Class<AWSCcmConfigValidationType> t) {
      super(t);
    }

    public AWSCcmConfigValidationTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        AWSCcmConfigValidationType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static AWSCcmConfigValidationType fromValue(String value) {
    return new AWSCcmConfigValidationType(value);
  }
}
