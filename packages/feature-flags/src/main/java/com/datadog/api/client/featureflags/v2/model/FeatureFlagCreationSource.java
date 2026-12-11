/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.featureflags.v2.model;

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
 * Caller-reported source of a feature flag change: <code>UI</code> for the Datadog app, <code>MCP
 * </code> for a Model Context Protocol (MCP) client, or <code>TF</code> for Terraform.
 */
@JsonSerialize(using = FeatureFlagCreationSource.FeatureFlagCreationSourceSerializer.class)
public class FeatureFlagCreationSource extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("UI", "MCP", "TF"));

  public static final FeatureFlagCreationSource UI = new FeatureFlagCreationSource("UI");
  public static final FeatureFlagCreationSource MCP = new FeatureFlagCreationSource("MCP");
  public static final FeatureFlagCreationSource TF = new FeatureFlagCreationSource("TF");

  FeatureFlagCreationSource(String value) {
    super(value, allowedValues);
  }

  public static class FeatureFlagCreationSourceSerializer
      extends StdSerializer<FeatureFlagCreationSource> {
    public FeatureFlagCreationSourceSerializer(Class<FeatureFlagCreationSource> t) {
      super(t);
    }

    public FeatureFlagCreationSourceSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        FeatureFlagCreationSource value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static FeatureFlagCreationSource fromValue(String value) {
    return new FeatureFlagCreationSource(value);
  }
}
