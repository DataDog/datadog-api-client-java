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
 * The lifecycle category of the status. Incidents in a <code>live</code> status are ongoing;
 * incidents in a <code>resolved</code> or <code>completed</code> status are no longer ongoing.
 */
@JsonSerialize(using = IncidentStatusCategory.IncidentStatusCategorySerializer.class)
public class IncidentStatusCategory extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("live", "resolved", "completed"));

  public static final IncidentStatusCategory LIVE = new IncidentStatusCategory("live");
  public static final IncidentStatusCategory RESOLVED = new IncidentStatusCategory("resolved");
  public static final IncidentStatusCategory COMPLETED = new IncidentStatusCategory("completed");

  IncidentStatusCategory(String value) {
    super(value, allowedValues);
  }

  public static class IncidentStatusCategorySerializer
      extends StdSerializer<IncidentStatusCategory> {
    public IncidentStatusCategorySerializer(Class<IncidentStatusCategory> t) {
      super(t);
    }

    public IncidentStatusCategorySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        IncidentStatusCategory value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static IncidentStatusCategory fromValue(String value) {
    return new IncidentStatusCategory(value);
  }
}
