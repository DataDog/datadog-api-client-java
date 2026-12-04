/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.cloudcostmanagement.v2.model;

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

/** Type of the Cloud Cost Management tag key metadata resource. */
@JsonSerialize(using = CostTagKeyMetadataType.CostTagKeyMetadataTypeSerializer.class)
public class CostTagKeyMetadataType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("cost_tag_key_metadata"));

  public static final CostTagKeyMetadataType COST_TAG_KEY_METADATA =
      new CostTagKeyMetadataType("cost_tag_key_metadata");

  CostTagKeyMetadataType(String value) {
    super(value, allowedValues);
  }

  public static class CostTagKeyMetadataTypeSerializer
      extends StdSerializer<CostTagKeyMetadataType> {
    public CostTagKeyMetadataTypeSerializer(Class<CostTagKeyMetadataType> t) {
      super(t);
    }

    public CostTagKeyMetadataTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CostTagKeyMetadataType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static CostTagKeyMetadataType fromValue(String value) {
    return new CostTagKeyMetadataType(value);
  }
}
