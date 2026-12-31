/*
 * Unless explicitly stated otherwise all files in this repository are licensed under the Apache-2.0 License.
 * This product includes software developed at Datadog (https://www.datadoghq.com/).
 * Copyright 2019-Present Datadog, Inc.
 */

package com.datadog.api.client.v1_20270101.model;

import com.datadog.api.client.AbstractOpenApiSchema;
import com.datadog.api.client.JSON;
import com.datadog.api.client.UnparsedObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import jakarta.ws.rs.core.GenericType;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

@jakarta.annotation.Generated(
    value = "https://github.com/DataDog/datadog-api-client-java/blob/master/.generator")
@JsonDeserialize(using = ScatterPlotLegendType.ScatterPlotLegendTypeDeserializer.class)
@JsonSerialize(using = ScatterPlotLegendType.ScatterPlotLegendTypeSerializer.class)
public class ScatterPlotLegendType extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(ScatterPlotLegendType.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class ScatterPlotLegendTypeSerializer extends StdSerializer<ScatterPlotLegendType> {
    public ScatterPlotLegendTypeSerializer(Class<ScatterPlotLegendType> t) {
      super(t);
    }

    public ScatterPlotLegendTypeSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ScatterPlotLegendType value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class ScatterPlotLegendTypeDeserializer
      extends StdDeserializer<ScatterPlotLegendType> {
    public ScatterPlotLegendTypeDeserializer() {
      this(ScatterPlotLegendType.class);
    }

    public ScatterPlotLegendTypeDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public ScatterPlotLegendType deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize ScatterPlotLegendTypeAutomatic
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ScatterPlotLegendTypeAutomatic.class.equals(Integer.class)
            || ScatterPlotLegendTypeAutomatic.class.equals(Long.class)
            || ScatterPlotLegendTypeAutomatic.class.equals(Float.class)
            || ScatterPlotLegendTypeAutomatic.class.equals(Double.class)
            || ScatterPlotLegendTypeAutomatic.class.equals(Boolean.class)
            || ScatterPlotLegendTypeAutomatic.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ScatterPlotLegendTypeAutomatic.class.equals(Integer.class)
                        || ScatterPlotLegendTypeAutomatic.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ScatterPlotLegendTypeAutomatic.class.equals(Float.class)
                        || ScatterPlotLegendTypeAutomatic.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ScatterPlotLegendTypeAutomatic.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ScatterPlotLegendTypeAutomatic.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ScatterPlotLegendTypeAutomatic.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ScatterPlotLegendTypeAutomatic) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ScatterPlotLegendTypeAutomatic'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'ScatterPlotLegendTypeAutomatic'", e);
      }

      // deserialize SunburstKnownLegendNone
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (SunburstKnownLegendNone.class.equals(Integer.class)
            || SunburstKnownLegendNone.class.equals(Long.class)
            || SunburstKnownLegendNone.class.equals(Float.class)
            || SunburstKnownLegendNone.class.equals(Double.class)
            || SunburstKnownLegendNone.class.equals(Boolean.class)
            || SunburstKnownLegendNone.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((SunburstKnownLegendNone.class.equals(Integer.class)
                        || SunburstKnownLegendNone.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((SunburstKnownLegendNone.class.equals(Float.class)
                        || SunburstKnownLegendNone.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (SunburstKnownLegendNone.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (SunburstKnownLegendNone.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(SunburstKnownLegendNone.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((SunburstKnownLegendNone) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'SunburstKnownLegendNone'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'SunburstKnownLegendNone'", e);
      }

      ScatterPlotLegendType ret = new ScatterPlotLegendType();
      if (match == 1) {
        ret.setActualInstance(deserialized);
      } else {
        Map<String, Object> res =
            new ObjectMapper()
                .readValue(
                    tree.traverse(jp.getCodec()).readValueAsTree().toString(),
                    new TypeReference<Map<String, Object>>() {});
        ret.setActualInstance(new UnparsedObject(res));
      }
      return ret;
    }

    /** Handle deserialization of the 'null' value. */
    @Override
    public ScatterPlotLegendType getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "ScatterPlotLegendType cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public ScatterPlotLegendType() {
    super("oneOf", Boolean.FALSE);
  }

  public ScatterPlotLegendType(ScatterPlotLegendTypeAutomatic o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ScatterPlotLegendType(SunburstKnownLegendNone o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "ScatterPlotLegendTypeAutomatic", new GenericType<ScatterPlotLegendTypeAutomatic>() {});
    schemas.put("SunburstKnownLegendNone", new GenericType<SunburstKnownLegendNone>() {});
    JSON.registerDescendants(ScatterPlotLegendType.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return ScatterPlotLegendType.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: ScatterPlotLegendTypeAutomatic, SunburstKnownLegendNone
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        ScatterPlotLegendTypeAutomatic.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(SunburstKnownLegendNone.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be ScatterPlotLegendTypeAutomatic, SunburstKnownLegendNone");
  }

  /**
   * Get the actual instance, which can be the following: ScatterPlotLegendTypeAutomatic,
   * SunburstKnownLegendNone
   *
   * @return The actual instance (ScatterPlotLegendTypeAutomatic, SunburstKnownLegendNone)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `ScatterPlotLegendTypeAutomatic`. If the actual instance is not
   * `ScatterPlotLegendTypeAutomatic`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ScatterPlotLegendTypeAutomatic`
   * @throws ClassCastException if the instance is not `ScatterPlotLegendTypeAutomatic`
   */
  public ScatterPlotLegendTypeAutomatic getScatterPlotLegendTypeAutomatic()
      throws ClassCastException {
    return (ScatterPlotLegendTypeAutomatic) super.getActualInstance();
  }

  /**
   * Get the actual instance of `SunburstKnownLegendNone`. If the actual instance is not
   * `SunburstKnownLegendNone`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `SunburstKnownLegendNone`
   * @throws ClassCastException if the instance is not `SunburstKnownLegendNone`
   */
  public SunburstKnownLegendNone getSunburstKnownLegendNone() throws ClassCastException {
    return (SunburstKnownLegendNone) super.getActualInstance();
  }
}
