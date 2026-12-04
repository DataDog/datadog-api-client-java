/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.accountmanagement.v2.model;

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

/** Resource type for a Custom OIDC intake mapping. */
@JsonSerialize(
    using = OIDCCloudAuthIntakeMappingType.OIDCCloudAuthIntakeMappingTypeSerializer.class)
public class OIDCCloudAuthIntakeMappingType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("custom_oidc_intake_mapping"));

  public static final OIDCCloudAuthIntakeMappingType CUSTOM_OIDC_INTAKE_MAPPING =
      new OIDCCloudAuthIntakeMappingType("custom_oidc_intake_mapping");

  OIDCCloudAuthIntakeMappingType(String value) {
    super(value, allowedValues);
  }

  public static class OIDCCloudAuthIntakeMappingTypeSerializer
      extends StdSerializer<OIDCCloudAuthIntakeMappingType> {
    public OIDCCloudAuthIntakeMappingTypeSerializer(Class<OIDCCloudAuthIntakeMappingType> t) {
      super(t);
    }

    public OIDCCloudAuthIntakeMappingTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        OIDCCloudAuthIntakeMappingType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static OIDCCloudAuthIntakeMappingType fromValue(String value) {
    return new OIDCCloudAuthIntakeMappingType(value);
  }
}
