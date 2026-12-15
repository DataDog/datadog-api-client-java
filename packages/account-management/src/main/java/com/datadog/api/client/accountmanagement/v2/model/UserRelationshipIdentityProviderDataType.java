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

/** The resource type for identity providers. */
@JsonSerialize(
    using =
        UserRelationshipIdentityProviderDataType.UserRelationshipIdentityProviderDataTypeSerializer
            .class)
public class UserRelationshipIdentityProviderDataType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("identity_providers"));

  public static final UserRelationshipIdentityProviderDataType IDENTITY_PROVIDERS =
      new UserRelationshipIdentityProviderDataType("identity_providers");

  UserRelationshipIdentityProviderDataType(String value) {
    super(value, allowedValues);
  }

  public static class UserRelationshipIdentityProviderDataTypeSerializer
      extends StdSerializer<UserRelationshipIdentityProviderDataType> {
    public UserRelationshipIdentityProviderDataTypeSerializer(
        Class<UserRelationshipIdentityProviderDataType> t) {
      super(t);
    }

    public UserRelationshipIdentityProviderDataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        UserRelationshipIdentityProviderDataType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static UserRelationshipIdentityProviderDataType fromValue(String value) {
    return new UserRelationshipIdentityProviderDataType(value);
  }
}
