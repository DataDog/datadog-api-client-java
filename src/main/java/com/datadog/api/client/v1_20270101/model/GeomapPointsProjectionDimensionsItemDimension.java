/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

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

/** Geomap Points Projection Dimensions Item Dimension. */
@JsonSerialize(
    using =
        GeomapPointsProjectionDimensionsItemDimension
            .GeomapPointsProjectionDimensionsItemDimensionSerializer.class)
public class GeomapPointsProjectionDimensionsItemDimension extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("color", "latitude", "longitude"));

  public static final GeomapPointsProjectionDimensionsItemDimension COLOR =
      new GeomapPointsProjectionDimensionsItemDimension("color");
  public static final GeomapPointsProjectionDimensionsItemDimension LATITUDE =
      new GeomapPointsProjectionDimensionsItemDimension("latitude");
  public static final GeomapPointsProjectionDimensionsItemDimension LONGITUDE =
      new GeomapPointsProjectionDimensionsItemDimension("longitude");

  GeomapPointsProjectionDimensionsItemDimension(String value) {
    super(value, allowedValues);
  }

  public static class GeomapPointsProjectionDimensionsItemDimensionSerializer
      extends StdSerializer<GeomapPointsProjectionDimensionsItemDimension> {
    public GeomapPointsProjectionDimensionsItemDimensionSerializer(
        Class<GeomapPointsProjectionDimensionsItemDimension> t) {
      super(t);
    }

    public GeomapPointsProjectionDimensionsItemDimensionSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GeomapPointsProjectionDimensionsItemDimension value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static GeomapPointsProjectionDimensionsItemDimension fromValue(String value) {
    return new GeomapPointsProjectionDimensionsItemDimension(value);
  }
}
