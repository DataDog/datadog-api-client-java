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
@JsonDeserialize(using = SunburstKnownLegend.SunburstKnownLegendDeserializer.class)
@JsonSerialize(using = SunburstKnownLegend.SunburstKnownLegendSerializer.class)
public class SunburstKnownLegend extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(SunburstKnownLegend.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class SunburstKnownLegendSerializer extends StdSerializer<SunburstKnownLegend> {
    public SunburstKnownLegendSerializer(Class<SunburstKnownLegend> t) {
      super(t);
    }

    public SunburstKnownLegendSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        SunburstKnownLegend value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class SunburstKnownLegendDeserializer extends StdDeserializer<SunburstKnownLegend> {
    public SunburstKnownLegendDeserializer() {
      this(SunburstKnownLegend.class);
    }

    public SunburstKnownLegendDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public SunburstKnownLegend deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize SunburstKnownLegendTable
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (SunburstKnownLegendTable.class.equals(Integer.class)
            || SunburstKnownLegendTable.class.equals(Long.class)
            || SunburstKnownLegendTable.class.equals(Float.class)
            || SunburstKnownLegendTable.class.equals(Double.class)
            || SunburstKnownLegendTable.class.equals(Boolean.class)
            || SunburstKnownLegendTable.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((SunburstKnownLegendTable.class.equals(Integer.class)
                        || SunburstKnownLegendTable.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((SunburstKnownLegendTable.class.equals(Float.class)
                        || SunburstKnownLegendTable.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (SunburstKnownLegendTable.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (SunburstKnownLegendTable.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(SunburstKnownLegendTable.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((SunburstKnownLegendTable) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'SunburstKnownLegendTable'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'SunburstKnownLegendTable'", e);
      }

      // deserialize SunburstKnownLegendInline
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (SunburstKnownLegendInline.class.equals(Integer.class)
            || SunburstKnownLegendInline.class.equals(Long.class)
            || SunburstKnownLegendInline.class.equals(Float.class)
            || SunburstKnownLegendInline.class.equals(Double.class)
            || SunburstKnownLegendInline.class.equals(Boolean.class)
            || SunburstKnownLegendInline.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((SunburstKnownLegendInline.class.equals(Integer.class)
                        || SunburstKnownLegendInline.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((SunburstKnownLegendInline.class.equals(Float.class)
                        || SunburstKnownLegendInline.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (SunburstKnownLegendInline.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (SunburstKnownLegendInline.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(SunburstKnownLegendInline.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((SunburstKnownLegendInline) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'SunburstKnownLegendInline'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'SunburstKnownLegendInline'", e);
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

      SunburstKnownLegend ret = new SunburstKnownLegend();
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
    public SunburstKnownLegend getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "SunburstKnownLegend cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public SunburstKnownLegend() {
    super("oneOf", Boolean.FALSE);
  }

  public SunburstKnownLegend(SunburstKnownLegendTable o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public SunburstKnownLegend(SunburstKnownLegendInline o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public SunburstKnownLegend(SunburstKnownLegendNone o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("SunburstKnownLegendTable", new GenericType<SunburstKnownLegendTable>() {});
    schemas.put("SunburstKnownLegendInline", new GenericType<SunburstKnownLegendInline>() {});
    schemas.put("SunburstKnownLegendNone", new GenericType<SunburstKnownLegendNone>() {});
    JSON.registerDescendants(SunburstKnownLegend.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return SunburstKnownLegend.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: SunburstKnownLegendTable, SunburstKnownLegendInline,
   * SunburstKnownLegendNone
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(SunburstKnownLegendTable.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(SunburstKnownLegendInline.class, instance, new HashSet<Class<?>>())) {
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
        "Invalid instance type. Must be SunburstKnownLegendTable, SunburstKnownLegendInline,"
            + " SunburstKnownLegendNone");
  }

  /**
   * Get the actual instance, which can be the following: SunburstKnownLegendTable,
   * SunburstKnownLegendInline, SunburstKnownLegendNone
   *
   * @return The actual instance (SunburstKnownLegendTable, SunburstKnownLegendInline,
   *     SunburstKnownLegendNone)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `SunburstKnownLegendTable`. If the actual instance is not
   * `SunburstKnownLegendTable`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `SunburstKnownLegendTable`
   * @throws ClassCastException if the instance is not `SunburstKnownLegendTable`
   */
  public SunburstKnownLegendTable getSunburstKnownLegendTable() throws ClassCastException {
    return (SunburstKnownLegendTable) super.getActualInstance();
  }

  /**
   * Get the actual instance of `SunburstKnownLegendInline`. If the actual instance is not
   * `SunburstKnownLegendInline`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `SunburstKnownLegendInline`
   * @throws ClassCastException if the instance is not `SunburstKnownLegendInline`
   */
  public SunburstKnownLegendInline getSunburstKnownLegendInline() throws ClassCastException {
    return (SunburstKnownLegendInline) super.getActualInstance();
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
