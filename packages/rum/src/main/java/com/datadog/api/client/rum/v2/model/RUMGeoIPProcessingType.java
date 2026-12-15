/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.rum.v2.model;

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

/** The resource type. The value must be <code>rum_geoip_processing</code>. */
@JsonSerialize(using = RUMGeoIPProcessingType.RUMGeoIPProcessingTypeSerializer.class)
public class RUMGeoIPProcessingType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("rum_geoip_processing"));

  public static final RUMGeoIPProcessingType RUM_GEOIP_PROCESSING =
      new RUMGeoIPProcessingType("rum_geoip_processing");

  RUMGeoIPProcessingType(String value) {
    super(value, allowedValues);
  }

  public static class RUMGeoIPProcessingTypeSerializer
      extends StdSerializer<RUMGeoIPProcessingType> {
    public RUMGeoIPProcessingTypeSerializer(Class<RUMGeoIPProcessingType> t) {
      super(t);
    }

    public RUMGeoIPProcessingTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        RUMGeoIPProcessingType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static RUMGeoIPProcessingType fromValue(String value) {
    return new RUMGeoIPProcessingType(value);
  }
}
