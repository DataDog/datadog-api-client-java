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
@JsonDeserialize(using = GeomapBackendPointsRequest.GeomapBackendPointsRequestDeserializer.class)
@JsonSerialize(using = GeomapBackendPointsRequest.GeomapBackendPointsRequestSerializer.class)
public class GeomapBackendPointsRequest extends AbstractOpenApiSchema {
  private static final Logger log = Logger.getLogger(GeomapBackendPointsRequest.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class GeomapBackendPointsRequestSerializer
      extends StdSerializer<GeomapBackendPointsRequest> {
    public GeomapBackendPointsRequestSerializer(Class<GeomapBackendPointsRequest> t) {
      super(t);
    }

    public GeomapBackendPointsRequestSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        GeomapBackendPointsRequest value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class GeomapBackendPointsRequestDeserializer
      extends StdDeserializer<GeomapBackendPointsRequest> {
    public GeomapBackendPointsRequestDeserializer() {
      this(GeomapBackendPointsRequest.class);
    }

    public GeomapBackendPointsRequestDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public GeomapBackendPointsRequest deserialize(JsonParser jp, DeserializationContext ctxt)
        throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize GeomapBackendPointsRequestVariant1
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (GeomapBackendPointsRequestVariant1.class.equals(Integer.class)
            || GeomapBackendPointsRequestVariant1.class.equals(Long.class)
            || GeomapBackendPointsRequestVariant1.class.equals(Float.class)
            || GeomapBackendPointsRequestVariant1.class.equals(Double.class)
            || GeomapBackendPointsRequestVariant1.class.equals(Boolean.class)
            || GeomapBackendPointsRequestVariant1.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((GeomapBackendPointsRequestVariant1.class.equals(Integer.class)
                        || GeomapBackendPointsRequestVariant1.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((GeomapBackendPointsRequestVariant1.class.equals(Float.class)
                        || GeomapBackendPointsRequestVariant1.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (GeomapBackendPointsRequestVariant1.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (GeomapBackendPointsRequestVariant1.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(GeomapBackendPointsRequestVariant1.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((GeomapBackendPointsRequestVariant1) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'GeomapBackendPointsRequestVariant1'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'GeomapBackendPointsRequestVariant1'",
            e);
      }

      // deserialize GeomapBackendPointsRequestVariant2
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (GeomapBackendPointsRequestVariant2.class.equals(Integer.class)
            || GeomapBackendPointsRequestVariant2.class.equals(Long.class)
            || GeomapBackendPointsRequestVariant2.class.equals(Float.class)
            || GeomapBackendPointsRequestVariant2.class.equals(Double.class)
            || GeomapBackendPointsRequestVariant2.class.equals(Boolean.class)
            || GeomapBackendPointsRequestVariant2.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((GeomapBackendPointsRequestVariant2.class.equals(Integer.class)
                        || GeomapBackendPointsRequestVariant2.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((GeomapBackendPointsRequestVariant2.class.equals(Float.class)
                        || GeomapBackendPointsRequestVariant2.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (GeomapBackendPointsRequestVariant2.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (GeomapBackendPointsRequestVariant2.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(GeomapBackendPointsRequestVariant2.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((GeomapBackendPointsRequestVariant2) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'GeomapBackendPointsRequestVariant2'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'GeomapBackendPointsRequestVariant2'",
            e);
      }

      // deserialize GeomapBackendPointsRequestVariant3
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (GeomapBackendPointsRequestVariant3.class.equals(Integer.class)
            || GeomapBackendPointsRequestVariant3.class.equals(Long.class)
            || GeomapBackendPointsRequestVariant3.class.equals(Float.class)
            || GeomapBackendPointsRequestVariant3.class.equals(Double.class)
            || GeomapBackendPointsRequestVariant3.class.equals(Boolean.class)
            || GeomapBackendPointsRequestVariant3.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((GeomapBackendPointsRequestVariant3.class.equals(Integer.class)
                        || GeomapBackendPointsRequestVariant3.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((GeomapBackendPointsRequestVariant3.class.equals(Float.class)
                        || GeomapBackendPointsRequestVariant3.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (GeomapBackendPointsRequestVariant3.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (GeomapBackendPointsRequestVariant3.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(GeomapBackendPointsRequestVariant3.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((GeomapBackendPointsRequestVariant3) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'GeomapBackendPointsRequestVariant3'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'GeomapBackendPointsRequestVariant3'",
            e);
      }

      // deserialize GeomapBackendPointsRequestNetworkDevicesGeomap
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (GeomapBackendPointsRequestNetworkDevicesGeomap.class.equals(Integer.class)
            || GeomapBackendPointsRequestNetworkDevicesGeomap.class.equals(Long.class)
            || GeomapBackendPointsRequestNetworkDevicesGeomap.class.equals(Float.class)
            || GeomapBackendPointsRequestNetworkDevicesGeomap.class.equals(Double.class)
            || GeomapBackendPointsRequestNetworkDevicesGeomap.class.equals(Boolean.class)
            || GeomapBackendPointsRequestNetworkDevicesGeomap.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((GeomapBackendPointsRequestNetworkDevicesGeomap.class.equals(Integer.class)
                        || GeomapBackendPointsRequestNetworkDevicesGeomap.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((GeomapBackendPointsRequestNetworkDevicesGeomap.class.equals(Float.class)
                        || GeomapBackendPointsRequestNetworkDevicesGeomap.class.equals(
                            Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (GeomapBackendPointsRequestNetworkDevicesGeomap.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (GeomapBackendPointsRequestNetworkDevicesGeomap.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(GeomapBackendPointsRequestNetworkDevicesGeomap.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((GeomapBackendPointsRequestNetworkDevicesGeomap) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'GeomapBackendPointsRequestNetworkDevicesGeomap'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'GeomapBackendPointsRequestNetworkDevicesGeomap'",
            e);
      }

      // deserialize GeomapBackendPointsRequestDataProjection
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (GeomapBackendPointsRequestDataProjection.class.equals(Integer.class)
            || GeomapBackendPointsRequestDataProjection.class.equals(Long.class)
            || GeomapBackendPointsRequestDataProjection.class.equals(Float.class)
            || GeomapBackendPointsRequestDataProjection.class.equals(Double.class)
            || GeomapBackendPointsRequestDataProjection.class.equals(Boolean.class)
            || GeomapBackendPointsRequestDataProjection.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((GeomapBackendPointsRequestDataProjection.class.equals(Integer.class)
                        || GeomapBackendPointsRequestDataProjection.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((GeomapBackendPointsRequestDataProjection.class.equals(Float.class)
                        || GeomapBackendPointsRequestDataProjection.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (GeomapBackendPointsRequestDataProjection.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (GeomapBackendPointsRequestDataProjection.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(GeomapBackendPointsRequestDataProjection.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((GeomapBackendPointsRequestDataProjection) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER, "Input data matches schema 'GeomapBackendPointsRequestDataProjection'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'GeomapBackendPointsRequestDataProjection'",
            e);
      }

      GeomapBackendPointsRequest ret = new GeomapBackendPointsRequest();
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
    public GeomapBackendPointsRequest getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(ctxt.getParser(), "GeomapBackendPointsRequest cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public GeomapBackendPointsRequest() {
    super("oneOf", Boolean.FALSE);
  }

  public GeomapBackendPointsRequest(GeomapBackendPointsRequestVariant1 o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public GeomapBackendPointsRequest(GeomapBackendPointsRequestVariant2 o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public GeomapBackendPointsRequest(GeomapBackendPointsRequestVariant3 o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public GeomapBackendPointsRequest(GeomapBackendPointsRequestNetworkDevicesGeomap o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public GeomapBackendPointsRequest(GeomapBackendPointsRequestDataProjection o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "GeomapBackendPointsRequestVariant1",
        new GenericType<GeomapBackendPointsRequestVariant1>() {});
    schemas.put(
        "GeomapBackendPointsRequestVariant2",
        new GenericType<GeomapBackendPointsRequestVariant2>() {});
    schemas.put(
        "GeomapBackendPointsRequestVariant3",
        new GenericType<GeomapBackendPointsRequestVariant3>() {});
    schemas.put(
        "GeomapBackendPointsRequestNetworkDevicesGeomap",
        new GenericType<GeomapBackendPointsRequestNetworkDevicesGeomap>() {});
    schemas.put(
        "GeomapBackendPointsRequestDataProjection",
        new GenericType<GeomapBackendPointsRequestDataProjection>() {});
    JSON.registerDescendants(
        GeomapBackendPointsRequest.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return GeomapBackendPointsRequest.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: GeomapBackendPointsRequestVariant1,
   * GeomapBackendPointsRequestVariant2, GeomapBackendPointsRequestVariant3,
   * GeomapBackendPointsRequestNetworkDevicesGeomap, GeomapBackendPointsRequestDataProjection
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(
        GeomapBackendPointsRequestVariant1.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        GeomapBackendPointsRequestVariant2.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        GeomapBackendPointsRequestVariant3.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        GeomapBackendPointsRequestNetworkDevicesGeomap.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        GeomapBackendPointsRequestDataProjection.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be GeomapBackendPointsRequestVariant1,"
            + " GeomapBackendPointsRequestVariant2, GeomapBackendPointsRequestVariant3,"
            + " GeomapBackendPointsRequestNetworkDevicesGeomap,"
            + " GeomapBackendPointsRequestDataProjection");
  }

  /**
   * Get the actual instance, which can be the following: GeomapBackendPointsRequestVariant1,
   * GeomapBackendPointsRequestVariant2, GeomapBackendPointsRequestVariant3,
   * GeomapBackendPointsRequestNetworkDevicesGeomap, GeomapBackendPointsRequestDataProjection
   *
   * @return The actual instance (GeomapBackendPointsRequestVariant1,
   *     GeomapBackendPointsRequestVariant2, GeomapBackendPointsRequestVariant3,
   *     GeomapBackendPointsRequestNetworkDevicesGeomap, GeomapBackendPointsRequestDataProjection)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `GeomapBackendPointsRequestVariant1`. If the actual instance is not
   * `GeomapBackendPointsRequestVariant1`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `GeomapBackendPointsRequestVariant1`
   * @throws ClassCastException if the instance is not `GeomapBackendPointsRequestVariant1`
   */
  public GeomapBackendPointsRequestVariant1 getGeomapBackendPointsRequestVariant1()
      throws ClassCastException {
    return (GeomapBackendPointsRequestVariant1) super.getActualInstance();
  }

  /**
   * Get the actual instance of `GeomapBackendPointsRequestVariant2`. If the actual instance is not
   * `GeomapBackendPointsRequestVariant2`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `GeomapBackendPointsRequestVariant2`
   * @throws ClassCastException if the instance is not `GeomapBackendPointsRequestVariant2`
   */
  public GeomapBackendPointsRequestVariant2 getGeomapBackendPointsRequestVariant2()
      throws ClassCastException {
    return (GeomapBackendPointsRequestVariant2) super.getActualInstance();
  }

  /**
   * Get the actual instance of `GeomapBackendPointsRequestVariant3`. If the actual instance is not
   * `GeomapBackendPointsRequestVariant3`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `GeomapBackendPointsRequestVariant3`
   * @throws ClassCastException if the instance is not `GeomapBackendPointsRequestVariant3`
   */
  public GeomapBackendPointsRequestVariant3 getGeomapBackendPointsRequestVariant3()
      throws ClassCastException {
    return (GeomapBackendPointsRequestVariant3) super.getActualInstance();
  }

  /**
   * Get the actual instance of `GeomapBackendPointsRequestNetworkDevicesGeomap`. If the actual
   * instance is not `GeomapBackendPointsRequestNetworkDevicesGeomap`, the ClassCastException will
   * be thrown.
   *
   * @return The actual instance of `GeomapBackendPointsRequestNetworkDevicesGeomap`
   * @throws ClassCastException if the instance is not
   *     `GeomapBackendPointsRequestNetworkDevicesGeomap`
   */
  public GeomapBackendPointsRequestNetworkDevicesGeomap
      getGeomapBackendPointsRequestNetworkDevicesGeomap() throws ClassCastException {
    return (GeomapBackendPointsRequestNetworkDevicesGeomap) super.getActualInstance();
  }

  /**
   * Get the actual instance of `GeomapBackendPointsRequestDataProjection`. If the actual instance
   * is not `GeomapBackendPointsRequestDataProjection`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `GeomapBackendPointsRequestDataProjection`
   * @throws ClassCastException if the instance is not `GeomapBackendPointsRequestDataProjection`
   */
  public GeomapBackendPointsRequestDataProjection getGeomapBackendPointsRequestDataProjection()
      throws ClassCastException {
    return (GeomapBackendPointsRequestDataProjection) super.getActualInstance();
  }
}
