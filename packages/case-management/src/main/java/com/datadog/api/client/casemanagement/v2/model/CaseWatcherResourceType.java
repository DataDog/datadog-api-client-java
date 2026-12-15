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

/** JSON:API resource type for work item watchers. */
@JsonSerialize(using = CaseWatcherResourceType.CaseWatcherResourceTypeSerializer.class)
public class CaseWatcherResourceType extends ModelEnum<String> {

  private static final Set<String> allowedValues = new HashSet<String>(Arrays.asList("watcher"));

  public static final CaseWatcherResourceType WATCHER = new CaseWatcherResourceType("watcher");

  CaseWatcherResourceType(String value) {
    super(value, allowedValues);
  }

  public static class CaseWatcherResourceTypeSerializer
      extends StdSerializer<CaseWatcherResourceType> {
    public CaseWatcherResourceTypeSerializer(Class<CaseWatcherResourceType> t) {
      super(t);
    }

    public CaseWatcherResourceTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CaseWatcherResourceType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CaseWatcherResourceType fromValue(String value) {
    return new CaseWatcherResourceType(value);
  }
}
