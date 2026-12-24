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

/** Bundle resource type returned by the catalog API. */
@JsonSerialize(
    using = ActionPlatformCatalogBundleType.ActionPlatformCatalogBundleTypeSerializer.class)
public class ActionPlatformCatalogBundleType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("action_bundle"));

  public static final ActionPlatformCatalogBundleType ACTION_BUNDLE =
      new ActionPlatformCatalogBundleType("action_bundle");

  ActionPlatformCatalogBundleType(String value) {
    super(value, allowedValues);
  }

  public static class ActionPlatformCatalogBundleTypeSerializer
      extends StdSerializer<ActionPlatformCatalogBundleType> {
    public ActionPlatformCatalogBundleTypeSerializer(Class<ActionPlatformCatalogBundleType> t) {
      super(t);
    }

    public ActionPlatformCatalogBundleTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ActionPlatformCatalogBundleType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ActionPlatformCatalogBundleType fromValue(String value) {
    return new ActionPlatformCatalogBundleType(value);
  }
}
