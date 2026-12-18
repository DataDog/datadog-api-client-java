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

/** Type of the object. */
@JsonSerialize(using = IssueImpactedUsersType.IssueImpactedUsersTypeSerializer.class)
public class IssueImpactedUsersType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("error_tracking_issue_impacted_users"));

  public static final IssueImpactedUsersType ERROR_TRACKING_ISSUE_IMPACTED_USERS =
      new IssueImpactedUsersType("error_tracking_issue_impacted_users");

  IssueImpactedUsersType(String value) {
    super(value, allowedValues);
  }

  public static class IssueImpactedUsersTypeSerializer
      extends StdSerializer<IssueImpactedUsersType> {
    public IssueImpactedUsersTypeSerializer(Class<IssueImpactedUsersType> t) {
      super(t);
    }

    public IssueImpactedUsersTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IssueImpactedUsersType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IssueImpactedUsersType fromValue(String value) {
    return new IssueImpactedUsersType(value);
  }
}
