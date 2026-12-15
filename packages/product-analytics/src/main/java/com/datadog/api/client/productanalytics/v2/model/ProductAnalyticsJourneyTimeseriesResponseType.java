/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.productanalytics.v2.model;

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

/** The resource type identifier for a journey timeseries response. */
@JsonSerialize(
    using =
        ProductAnalyticsJourneyTimeseriesResponseType
            .ProductAnalyticsJourneyTimeseriesResponseTypeSerializer.class)
public class ProductAnalyticsJourneyTimeseriesResponseType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(Arrays.asList("journey_timeseries_response"));

  public static final ProductAnalyticsJourneyTimeseriesResponseType JOURNEY_TIMESERIES_RESPONSE =
      new ProductAnalyticsJourneyTimeseriesResponseType("journey_timeseries_response");

  ProductAnalyticsJourneyTimeseriesResponseType(String value) {
    super(value, allowedValues);
  }

  public static class ProductAnalyticsJourneyTimeseriesResponseTypeSerializer
      extends StdSerializer<ProductAnalyticsJourneyTimeseriesResponseType> {
    public ProductAnalyticsJourneyTimeseriesResponseTypeSerializer(
        Class<ProductAnalyticsJourneyTimeseriesResponseType> t) {
      super(t);
    }

    public ProductAnalyticsJourneyTimeseriesResponseTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ProductAnalyticsJourneyTimeseriesResponseType value,
        JsonGenerator jgen,
        SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ProductAnalyticsJourneyTimeseriesResponseType fromValue(String value) {
    return new ProductAnalyticsJourneyTimeseriesResponseType(value);
  }
}
