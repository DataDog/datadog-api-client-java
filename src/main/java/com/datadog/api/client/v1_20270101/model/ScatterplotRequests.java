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
@JsonDeserialize(using = ScatterplotRequests.ScatterplotRequestsDeserializer.class)
@JsonSerialize(using = ScatterplotRequests.ScatterplotRequestsSerializer.class)
public class ScatterplotRequests extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(ScatterplotRequests.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class ScatterplotRequestsSerializer extends StdSerializer<ScatterplotRequests> {
    public ScatterplotRequestsSerializer(Class<ScatterplotRequests> t) {
      super(t);
    }

    public ScatterplotRequestsSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ScatterplotRequests value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class ScatterplotRequestsDeserializer extends StdDeserializer<ScatterplotRequests> {
    public ScatterplotRequestsDeserializer() {
      this(ScatterplotRequests.class);
    }

    public ScatterplotRequestsDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public ScatterplotRequests deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize ScatterplotRequestsVariant1
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ScatterplotRequestsVariant1.class.equals(Integer.class)
            || ScatterplotRequestsVariant1.class.equals(Long.class)
            || ScatterplotRequestsVariant1.class.equals(Float.class)
            || ScatterplotRequestsVariant1.class.equals(Double.class)
            || ScatterplotRequestsVariant1.class.equals(Boolean.class)
            || ScatterplotRequestsVariant1.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ScatterplotRequestsVariant1.class.equals(Integer.class)
                        || ScatterplotRequestsVariant1.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ScatterplotRequestsVariant1.class.equals(Float.class)
                        || ScatterplotRequestsVariant1.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ScatterplotRequestsVariant1.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ScatterplotRequestsVariant1.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ScatterplotRequestsVariant1.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ScatterplotRequestsVariant1) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ScatterplotRequestsVariant1'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'ScatterplotRequestsVariant1'", e);
      }

      // deserialize ScatterplotRequestsTable
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ScatterplotRequestsTable.class.equals(Integer.class)
            || ScatterplotRequestsTable.class.equals(Long.class)
            || ScatterplotRequestsTable.class.equals(Float.class)
            || ScatterplotRequestsTable.class.equals(Double.class)
            || ScatterplotRequestsTable.class.equals(Boolean.class)
            || ScatterplotRequestsTable.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ScatterplotRequestsTable.class.equals(Integer.class)
                        || ScatterplotRequestsTable.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ScatterplotRequestsTable.class.equals(Float.class)
                        || ScatterplotRequestsTable.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ScatterplotRequestsTable.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ScatterplotRequestsTable.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ScatterplotRequestsTable.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ScatterplotRequestsTable) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ScatterplotRequestsTable'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'ScatterplotRequestsTable'", e);
      }

      ScatterplotRequests ret = new ScatterplotRequests();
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
    public ScatterplotRequests getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "ScatterplotRequests cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public ScatterplotRequests() {
    super("oneOf", Boolean.FALSE);
  }

  public ScatterplotRequests(ScatterplotRequestsVariant1 o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ScatterplotRequests(ScatterplotRequestsTable o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("ScatterplotRequestsVariant1", new GenericType<ScatterplotRequestsVariant1>() {});
    schemas.put("ScatterplotRequestsTable", new GenericType<ScatterplotRequestsTable>() {});
    JSON.registerDescendants(ScatterplotRequests.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return ScatterplotRequests.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: ScatterplotRequestsVariant1, ScatterplotRequestsTable
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(ScatterplotRequestsVariant1.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(ScatterplotRequestsTable.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be ScatterplotRequestsVariant1, ScatterplotRequestsTable");
  }

  /**
   * Get the actual instance, which can be the following: ScatterplotRequestsVariant1,
   * ScatterplotRequestsTable
   *
   * @return The actual instance (ScatterplotRequestsVariant1, ScatterplotRequestsTable)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `ScatterplotRequestsVariant1`. If the actual instance is not
   * `ScatterplotRequestsVariant1`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ScatterplotRequestsVariant1`
   * @throws ClassCastException if the instance is not `ScatterplotRequestsVariant1`
   */
  public ScatterplotRequestsVariant1 getScatterplotRequestsVariant1() throws ClassCastException {
    return (ScatterplotRequestsVariant1) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ScatterplotRequestsTable`. If the actual instance is not
   * `ScatterplotRequestsTable`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ScatterplotRequestsTable`
   * @throws ClassCastException if the instance is not `ScatterplotRequestsTable`
   */
  public ScatterplotRequestsTable getScatterplotRequestsTable() throws ClassCastException {
    return (ScatterplotRequestsTable) super.getActualInstance();
  }
}
