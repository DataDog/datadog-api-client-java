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

/** The resource type for resume investigation requests. */
@JsonSerialize(
    using = ResumeInvestigationRequestType.ResumeInvestigationRequestTypeSerializer.class)
public class ResumeInvestigationRequestType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("resume_investigation_request"));

  public static final ResumeInvestigationRequestType RESUME_INVESTIGATION_REQUEST =
      new ResumeInvestigationRequestType("resume_investigation_request");

  ResumeInvestigationRequestType(String value) {
    super(value, allowedValues);
  }

  public static class ResumeInvestigationRequestTypeSerializer
      extends StdSerializer<ResumeInvestigationRequestType> {
    public ResumeInvestigationRequestTypeSerializer(Class<ResumeInvestigationRequestType> t) {
      super(t);
    }

    public ResumeInvestigationRequestTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ResumeInvestigationRequestType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ResumeInvestigationRequestType fromValue(String value) {
    return new ResumeInvestigationRequestType(value);
  }
}
