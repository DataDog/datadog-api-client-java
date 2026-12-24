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
@JsonDeserialize(using = SankeyRequest.SankeyRequestDeserializer.class)
@JsonSerialize(using = SankeyRequest.SankeyRequestSerializer.class)
public class SankeyRequest extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(SankeyRequest.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class SankeyRequestSerializer extends StdSerializer<SankeyRequest> {
    public SankeyRequestSerializer(Class<SankeyRequest> t) {
      super(t);
    }

    public SankeyRequestSerializer() {
      this(null);
    }

    @Override
    public void serialize(SankeyRequest value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class SankeyRequestDeserializer extends StdDeserializer<SankeyRequest> {
    public SankeyRequestDeserializer() {
      this(SankeyRequest.class);
    }

    public SankeyRequestDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public SankeyRequest deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize NetworkSankeyRequest
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (NetworkSankeyRequest.class.equals(Integer.class)
            || NetworkSankeyRequest.class.equals(Long.class)
            || NetworkSankeyRequest.class.equals(Float.class)
            || NetworkSankeyRequest.class.equals(Double.class)
            || NetworkSankeyRequest.class.equals(Boolean.class)
            || NetworkSankeyRequest.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((NetworkSankeyRequest.class.equals(Integer.class)
                        || NetworkSankeyRequest.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((NetworkSankeyRequest.class.equals(Float.class)
                        || NetworkSankeyRequest.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (NetworkSankeyRequest.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (NetworkSankeyRequest.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(NetworkSankeyRequest.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((NetworkSankeyRequest) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'NetworkSankeyRequest'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'NetworkSankeyRequest'", e);
      }

      // deserialize RumSankeyRequest
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (RumSankeyRequest.class.equals(Integer.class)
            || RumSankeyRequest.class.equals(Long.class)
            || RumSankeyRequest.class.equals(Float.class)
            || RumSankeyRequest.class.equals(Double.class)
            || RumSankeyRequest.class.equals(Boolean.class)
            || RumSankeyRequest.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((RumSankeyRequest.class.equals(Integer.class)
                        || RumSankeyRequest.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((RumSankeyRequest.class.equals(Float.class)
                        || RumSankeyRequest.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (RumSankeyRequest.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (RumSankeyRequest.class.equals(String.class) && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(RumSankeyRequest.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((RumSankeyRequest) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'RumSankeyRequest'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'RumSankeyRequest'", e);
      }

      SankeyRequest ret = new SankeyRequest();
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
    public SankeyRequest getNullValue(DeserializationContext ctxt) throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "SankeyRequest cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public SankeyRequest() {
    super("oneOf", Boolean.FALSE);
  }

  public SankeyRequest(NetworkSankeyRequest o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public SankeyRequest(RumSankeyRequest o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put("NetworkSankeyRequest", new GenericType<NetworkSankeyRequest>() {});
    schemas.put("RumSankeyRequest", new GenericType<RumSankeyRequest>() {});
    JSON.registerDescendants(SankeyRequest.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return SankeyRequest.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: NetworkSankeyRequest, RumSankeyRequest
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(NetworkSankeyRequest.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(RumSankeyRequest.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be NetworkSankeyRequest, RumSankeyRequest");
  }

  /**
   * Get the actual instance, which can be the following: NetworkSankeyRequest, RumSankeyRequest
   *
   * @return The actual instance (NetworkSankeyRequest, RumSankeyRequest)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `NetworkSankeyRequest`. If the actual instance is not
   * `NetworkSankeyRequest`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `NetworkSankeyRequest`
   * @throws ClassCastException if the instance is not `NetworkSankeyRequest`
   */
  public NetworkSankeyRequest getNetworkSankeyRequest() throws ClassCastException {
    return (NetworkSankeyRequest) super.getActualInstance();
  }

  /**
   * Get the actual instance of `RumSankeyRequest`. If the actual instance is not
   * `RumSankeyRequest`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `RumSankeyRequest`
   * @throws ClassCastException if the instance is not `RumSankeyRequest`
   */
  public RumSankeyRequest getRumSankeyRequest() throws ClassCastException {
    return (RumSankeyRequest) super.getActualInstance();
  }
}
