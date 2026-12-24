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
@JsonDeserialize(using = WidgetDisplayStyleDisplay.WidgetDisplayStyleDisplayDeserializer.class)
@JsonSerialize(using = WidgetDisplayStyleDisplay.WidgetDisplayStyleDisplaySerializer.class)
public class WidgetDisplayStyleDisplay extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(WidgetDisplayStyleDisplay.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class WidgetDisplayStyleDisplaySerializer
      extends StdSerializer<WidgetDisplayStyleDisplay> {
    public WidgetDisplayStyleDisplaySerializer(Class<WidgetDisplayStyleDisplay> t) {
      super(t);
    }

    public WidgetDisplayStyleDisplaySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        WidgetDisplayStyleDisplay value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class WidgetDisplayStyleDisplayDeserializer
      extends StdDeserializer<WidgetDisplayStyleDisplay> {
    public WidgetDisplayStyleDisplayDeserializer() {
      this(WidgetDisplayStyleDisplay.class);
    }

    public WidgetDisplayStyleDisplayDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public WidgetDisplayStyleDisplay deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize WidgetDisplayStyleDisplayStacked
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (WidgetDisplayStyleDisplayStacked.class.equals(Integer.class)
            || WidgetDisplayStyleDisplayStacked.class.equals(Long.class)
            || WidgetDisplayStyleDisplayStacked.class.equals(Float.class)
            || WidgetDisplayStyleDisplayStacked.class.equals(Double.class)
            || WidgetDisplayStyleDisplayStacked.class.equals(Boolean.class)
            || WidgetDisplayStyleDisplayStacked.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((WidgetDisplayStyleDisplayStacked.class.equals(Integer.class)
                        || WidgetDisplayStyleDisplayStacked.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((WidgetDisplayStyleDisplayStacked.class.equals(Float.class)
                        || WidgetDisplayStyleDisplayStacked.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (WidgetDisplayStyleDisplayStacked.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (WidgetDisplayStyleDisplayStacked.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(WidgetDisplayStyleDisplayStacked.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((WidgetDisplayStyleDisplayStacked) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'WidgetDisplayStyleDisplayStacked'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'WidgetDisplayStyleDisplayStacked'", e);
      }

      // deserialize WidgetDisplayStyleDisplayFlat
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (WidgetDisplayStyleDisplayFlat.class.equals(Integer.class)
            || WidgetDisplayStyleDisplayFlat.class.equals(Long.class)
            || WidgetDisplayStyleDisplayFlat.class.equals(Float.class)
            || WidgetDisplayStyleDisplayFlat.class.equals(Double.class)
            || WidgetDisplayStyleDisplayFlat.class.equals(Boolean.class)
            || WidgetDisplayStyleDisplayFlat.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((WidgetDisplayStyleDisplayFlat.class.equals(Integer.class)
                        || WidgetDisplayStyleDisplayFlat.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((WidgetDisplayStyleDisplayFlat.class.equals(Float.class)
                        || WidgetDisplayStyleDisplayFlat.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (WidgetDisplayStyleDisplayFlat.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (WidgetDisplayStyleDisplayFlat.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(WidgetDisplayStyleDisplayFlat.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((WidgetDisplayStyleDisplayFlat) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'WidgetDisplayStyleDisplayFlat'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'WidgetDisplayStyleDisplayFlat'", e);
      }

      WidgetDisplayStyleDisplay ret = new WidgetDisplayStyleDisplay();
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
    public WidgetDisplayStyleDisplay getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "WidgetDisplayStyleDisplay cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public WidgetDisplayStyleDisplay() {
    super("oneOf", Boolean.FALSE);
  }

  public WidgetDisplayStyleDisplay(WidgetDisplayStyleDisplayStacked o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public WidgetDisplayStyleDisplay(WidgetDisplayStyleDisplayFlat o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "WidgetDisplayStyleDisplayStacked", new GenericType<WidgetDisplayStyleDisplayStacked>() {});
    schemas.put(
        "WidgetDisplayStyleDisplayFlat", new GenericType<WidgetDisplayStyleDisplayFlat>() {});
    JSON.registerDescendants(WidgetDisplayStyleDisplay.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return WidgetDisplayStyleDisplay.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: WidgetDisplayStyleDisplayStacked,
   * WidgetDisplayStyleDisplayFlat
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        WidgetDisplayStyleDisplayStacked.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(WidgetDisplayStyleDisplayFlat.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be WidgetDisplayStyleDisplayStacked,"
            + " WidgetDisplayStyleDisplayFlat");
  }

  /**
   * Get the actual instance, which can be the following: WidgetDisplayStyleDisplayStacked,
   * WidgetDisplayStyleDisplayFlat
   *
   * @return The actual instance (WidgetDisplayStyleDisplayStacked, WidgetDisplayStyleDisplayFlat)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `WidgetDisplayStyleDisplayStacked`. If the actual instance is not
   * `WidgetDisplayStyleDisplayStacked`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `WidgetDisplayStyleDisplayStacked`
   * @throws ClassCastException if the instance is not `WidgetDisplayStyleDisplayStacked`
   */
  public WidgetDisplayStyleDisplayStacked getWidgetDisplayStyleDisplayStacked()
      throws ClassCastException {
    return (WidgetDisplayStyleDisplayStacked) super.getActualInstance();
  }

  /**
   * Get the actual instance of `WidgetDisplayStyleDisplayFlat`. If the actual instance is not
   * `WidgetDisplayStyleDisplayFlat`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `WidgetDisplayStyleDisplayFlat`
   * @throws ClassCastException if the instance is not `WidgetDisplayStyleDisplayFlat`
   */
  public WidgetDisplayStyleDisplayFlat getWidgetDisplayStyleDisplayFlat()
      throws ClassCastException {
    return (WidgetDisplayStyleDisplayFlat) super.getActualInstance();
  }
}
