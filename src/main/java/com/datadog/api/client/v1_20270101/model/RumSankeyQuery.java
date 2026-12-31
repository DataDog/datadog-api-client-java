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
@JsonDeserialize(using = RumSankeyQuery.RumSankeyQueryDeserializer.class)
@JsonSerialize(using = RumSankeyQuery.RumSankeyQuerySerializer.class)
public class RumSankeyQuery extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(RumSankeyQuery.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class RumSankeyQuerySerializer extends StdSerializer<RumSankeyQuery> {
    public RumSankeyQuerySerializer(Class<RumSankeyQuery> t) {
      super(t);
    }

    public RumSankeyQuerySerializer() {
      this(null);
    }

    @Override
    public void serialize(RumSankeyQuery value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class RumSankeyQueryDeserializer extends StdDeserializer<RumSankeyQuery> {
    public RumSankeyQueryDeserializer() {
      this(RumSankeyQuery.class);
    }

    public RumSankeyQueryDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public RumSankeyQuery deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize RumSourceSankeyQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (RumSourceSankeyQuery.class.equals(Integer.class)
            || RumSourceSankeyQuery.class.equals(Long.class)
            || RumSourceSankeyQuery.class.equals(Float.class)
            || RumSourceSankeyQuery.class.equals(Double.class)
            || RumSourceSankeyQuery.class.equals(Boolean.class)
            || RumSourceSankeyQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((RumSourceSankeyQuery.class.equals(Integer.class)
                        || RumSourceSankeyQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((RumSourceSankeyQuery.class.equals(Float.class)
                        || RumSourceSankeyQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (RumSourceSankeyQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (RumSourceSankeyQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(RumSourceSankeyQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((RumSourceSankeyQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'RumSourceSankeyQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'RumSourceSankeyQuery'", e);
      }

      // deserialize RumTargetSankeyQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (RumTargetSankeyQuery.class.equals(Integer.class)
            || RumTargetSankeyQuery.class.equals(Long.class)
            || RumTargetSankeyQuery.class.equals(Float.class)
            || RumTargetSankeyQuery.class.equals(Double.class)
            || RumTargetSankeyQuery.class.equals(Boolean.class)
            || RumTargetSankeyQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((RumTargetSankeyQuery.class.equals(Integer.class)
                        || RumTargetSankeyQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((RumTargetSankeyQuery.class.equals(Float.class)
                        || RumTargetSankeyQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (RumTargetSankeyQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (RumTargetSankeyQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(RumTargetSankeyQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((RumTargetSankeyQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'RumTargetSankeyQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'RumTargetSankeyQuery'", e);
      }

      RumSankeyQuery ret = new RumSankeyQuery();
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
    public RumSankeyQuery getNullValue(DeserializationContext ctxt) throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "RumSankeyQuery cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public RumSankeyQuery() {
    super("oneOf", Boolean.FALSE);
  }

  public RumSankeyQuery(RumSourceSankeyQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public RumSankeyQuery(RumTargetSankeyQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("RumSourceSankeyQuery", new GenericType<RumSourceSankeyQuery>() {});
    schemas.put("RumTargetSankeyQuery", new GenericType<RumTargetSankeyQuery>() {});
    JSON.registerDescendants(RumSankeyQuery.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return RumSankeyQuery.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: RumSourceSankeyQuery, RumTargetSankeyQuery
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(RumSourceSankeyQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(RumTargetSankeyQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be RumSourceSankeyQuery, RumTargetSankeyQuery");
  }

  /**
   * Get the actual instance, which can be the following: RumSourceSankeyQuery, RumTargetSankeyQuery
   *
   * @return The actual instance (RumSourceSankeyQuery, RumTargetSankeyQuery)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `RumSourceSankeyQuery`. If the actual instance is not
   * `RumSourceSankeyQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `RumSourceSankeyQuery`
   * @throws ClassCastException if the instance is not `RumSourceSankeyQuery`
   */
  public RumSourceSankeyQuery getRumSourceSankeyQuery() throws ClassCastException {
    return (RumSourceSankeyQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `RumTargetSankeyQuery`. If the actual instance is not
   * `RumTargetSankeyQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `RumTargetSankeyQuery`
   * @throws ClassCastException if the instance is not `RumTargetSankeyQuery`
   */
  public RumTargetSankeyQuery getRumTargetSankeyQuery() throws ClassCastException {
    return (RumTargetSankeyQuery) super.getActualInstance();
  }
}
