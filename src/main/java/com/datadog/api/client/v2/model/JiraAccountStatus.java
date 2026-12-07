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

/**
 * Status of the OAuth 2.0 connection for a Jira account. Only present for accounts connected with
 * OAuth 2.0.
 */
@JsonSerialize(using = JiraAccountStatus.JiraAccountStatusSerializer.class)
public class JiraAccountStatus extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("active", "error", "pending", "unspecified"));

  public static final JiraAccountStatus ACTIVE = new JiraAccountStatus("active");
  public static final JiraAccountStatus ERROR = new JiraAccountStatus("error");
  public static final JiraAccountStatus PENDING = new JiraAccountStatus("pending");
  public static final JiraAccountStatus UNSPECIFIED = new JiraAccountStatus("unspecified");

  JiraAccountStatus(String value) {
    super(value, allowedValues);
  }

  public static class JiraAccountStatusSerializer extends StdSerializer<JiraAccountStatus> {
    public JiraAccountStatusSerializer(Class<JiraAccountStatus> t) {
      super(t);
    }

    public JiraAccountStatusSerializer() {
      this(null);
    }

    @Override
    public void serialize(JiraAccountStatus value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static JiraAccountStatus fromValue(String value) {
    return new JiraAccountStatus(value);
  }
}
