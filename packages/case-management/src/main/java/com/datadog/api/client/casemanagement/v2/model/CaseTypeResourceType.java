/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.casemanagement.v2.model;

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

/** JSON:API resource type for work item types. */
@JsonSerialize(using = CaseTypeResourceType.CaseTypeResourceTypeSerializer.class)
public class CaseTypeResourceType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("case_type"));

  public static final CaseTypeResourceType CASE_TYPE = new CaseTypeResourceType("case_type");

  CaseTypeResourceType(String value) {
    super(value, allowedValues);
  }

  public static class CaseTypeResourceTypeSerializer extends StdSerializer<CaseTypeResourceType> {
    public CaseTypeResourceTypeSerializer(Class<CaseTypeResourceType> t) {
      super(t);
    }

    public CaseTypeResourceTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CaseTypeResourceType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CaseTypeResourceType fromValue(String value) {
    return new CaseTypeResourceType(value);
  }
}
