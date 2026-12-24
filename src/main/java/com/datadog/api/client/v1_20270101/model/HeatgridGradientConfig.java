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
@JsonDeserialize(using = HeatgridGradientConfig.HeatgridGradientConfigDeserializer.class)
@JsonSerialize(using = HeatgridGradientConfig.HeatgridGradientConfigSerializer.class)
public class HeatgridGradientConfig extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(HeatgridGradientConfig.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class HeatgridGradientConfigSerializer
      extends StdSerializer<HeatgridGradientConfig> {
    public HeatgridGradientConfigSerializer(Class<HeatgridGradientConfig> t) {
      super(t);
    }

    public HeatgridGradientConfigSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        HeatgridGradientConfig value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class HeatgridGradientConfigDeserializer
      extends StdDeserializer<HeatgridGradientConfig> {
    public HeatgridGradientConfigDeserializer() {
      this(HeatgridGradientConfig.class);
    }

    public HeatgridGradientConfigDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public HeatgridGradientConfig deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize HeatgridGradientConfigGradient
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (HeatgridGradientConfigGradient.class.equals(Integer.class)
            || HeatgridGradientConfigGradient.class.equals(Long.class)
            || HeatgridGradientConfigGradient.class.equals(Float.class)
            || HeatgridGradientConfigGradient.class.equals(Double.class)
            || HeatgridGradientConfigGradient.class.equals(Boolean.class)
            || HeatgridGradientConfigGradient.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((HeatgridGradientConfigGradient.class.equals(Integer.class)
                        || HeatgridGradientConfigGradient.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((HeatgridGradientConfigGradient.class.equals(Float.class)
                        || HeatgridGradientConfigGradient.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (HeatgridGradientConfigGradient.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (HeatgridGradientConfigGradient.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(HeatgridGradientConfigGradient.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((HeatgridGradientConfigGradient) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'HeatgridGradientConfigGradient'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'HeatgridGradientConfigGradient'", e);
      }

      // deserialize HeatgridGradientConfigGradient2
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (HeatgridGradientConfigGradient2.class.equals(Integer.class)
            || HeatgridGradientConfigGradient2.class.equals(Long.class)
            || HeatgridGradientConfigGradient2.class.equals(Float.class)
            || HeatgridGradientConfigGradient2.class.equals(Double.class)
            || HeatgridGradientConfigGradient2.class.equals(Boolean.class)
            || HeatgridGradientConfigGradient2.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((HeatgridGradientConfigGradient2.class.equals(Integer.class)
                        || HeatgridGradientConfigGradient2.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((HeatgridGradientConfigGradient2.class.equals(Float.class)
                        || HeatgridGradientConfigGradient2.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (HeatgridGradientConfigGradient2.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (HeatgridGradientConfigGradient2.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(HeatgridGradientConfigGradient2.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((HeatgridGradientConfigGradient2) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'HeatgridGradientConfigGradient2'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'HeatgridGradientConfigGradient2'", e);
      }

      HeatgridGradientConfig ret = new HeatgridGradientConfig();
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
    public HeatgridGradientConfig getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "HeatgridGradientConfig cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public HeatgridGradientConfig() {
    super("oneOf", Boolean.FALSE);
  }

  public HeatgridGradientConfig(HeatgridGradientConfigGradient o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public HeatgridGradientConfig(HeatgridGradientConfigGradient2 o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "HeatgridGradientConfigGradient", new GenericType<HeatgridGradientConfigGradient>() {});
    schemas.put(
        "HeatgridGradientConfigGradient2", new GenericType<HeatgridGradientConfigGradient2>() {});
    JSON.registerDescendants(HeatgridGradientConfig.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return HeatgridGradientConfig.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: HeatgridGradientConfigGradient,
   * HeatgridGradientConfigGradient2
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        HeatgridGradientConfigGradient.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        HeatgridGradientConfigGradient2.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be HeatgridGradientConfigGradient,"
            + " HeatgridGradientConfigGradient2");
  }

  /**
   * Get the actual instance, which can be the following: HeatgridGradientConfigGradient,
   * HeatgridGradientConfigGradient2
   *
   * @return The actual instance (HeatgridGradientConfigGradient, HeatgridGradientConfigGradient2)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `HeatgridGradientConfigGradient`. If the actual instance is not
   * `HeatgridGradientConfigGradient`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `HeatgridGradientConfigGradient`
   * @throws ClassCastException if the instance is not `HeatgridGradientConfigGradient`
   */
  public HeatgridGradientConfigGradient getHeatgridGradientConfigGradient()
      throws ClassCastException {
    return (HeatgridGradientConfigGradient) super.getActualInstance();
  }

  /**
   * Get the actual instance of `HeatgridGradientConfigGradient2`. If the actual instance is not
   * `HeatgridGradientConfigGradient2`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `HeatgridGradientConfigGradient2`
   * @throws ClassCastException if the instance is not `HeatgridGradientConfigGradient2`
   */
  public HeatgridGradientConfigGradient2 getHeatgridGradientConfigGradient2()
      throws ClassCastException {
    return (HeatgridGradientConfigGradient2) super.getActualInstance();
  }
}
