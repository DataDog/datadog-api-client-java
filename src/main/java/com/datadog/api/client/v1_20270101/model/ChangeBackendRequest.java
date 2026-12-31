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
@JsonDeserialize(using = ChangeBackendRequest.ChangeBackendRequestDeserializer.class)
@JsonSerialize(using = ChangeBackendRequest.ChangeBackendRequestSerializer.class)
public class ChangeBackendRequest extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(ChangeBackendRequest.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class ChangeBackendRequestSerializer extends StdSerializer<ChangeBackendRequest> {
    public ChangeBackendRequestSerializer(Class<ChangeBackendRequest> t) {
      super(t);
    }

    public ChangeBackendRequestSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        ChangeBackendRequest value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class ChangeBackendRequestDeserializer
      extends StdDeserializer<ChangeBackendRequest> {
    public ChangeBackendRequestDeserializer() {
      this(ChangeBackendRequest.class);
    }

    public ChangeBackendRequestDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public ChangeBackendRequest deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize ChangeBackendRequestFormula
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ChangeBackendRequestFormula.class.equals(Integer.class)
            || ChangeBackendRequestFormula.class.equals(Long.class)
            || ChangeBackendRequestFormula.class.equals(Float.class)
            || ChangeBackendRequestFormula.class.equals(Double.class)
            || ChangeBackendRequestFormula.class.equals(Boolean.class)
            || ChangeBackendRequestFormula.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ChangeBackendRequestFormula.class.equals(Integer.class)
                        || ChangeBackendRequestFormula.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ChangeBackendRequestFormula.class.equals(Float.class)
                        || ChangeBackendRequestFormula.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ChangeBackendRequestFormula.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ChangeBackendRequestFormula.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ChangeBackendRequestFormula.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ChangeBackendRequestFormula) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ChangeBackendRequestFormula'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'ChangeBackendRequestFormula'", e);
      }

      // deserialize ChangeBackendRequestQ
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ChangeBackendRequestQ.class.equals(Integer.class)
            || ChangeBackendRequestQ.class.equals(Long.class)
            || ChangeBackendRequestQ.class.equals(Float.class)
            || ChangeBackendRequestQ.class.equals(Double.class)
            || ChangeBackendRequestQ.class.equals(Boolean.class)
            || ChangeBackendRequestQ.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ChangeBackendRequestQ.class.equals(Integer.class)
                        || ChangeBackendRequestQ.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ChangeBackendRequestQ.class.equals(Float.class)
                        || ChangeBackendRequestQ.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ChangeBackendRequestQ.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ChangeBackendRequestQ.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ChangeBackendRequestQ.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ChangeBackendRequestQ) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ChangeBackendRequestQ'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'ChangeBackendRequestQ'", e);
      }

      ChangeBackendRequest ret = new ChangeBackendRequest();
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
    public ChangeBackendRequest getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "ChangeBackendRequest cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public ChangeBackendRequest() {
    super("oneOf", Boolean.FALSE);
  }

  public ChangeBackendRequest(ChangeBackendRequestFormula o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public ChangeBackendRequest(ChangeBackendRequestQ o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("ChangeBackendRequestFormula", new GenericType<ChangeBackendRequestFormula>() {});
    schemas.put("ChangeBackendRequestQ", new GenericType<ChangeBackendRequestQ>() {});
    JSON.registerDescendants(ChangeBackendRequest.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return ChangeBackendRequest.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: ChangeBackendRequestFormula, ChangeBackendRequestQ
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(ChangeBackendRequestFormula.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(ChangeBackendRequestQ.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be ChangeBackendRequestFormula, ChangeBackendRequestQ");
  }

  /**
   * Get the actual instance, which can be the following: ChangeBackendRequestFormula,
   * ChangeBackendRequestQ
   *
   * @return The actual instance (ChangeBackendRequestFormula, ChangeBackendRequestQ)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `ChangeBackendRequestFormula`. If the actual instance is not
   * `ChangeBackendRequestFormula`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ChangeBackendRequestFormula`
   * @throws ClassCastException if the instance is not `ChangeBackendRequestFormula`
   */
  public ChangeBackendRequestFormula getChangeBackendRequestFormula() throws ClassCastException {
    return (ChangeBackendRequestFormula) super.getActualInstance();
  }

  /**
   * Get the actual instance of `ChangeBackendRequestQ`. If the actual instance is not
   * `ChangeBackendRequestQ`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ChangeBackendRequestQ`
   * @throws ClassCastException if the instance is not `ChangeBackendRequestQ`
   */
  public ChangeBackendRequestQ getChangeBackendRequestQ() throws ClassCastException {
    return (ChangeBackendRequestQ) super.getActualInstance();
  }
}
