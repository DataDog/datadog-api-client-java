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
@JsonDeserialize(using = LegacyFunnelQuery.LegacyFunnelQueryDeserializer.class)
@JsonSerialize(using = LegacyFunnelQuery.LegacyFunnelQuerySerializer.class)
public class LegacyFunnelQuery extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(LegacyFunnelQuery.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class LegacyFunnelQuerySerializer extends StdSerializer<LegacyFunnelQuery> {
    public LegacyFunnelQuerySerializer(Class<LegacyFunnelQuery> t) {
      super(t);
    }

    public LegacyFunnelQuerySerializer() {
      this(null);
    }

    @Override
    public void serialize(LegacyFunnelQuery value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class LegacyFunnelQueryDeserializer extends StdDeserializer<LegacyFunnelQuery> {
    public LegacyFunnelQueryDeserializer() {
      this(LegacyFunnelQuery.class);
    }

    public LegacyFunnelQueryDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public LegacyFunnelQuery deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize LegacyProductAnalyticsFunnelQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (LegacyProductAnalyticsFunnelQuery.class.equals(Integer.class)
            || LegacyProductAnalyticsFunnelQuery.class.equals(Long.class)
            || LegacyProductAnalyticsFunnelQuery.class.equals(Float.class)
            || LegacyProductAnalyticsFunnelQuery.class.equals(Double.class)
            || LegacyProductAnalyticsFunnelQuery.class.equals(Boolean.class)
            || LegacyProductAnalyticsFunnelQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((LegacyProductAnalyticsFunnelQuery.class.equals(Integer.class)
                        || LegacyProductAnalyticsFunnelQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((LegacyProductAnalyticsFunnelQuery.class.equals(Float.class)
                        || LegacyProductAnalyticsFunnelQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (LegacyProductAnalyticsFunnelQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (LegacyProductAnalyticsFunnelQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(LegacyProductAnalyticsFunnelQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((LegacyProductAnalyticsFunnelQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'LegacyProductAnalyticsFunnelQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'LegacyProductAnalyticsFunnelQuery'", e);
      }

      // deserialize LegacyRumFunnelQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (LegacyRumFunnelQuery.class.equals(Integer.class)
            || LegacyRumFunnelQuery.class.equals(Long.class)
            || LegacyRumFunnelQuery.class.equals(Float.class)
            || LegacyRumFunnelQuery.class.equals(Double.class)
            || LegacyRumFunnelQuery.class.equals(Boolean.class)
            || LegacyRumFunnelQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((LegacyRumFunnelQuery.class.equals(Integer.class)
                        || LegacyRumFunnelQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((LegacyRumFunnelQuery.class.equals(Float.class)
                        || LegacyRumFunnelQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (LegacyRumFunnelQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (LegacyRumFunnelQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(LegacyRumFunnelQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((LegacyRumFunnelQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'LegacyRumFunnelQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'LegacyRumFunnelQuery'", e);
      }

      LegacyFunnelQuery ret = new LegacyFunnelQuery();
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
    public LegacyFunnelQuery getNullValue(DeserializationContext ctxt) throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "LegacyFunnelQuery cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public LegacyFunnelQuery() {
    super("oneOf", Boolean.FALSE);
  }

  public LegacyFunnelQuery(LegacyProductAnalyticsFunnelQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public LegacyFunnelQuery(LegacyRumFunnelQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "LegacyProductAnalyticsFunnelQuery",
        new GenericType<LegacyProductAnalyticsFunnelQuery>() {});
    schemas.put("LegacyRumFunnelQuery", new GenericType<LegacyRumFunnelQuery>() {});
    JSON.registerDescendants(LegacyFunnelQuery.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return LegacyFunnelQuery.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: LegacyProductAnalyticsFunnelQuery, LegacyRumFunnelQuery
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        LegacyProductAnalyticsFunnelQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(LegacyRumFunnelQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be LegacyProductAnalyticsFunnelQuery, LegacyRumFunnelQuery");
  }

  /**
   * Get the actual instance, which can be the following: LegacyProductAnalyticsFunnelQuery,
   * LegacyRumFunnelQuery
   *
   * @return The actual instance (LegacyProductAnalyticsFunnelQuery, LegacyRumFunnelQuery)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `LegacyProductAnalyticsFunnelQuery`. If the actual instance is not
   * `LegacyProductAnalyticsFunnelQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `LegacyProductAnalyticsFunnelQuery`
   * @throws ClassCastException if the instance is not `LegacyProductAnalyticsFunnelQuery`
   */
  public LegacyProductAnalyticsFunnelQuery getLegacyProductAnalyticsFunnelQuery()
      throws ClassCastException {
    return (LegacyProductAnalyticsFunnelQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `LegacyRumFunnelQuery`. If the actual instance is not
   * `LegacyRumFunnelQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `LegacyRumFunnelQuery`
   * @throws ClassCastException if the instance is not `LegacyRumFunnelQuery`
   */
  public LegacyRumFunnelQuery getLegacyRumFunnelQuery() throws ClassCastException {
    return (LegacyRumFunnelQuery) super.getActualInstance();
  }
}
