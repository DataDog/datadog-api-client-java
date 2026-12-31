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
@JsonDeserialize(using = WidgetTime.WidgetTimeDeserializer.class)
@JsonSerialize(using = WidgetTime.WidgetTimeSerializer.class)
public class WidgetTime extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(WidgetTime.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class WidgetTimeSerializer extends StdSerializer<WidgetTime> {
    public WidgetTimeSerializer(Class<WidgetTime> t) {
      super(t);
    }

    public WidgetTimeSerializer() {
      this(null);
    }

    @Override
    public void serialize(WidgetTime value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class WidgetTimeDeserializer extends StdDeserializer<WidgetTime> {
    public WidgetTimeDeserializer() {
      this(WidgetTime.class);
    }

    public WidgetTimeDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public WidgetTime deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize WidgetTimeFixed
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (WidgetTimeFixed.class.equals(Integer.class)
            || WidgetTimeFixed.class.equals(Long.class)
            || WidgetTimeFixed.class.equals(Float.class)
            || WidgetTimeFixed.class.equals(Double.class)
            || WidgetTimeFixed.class.equals(Boolean.class)
            || WidgetTimeFixed.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((WidgetTimeFixed.class.equals(Integer.class)
                        || WidgetTimeFixed.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((WidgetTimeFixed.class.equals(Float.class)
                        || WidgetTimeFixed.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (WidgetTimeFixed.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (WidgetTimeFixed.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(WidgetTimeFixed.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((WidgetTimeFixed) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'WidgetTimeFixed'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'WidgetTimeFixed'", e);
      }

      // deserialize WidgetTimeLive
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (WidgetTimeLive.class.equals(Integer.class)
            || WidgetTimeLive.class.equals(Long.class)
            || WidgetTimeLive.class.equals(Float.class)
            || WidgetTimeLive.class.equals(Double.class)
            || WidgetTimeLive.class.equals(Boolean.class)
            || WidgetTimeLive.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((WidgetTimeLive.class.equals(Integer.class)
                        || WidgetTimeLive.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((WidgetTimeLive.class.equals(Float.class)
                        || WidgetTimeLive.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (WidgetTimeLive.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (WidgetTimeLive.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(WidgetTimeLive.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((WidgetTimeLive) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'WidgetTimeLive'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'WidgetTimeLive'", e);
      }

      // deserialize WidgetTimeVariant3
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (WidgetTimeVariant3.class.equals(Integer.class)
            || WidgetTimeVariant3.class.equals(Long.class)
            || WidgetTimeVariant3.class.equals(Float.class)
            || WidgetTimeVariant3.class.equals(Double.class)
            || WidgetTimeVariant3.class.equals(Boolean.class)
            || WidgetTimeVariant3.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((WidgetTimeVariant3.class.equals(Integer.class)
                        || WidgetTimeVariant3.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((WidgetTimeVariant3.class.equals(Float.class)
                        || WidgetTimeVariant3.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (WidgetTimeVariant3.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (WidgetTimeVariant3.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(WidgetTimeVariant3.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((WidgetTimeVariant3) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'WidgetTimeVariant3'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'WidgetTimeVariant3'", e);
      }

      // deserialize WidgetTimeLiveSpan
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (WidgetTimeLiveSpan.class.equals(Integer.class)
            || WidgetTimeLiveSpan.class.equals(Long.class)
            || WidgetTimeLiveSpan.class.equals(Float.class)
            || WidgetTimeLiveSpan.class.equals(Double.class)
            || WidgetTimeLiveSpan.class.equals(Boolean.class)
            || WidgetTimeLiveSpan.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((WidgetTimeLiveSpan.class.equals(Integer.class)
                        || WidgetTimeLiveSpan.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((WidgetTimeLiveSpan.class.equals(Float.class)
                        || WidgetTimeLiveSpan.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (WidgetTimeLiveSpan.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (WidgetTimeLiveSpan.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(WidgetTimeLiveSpan.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((WidgetTimeLiveSpan) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'WidgetTimeLiveSpan'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'WidgetTimeLiveSpan'", e);
      }

      // deserialize WidgetTimeVariant5
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (WidgetTimeVariant5.class.equals(Integer.class)
            || WidgetTimeVariant5.class.equals(Long.class)
            || WidgetTimeVariant5.class.equals(Float.class)
            || WidgetTimeVariant5.class.equals(Double.class)
            || WidgetTimeVariant5.class.equals(Boolean.class)
            || WidgetTimeVariant5.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((WidgetTimeVariant5.class.equals(Integer.class)
                        || WidgetTimeVariant5.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((WidgetTimeVariant5.class.equals(Float.class)
                        || WidgetTimeVariant5.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (WidgetTimeVariant5.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (WidgetTimeVariant5.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(WidgetTimeVariant5.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((WidgetTimeVariant5) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'WidgetTimeVariant5'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'WidgetTimeVariant5'", e);
      }

      WidgetTime ret = new WidgetTime();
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
    public WidgetTime getNullValue(DeserializationContext ctxt) throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "WidgetTime cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public WidgetTime() {
    super("oneOf", Boolean.FALSE);
  }

  public WidgetTime(WidgetTimeFixed o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public WidgetTime(WidgetTimeLive o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public WidgetTime(WidgetTimeVariant3 o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public WidgetTime(WidgetTimeLiveSpan o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public WidgetTime(WidgetTimeVariant5 o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("WidgetTimeFixed", new GenericType<WidgetTimeFixed>() {});
    schemas.put("WidgetTimeLive", new GenericType<WidgetTimeLive>() {});
    schemas.put("WidgetTimeVariant3", new GenericType<WidgetTimeVariant3>() {});
    schemas.put("WidgetTimeLiveSpan", new GenericType<WidgetTimeLiveSpan>() {});
    schemas.put("WidgetTimeVariant5", new GenericType<WidgetTimeVariant5>() {});
    JSON.registerDescendants(WidgetTime.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return WidgetTime.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: WidgetTimeFixed, WidgetTimeLive, WidgetTimeVariant3,
   * WidgetTimeLiveSpan, WidgetTimeVariant5
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(WidgetTimeFixed.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(WidgetTimeLive.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(WidgetTimeVariant3.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(WidgetTimeLiveSpan.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(WidgetTimeVariant5.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be WidgetTimeFixed, WidgetTimeLive, WidgetTimeVariant3,"
            + " WidgetTimeLiveSpan, WidgetTimeVariant5");
  }

  /**
   * Get the actual instance, which can be the following: WidgetTimeFixed, WidgetTimeLive,
   * WidgetTimeVariant3, WidgetTimeLiveSpan, WidgetTimeVariant5
   *
   * @return The actual instance (WidgetTimeFixed, WidgetTimeLive, WidgetTimeVariant3,
   *     WidgetTimeLiveSpan, WidgetTimeVariant5)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `WidgetTimeFixed`. If the actual instance is not `WidgetTimeFixed`,
   * the ClassCastException will be thrown.
   *
   * @return The actual instance of `WidgetTimeFixed`
   * @throws ClassCastException if the instance is not `WidgetTimeFixed`
   */
  public WidgetTimeFixed getWidgetTimeFixed() throws ClassCastException {
    return (WidgetTimeFixed) super.getActualInstance();
  }

  /**
   * Get the actual instance of `WidgetTimeLive`. If the actual instance is not `WidgetTimeLive`,
   * the ClassCastException will be thrown.
   *
   * @return The actual instance of `WidgetTimeLive`
   * @throws ClassCastException if the instance is not `WidgetTimeLive`
   */
  public WidgetTimeLive getWidgetTimeLive() throws ClassCastException {
    return (WidgetTimeLive) super.getActualInstance();
  }

  /**
   * Get the actual instance of `WidgetTimeVariant3`. If the actual instance is not
   * `WidgetTimeVariant3`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `WidgetTimeVariant3`
   * @throws ClassCastException if the instance is not `WidgetTimeVariant3`
   */
  public WidgetTimeVariant3 getWidgetTimeVariant3() throws ClassCastException {
    return (WidgetTimeVariant3) super.getActualInstance();
  }

  /**
   * Get the actual instance of `WidgetTimeLiveSpan`. If the actual instance is not
   * `WidgetTimeLiveSpan`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `WidgetTimeLiveSpan`
   * @throws ClassCastException if the instance is not `WidgetTimeLiveSpan`
   */
  public WidgetTimeLiveSpan getWidgetTimeLiveSpan() throws ClassCastException {
    return (WidgetTimeLiveSpan) super.getActualInstance();
  }

  /**
   * Get the actual instance of `WidgetTimeVariant5`. If the actual instance is not
   * `WidgetTimeVariant5`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `WidgetTimeVariant5`
   * @throws ClassCastException if the instance is not `WidgetTimeVariant5`
   */
  public WidgetTimeVariant5 getWidgetTimeVariant5() throws ClassCastException {
    return (WidgetTimeVariant5) super.getActualInstance();
  }
}
