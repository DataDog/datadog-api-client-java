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
@JsonDeserialize(
    using = CohortWidgetDefinitionRequest.CohortWidgetDefinitionRequestDeserializer.class)
@JsonSerialize(using = CohortWidgetDefinitionRequest.CohortWidgetDefinitionRequestSerializer.class)
public class CohortWidgetDefinitionRequest extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(CohortWidgetDefinitionRequest.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class CohortWidgetDefinitionRequestSerializer
      extends StdSerializer<CohortWidgetDefinitionRequest> {
    public CohortWidgetDefinitionRequestSerializer(Class<CohortWidgetDefinitionRequest> t) {
      super(t);
    }

    public CohortWidgetDefinitionRequestSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        CohortWidgetDefinitionRequest value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class CohortWidgetDefinitionRequestDeserializer
      extends StdDeserializer<CohortWidgetDefinitionRequest> {
    public CohortWidgetDefinitionRequestDeserializer() {
      this(CohortWidgetDefinitionRequest.class);
    }

    public CohortWidgetDefinitionRequestDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public CohortWidgetDefinitionRequest deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize CohortRequest
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (CohortRequest.class.equals(Integer.class)
            || CohortRequest.class.equals(Long.class)
            || CohortRequest.class.equals(Float.class)
            || CohortRequest.class.equals(Double.class)
            || CohortRequest.class.equals(Boolean.class)
            || CohortRequest.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((CohortRequest.class.equals(Integer.class)
                        || CohortRequest.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((CohortRequest.class.equals(Float.class)
                        || CohortRequest.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (CohortRequest.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (CohortRequest.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(CohortRequest.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((CohortRequest) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'CohortRequest'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'CohortRequest'", e);
      }

      // deserialize BackendRetentionGridRequest
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (BackendRetentionGridRequest.class.equals(Integer.class)
            || BackendRetentionGridRequest.class.equals(Long.class)
            || BackendRetentionGridRequest.class.equals(Float.class)
            || BackendRetentionGridRequest.class.equals(Double.class)
            || BackendRetentionGridRequest.class.equals(Boolean.class)
            || BackendRetentionGridRequest.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((BackendRetentionGridRequest.class.equals(Integer.class)
                        || BackendRetentionGridRequest.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((BackendRetentionGridRequest.class.equals(Float.class)
                        || BackendRetentionGridRequest.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (BackendRetentionGridRequest.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (BackendRetentionGridRequest.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(BackendRetentionGridRequest.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((BackendRetentionGridRequest) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'BackendRetentionGridRequest'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'BackendRetentionGridRequest'", e);
      }

      CohortWidgetDefinitionRequest ret = new CohortWidgetDefinitionRequest();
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
    public CohortWidgetDefinitionRequest getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(), "CohortWidgetDefinitionRequest cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public CohortWidgetDefinitionRequest() {
    super("oneOf", Boolean.FALSE);
  }

  public CohortWidgetDefinitionRequest(CohortRequest o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public CohortWidgetDefinitionRequest(BackendRetentionGridRequest o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("CohortRequest", new GenericType<CohortRequest>() {});
    schemas.put("BackendRetentionGridRequest", new GenericType<BackendRetentionGridRequest>() {});
    JSON.registerDescendants(
        CohortWidgetDefinitionRequest.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return CohortWidgetDefinitionRequest.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: CohortRequest, BackendRetentionGridRequest
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(CohortRequest.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(BackendRetentionGridRequest.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be CohortRequest, BackendRetentionGridRequest");
  }

  /**
   * Get the actual instance, which can be the following: CohortRequest, BackendRetentionGridRequest
   *
   * @return The actual instance (CohortRequest, BackendRetentionGridRequest)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `CohortRequest`. If the actual instance is not `CohortRequest`, the
   * ClassCastException will be thrown.
   *
   * @return The actual instance of `CohortRequest`
   * @throws ClassCastException if the instance is not `CohortRequest`
   */
  public CohortRequest getCohortRequest() throws ClassCastException {
    return (CohortRequest) super.getActualInstance();
  }

  /**
   * Get the actual instance of `BackendRetentionGridRequest`. If the actual instance is not
   * `BackendRetentionGridRequest`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `BackendRetentionGridRequest`
   * @throws ClassCastException if the instance is not `BackendRetentionGridRequest`
   */
  public BackendRetentionGridRequest getBackendRetentionGridRequest() throws ClassCastException {
    return (BackendRetentionGridRequest) super.getActualInstance();
  }
}
