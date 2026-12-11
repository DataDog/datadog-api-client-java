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

/** Calendar unit used to bucket cohorts. */
@JsonSerialize(
    using =
        ProductAnalyticsCalendarIntervalType.ProductAnalyticsCalendarIntervalTypeSerializer.class)
public class ProductAnalyticsCalendarIntervalType extends ModelEnum<String> {

  private static final Set<String> allowedValues =
      new HashSet<String>(
          Arrays.asList("minute", "hour", "day", "week", "month", "quarter", "year"));

  public static final ProductAnalyticsCalendarIntervalType MINUTE =
      new ProductAnalyticsCalendarIntervalType("minute");
  public static final ProductAnalyticsCalendarIntervalType HOUR =
      new ProductAnalyticsCalendarIntervalType("hour");
  public static final ProductAnalyticsCalendarIntervalType DAY =
      new ProductAnalyticsCalendarIntervalType("day");
  public static final ProductAnalyticsCalendarIntervalType WEEK =
      new ProductAnalyticsCalendarIntervalType("week");
  public static final ProductAnalyticsCalendarIntervalType MONTH =
      new ProductAnalyticsCalendarIntervalType("month");
  public static final ProductAnalyticsCalendarIntervalType QUARTER =
      new ProductAnalyticsCalendarIntervalType("quarter");
  public static final ProductAnalyticsCalendarIntervalType YEAR =
      new ProductAnalyticsCalendarIntervalType("year");

  ProductAnalyticsCalendarIntervalType(String value) {
    super(value, allowedValues);
  }

  public static class ProductAnalyticsCalendarIntervalTypeSerializer
      extends StdSerializer<ProductAnalyticsCalendarIntervalType> {
    public ProductAnalyticsCalendarIntervalTypeSerializer(
        Class<ProductAnalyticsCalendarIntervalType> t) {
      super(t);
    }

    public ProductAnalyticsCalendarIntervalTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ProductAnalyticsCalendarIntervalType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.value);
    }
  }

  @JsonCreator
  public static ProductAnalyticsCalendarIntervalType fromValue(String value) {
    return new ProductAnalyticsCalendarIntervalType(value);
  }
}
