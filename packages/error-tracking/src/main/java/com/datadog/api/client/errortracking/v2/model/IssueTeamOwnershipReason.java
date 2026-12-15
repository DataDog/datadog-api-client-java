/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.errortracking.v2.model;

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
 * Why the team owns the issue: <code>manual</code> when a user added it, <code>codeowners</code>
 * from the repository's CODEOWNERS file, or <code>attribute</code> from the <code>team</code>
 * attribute of the issue's errors.
 */
@JsonSerialize(using = IssueTeamOwnershipReason.IssueTeamOwnershipReasonSerializer.class)
public class IssueTeamOwnershipReason extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("manual", "codeowners", "attribute"));

  public static final IssueTeamOwnershipReason MANUAL = new IssueTeamOwnershipReason("manual");
  public static final IssueTeamOwnershipReason CODEOWNERS =
      new IssueTeamOwnershipReason("codeowners");
  public static final IssueTeamOwnershipReason ATTRIBUTE =
      new IssueTeamOwnershipReason("attribute");

  IssueTeamOwnershipReason(String value) {
    super(value, allowedValues);
  }

  public static class IssueTeamOwnershipReasonSerializer
      extends StdSerializer<IssueTeamOwnershipReason> {
    public IssueTeamOwnershipReasonSerializer(Class<IssueTeamOwnershipReason> t) {
      super(t);
    }

    public IssueTeamOwnershipReasonSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IssueTeamOwnershipReason value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IssueTeamOwnershipReason fromValue(String value) {
    return new IssueTeamOwnershipReason(value);
  }
}
