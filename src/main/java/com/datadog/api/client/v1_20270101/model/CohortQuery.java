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
@JsonDeserialize(using = CohortQuery.CohortQueryDeserializer.class)
@JsonSerialize(using = CohortQuery.CohortQuerySerializer.class)
public class CohortQuery extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(CohortQuery.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class CohortQuerySerializer extends StdSerializer<CohortQuery> {
    public CohortQuerySerializer(Class<CohortQuery> t) {
      super(t);
    }

    public CohortQuerySerializer() {
      this(null);
    }

    @Override
    public void serialize(CohortQuery value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class CohortQueryDeserializer extends StdDeserializer<CohortQuery> {
    public CohortQueryDeserializer() {
      this(CohortQuery.class);
    }

    public CohortQueryDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public CohortQuery deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize RumCohortQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (RumCohortQuery.class.equals(Integer.class)
            || RumCohortQuery.class.equals(Long.class)
            || RumCohortQuery.class.equals(Float.class)
            || RumCohortQuery.class.equals(Double.class)
            || RumCohortQuery.class.equals(Boolean.class)
            || RumCohortQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((RumCohortQuery.class.equals(Integer.class)
                        || RumCohortQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((RumCohortQuery.class.equals(Float.class)
                        || RumCohortQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (RumCohortQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (RumCohortQuery.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(RumCohortQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((RumCohortQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'RumCohortQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'RumCohortQuery'", e);
      }

      // deserialize ProductAnalyticsCohortQuery
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ProductAnalyticsCohortQuery.class.equals(Integer.class)
            || ProductAnalyticsCohortQuery.class.equals(Long.class)
            || ProductAnalyticsCohortQuery.class.equals(Float.class)
            || ProductAnalyticsCohortQuery.class.equals(Double.class)
            || ProductAnalyticsCohortQuery.class.equals(Boolean.class)
            || ProductAnalyticsCohortQuery.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ProductAnalyticsCohortQuery.class.equals(Integer.class)
                        || ProductAnalyticsCohortQuery.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ProductAnalyticsCohortQuery.class.equals(Float.class)
                        || ProductAnalyticsCohortQuery.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ProductAnalyticsCohortQuery.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ProductAnalyticsCohortQuery.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ProductAnalyticsCohortQuery.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ProductAnalyticsCohortQuery) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ProductAnalyticsCohortQuery'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'ProductAnalyticsCohortQuery'", e);
      }

      CohortQuery ret = new CohortQuery();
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
    public CohortQuery getNullValue(DeserializationContext ctxt) throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "CohortQuery cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public CohortQuery() {
    super("oneOf", Boolean.FALSE);
  }

  public CohortQuery(RumCohortQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public CohortQuery(ProductAnalyticsCohortQuery o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("RumCohortQuery", new GenericType<RumCohortQuery>() {});
    schemas.put("ProductAnalyticsCohortQuery", new GenericType<ProductAnalyticsCohortQuery>() {});
    JSON.registerDescendants(CohortQuery.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return CohortQuery.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: RumCohortQuery, ProductAnalyticsCohortQuery
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(RumCohortQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(ProductAnalyticsCohortQuery.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be RumCohortQuery, ProductAnalyticsCohortQuery");
  }

  /**
   * Get the actual instance, which can be the following: RumCohortQuery,
   * ProductAnalyticsCohortQuery
   *
   * @return The actual instance (RumCohortQuery, ProductAnalyticsCohortQuery)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `RumCohortQuery`. If the actual instance is not `RumCohortQuery`,
   * the ClassCastException will be thrown.
   *
   * @return The actual instance of `RumCohortQuery`
   * @throws ClassCastException if the instance is not `RumCohortQuery`
   */
  public RumCohortQuery getRumCohortQuery() throws ClassCastException {
    return (RumCohortQuery) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ProductAnalyticsCohortQuery`. If the actual instance is not
   * `ProductAnalyticsCohortQuery`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ProductAnalyticsCohortQuery`
   * @throws ClassCastException if the instance is not `ProductAnalyticsCohortQuery`
   */
  public ProductAnalyticsCohortQuery getProductAnalyticsCohortQuery() throws ClassCastException {
    return (ProductAnalyticsCohortQuery) super.getActualInstance();
  }
}
