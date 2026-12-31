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
@JsonDeserialize(using = CohortScopeTarget.CohortScopeTargetDeserializer.class)
@JsonSerialize(using = CohortScopeTarget.CohortScopeTargetSerializer.class)
public class CohortScopeTarget extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(CohortScopeTarget.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class CohortScopeTargetSerializer extends StdSerializer<CohortScopeTarget> {
    public CohortScopeTargetSerializer(Class<CohortScopeTarget> t) {
      super(t);
    }

    public CohortScopeTargetSerializer() {
      this(null);
    }

    @Override
    public void serialize(CohortScopeTarget value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class CohortScopeTargetDeserializer extends StdDeserializer<CohortScopeTarget> {
    public CohortScopeTargetDeserializer() {
      this(CohortScopeTarget.class);
    }

    public CohortScopeTargetDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public CohortScopeTarget deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize CohortScopeTargetIndex
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (CohortScopeTargetIndex.class.equals(Integer.class)
            || CohortScopeTargetIndex.class.equals(Long.class)
            || CohortScopeTargetIndex.class.equals(Float.class)
            || CohortScopeTargetIndex.class.equals(Double.class)
            || CohortScopeTargetIndex.class.equals(Boolean.class)
            || CohortScopeTargetIndex.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((CohortScopeTargetIndex.class.equals(Integer.class)
                        || CohortScopeTargetIndex.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((CohortScopeTargetIndex.class.equals(Float.class)
                        || CohortScopeTargetIndex.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (CohortScopeTargetIndex.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (CohortScopeTargetIndex.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(CohortScopeTargetIndex.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((CohortScopeTargetIndex) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'CohortScopeTargetIndex'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'CohortScopeTargetIndex'", e);
      }

      // deserialize CohortScopeTargetAggregation
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (CohortScopeTargetAggregation.class.equals(Integer.class)
            || CohortScopeTargetAggregation.class.equals(Long.class)
            || CohortScopeTargetAggregation.class.equals(Float.class)
            || CohortScopeTargetAggregation.class.equals(Double.class)
            || CohortScopeTargetAggregation.class.equals(Boolean.class)
            || CohortScopeTargetAggregation.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((CohortScopeTargetAggregation.class.equals(Integer.class)
                        || CohortScopeTargetAggregation.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((CohortScopeTargetAggregation.class.equals(Float.class)
                        || CohortScopeTargetAggregation.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (CohortScopeTargetAggregation.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (CohortScopeTargetAggregation.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(CohortScopeTargetAggregation.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((CohortScopeTargetAggregation) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'CohortScopeTargetAggregation'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'CohortScopeTargetAggregation'", e);
      }

      CohortScopeTarget ret = new CohortScopeTarget();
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
    public CohortScopeTarget getNullValue(DeserializationContext ctxt) throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "CohortScopeTarget cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public CohortScopeTarget() {
    super("oneOf", Boolean.FALSE);
  }

  public CohortScopeTarget(CohortScopeTargetIndex o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public CohortScopeTarget(CohortScopeTargetAggregation o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("CohortScopeTargetIndex", new GenericType<CohortScopeTargetIndex>() {});
    schemas.put("CohortScopeTargetAggregation", new GenericType<CohortScopeTargetAggregation>() {});
    JSON.registerDescendants(CohortScopeTarget.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return CohortScopeTarget.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: CohortScopeTargetIndex, CohortScopeTargetAggregation
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(CohortScopeTargetIndex.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(CohortScopeTargetAggregation.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be CohortScopeTargetIndex, CohortScopeTargetAggregation");
  }

  /**
   * Get the actual instance, which can be the following: CohortScopeTargetIndex,
   * CohortScopeTargetAggregation
   *
   * @return The actual instance (CohortScopeTargetIndex, CohortScopeTargetAggregation)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `CohortScopeTargetIndex`. If the actual instance is not
   * `CohortScopeTargetIndex`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `CohortScopeTargetIndex`
   * @throws ClassCastException if the instance is not `CohortScopeTargetIndex`
   */
  public CohortScopeTargetIndex getCohortScopeTargetIndex() throws ClassCastException {
    return (CohortScopeTargetIndex) super.getActualInstance();
  }

  /**
   * Get the actual instance of `CohortScopeTargetAggregation`. If the actual instance is not
   * `CohortScopeTargetAggregation`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `CohortScopeTargetAggregation`
   * @throws ClassCastException if the instance is not `CohortScopeTargetAggregation`
   */
  public CohortScopeTargetAggregation getCohortScopeTargetAggregation() throws ClassCastException {
    return (CohortScopeTargetAggregation) super.getActualInstance();
  }
}
