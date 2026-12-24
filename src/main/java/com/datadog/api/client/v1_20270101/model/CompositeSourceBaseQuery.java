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
@JsonDeserialize(using = CompositeSourceBaseQuery.CompositeSourceBaseQueryDeserializer.class)
@JsonSerialize(using = CompositeSourceBaseQuery.CompositeSourceBaseQuerySerializer.class)
public class CompositeSourceBaseQuery extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(CompositeSourceBaseQuery.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class CompositeSourceBaseQuerySerializer
      extends StdSerializer<CompositeSourceBaseQuery> {
    public CompositeSourceBaseQuerySerializer(Class<CompositeSourceBaseQuery> t) {
      super(t);
    }

    public CompositeSourceBaseQuerySerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CompositeSourceBaseQuery value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class CompositeSourceBaseQueryDeserializer
      extends StdDeserializer<CompositeSourceBaseQuery> {
    public CompositeSourceBaseQueryDeserializer() {
      this(CompositeSourceBaseQuery.class);
    }

    public CompositeSourceBaseQueryDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public CompositeSourceBaseQuery deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize FormulaAndFunctionMetricQueryDefinition
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (FormulaAndFunctionMetricQueryDefinition.class.equals(Integer.class)
            || FormulaAndFunctionMetricQueryDefinition.class.equals(Long.class)
            || FormulaAndFunctionMetricQueryDefinition.class.equals(Float.class)
            || FormulaAndFunctionMetricQueryDefinition.class.equals(Double.class)
            || FormulaAndFunctionMetricQueryDefinition.class.equals(Boolean.class)
            || FormulaAndFunctionMetricQueryDefinition.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((FormulaAndFunctionMetricQueryDefinition.class.equals(Integer.class)
                        || FormulaAndFunctionMetricQueryDefinition.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((FormulaAndFunctionMetricQueryDefinition.class.equals(Float.class)
                        || FormulaAndFunctionMetricQueryDefinition.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (FormulaAndFunctionMetricQueryDefinition.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (FormulaAndFunctionMetricQueryDefinition.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(FormulaAndFunctionMetricQueryDefinition.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((FormulaAndFunctionMetricQueryDefinition) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER, "Input data matches schema 'FormulaAndFunctionMetricQueryDefinition'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'FormulaAndFunctionMetricQueryDefinition'",
            e);
      }

      // deserialize CompositeEventsPlatformQueryDefinition
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (CompositeEventsPlatformQueryDefinition.class.equals(Integer.class)
            || CompositeEventsPlatformQueryDefinition.class.equals(Long.class)
            || CompositeEventsPlatformQueryDefinition.class.equals(Float.class)
            || CompositeEventsPlatformQueryDefinition.class.equals(Double.class)
            || CompositeEventsPlatformQueryDefinition.class.equals(Boolean.class)
            || CompositeEventsPlatformQueryDefinition.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((CompositeEventsPlatformQueryDefinition.class.equals(Integer.class)
                        || CompositeEventsPlatformQueryDefinition.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((CompositeEventsPlatformQueryDefinition.class.equals(Float.class)
                        || CompositeEventsPlatformQueryDefinition.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (CompositeEventsPlatformQueryDefinition.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (CompositeEventsPlatformQueryDefinition.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(CompositeEventsPlatformQueryDefinition.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((CompositeEventsPlatformQueryDefinition) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER, "Input data matches schema 'CompositeEventsPlatformQueryDefinition'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'CompositeEventsPlatformQueryDefinition'",
            e);
      }

      CompositeSourceBaseQuery ret = new CompositeSourceBaseQuery();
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
    public CompositeSourceBaseQuery getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "CompositeSourceBaseQuery cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public CompositeSourceBaseQuery() {
    super("oneOf", Boolean.FALSE);
  }

  public CompositeSourceBaseQuery(FormulaAndFunctionMetricQueryDefinition o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public CompositeSourceBaseQuery(CompositeEventsPlatformQueryDefinition o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "FormulaAndFunctionMetricQueryDefinition",
        new GenericType<FormulaAndFunctionMetricQueryDefinition>() {});
    schemas.put(
        "CompositeEventsPlatformQueryDefinition",
        new GenericType<CompositeEventsPlatformQueryDefinition>() {});
    JSON.registerDescendants(CompositeSourceBaseQuery.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return CompositeSourceBaseQuery.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: FormulaAndFunctionMetricQueryDefinition,
   * CompositeEventsPlatformQueryDefinition
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        FormulaAndFunctionMetricQueryDefinition.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        CompositeEventsPlatformQueryDefinition.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be FormulaAndFunctionMetricQueryDefinition,"
            + " CompositeEventsPlatformQueryDefinition");
  }

  /**
   * Get the actual instance, which can be the following: FormulaAndFunctionMetricQueryDefinition,
   * CompositeEventsPlatformQueryDefinition
   *
   * @return The actual instance (FormulaAndFunctionMetricQueryDefinition,
   *     CompositeEventsPlatformQueryDefinition)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `FormulaAndFunctionMetricQueryDefinition`. If the actual instance is
   * not `FormulaAndFunctionMetricQueryDefinition`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `FormulaAndFunctionMetricQueryDefinition`
   * @throws ClassCastException if the instance is not `FormulaAndFunctionMetricQueryDefinition`
   */
  public FormulaAndFunctionMetricQueryDefinition getFormulaAndFunctionMetricQueryDefinition()
      throws ClassCastException {
    return (FormulaAndFunctionMetricQueryDefinition) super.getActualInstance();
  }

  /**
   * Get the actual instance of `CompositeEventsPlatformQueryDefinition`. If the actual instance is
   * not `CompositeEventsPlatformQueryDefinition`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `CompositeEventsPlatformQueryDefinition`
   * @throws ClassCastException if the instance is not `CompositeEventsPlatformQueryDefinition`
   */
  public CompositeEventsPlatformQueryDefinition getCompositeEventsPlatformQueryDefinition()
      throws ClassCastException {
    return (CompositeEventsPlatformQueryDefinition) super.getActualInstance();
  }
}
