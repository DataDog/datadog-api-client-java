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
    using =
        TopologyMapWidgetDefinitionRequests.TopologyMapWidgetDefinitionRequestsDeserializer.class)
@JsonSerialize(
    using = TopologyMapWidgetDefinitionRequests.TopologyMapWidgetDefinitionRequestsSerializer.class)
public class TopologyMapWidgetDefinitionRequests extends AbstractOpenApiSchema {
  private static final Logger log =
      Logger.getLogger(TopologyMapWidgetDefinitionRequests.class.getName());

  @JsonIgnore public boolean unparsed = false;

  public static class TopologyMapWidgetDefinitionRequestsSerializer
      extends StdSerializer<TopologyMapWidgetDefinitionRequests> {
    public TopologyMapWidgetDefinitionRequestsSerializer(
        Class<TopologyMapWidgetDefinitionRequests> t) {
      super(t);
    }

    public TopologyMapWidgetDefinitionRequestsSerializer() {
      this(null);
    }

    @Override
    public void serialize(
        TopologyMapWidgetDefinitionRequests value, JsonGenerator jgen, SerializerProvider provider)
        throws IOException, JsonProcessingException {
      jgen.writeObject(value.getActualInstance());
    }
  }

  public static class TopologyMapWidgetDefinitionRequestsDeserializer
      extends StdDeserializer<TopologyMapWidgetDefinitionRequests> {
    public TopologyMapWidgetDefinitionRequestsDeserializer() {
      this(TopologyMapWidgetDefinitionRequests.class);
    }

    public TopologyMapWidgetDefinitionRequestsDeserializer(Class<?> vc) {
      super(vc);
    }

    @Override
    public TopologyMapWidgetDefinitionRequests deserialize(
        JsonParser jp, DeserializationContext ctxt) throws IOException, JsonProcessingException {
      JsonNode tree = jp.readValueAsTree();
      Object deserialized = null;
      Object tmp = null;
      boolean typeCoercion = ctxt.isEnabled(MapperFeature.ALLOW_COERCION_OF_SCALARS);
      int match = 0;
      Object deserializedUnparsed = null;
      int matchUnparsed = 0;
      JsonToken token = tree.traverse(jp.getCodec()).nextToken();
      // deserialize ServiceMapTopologyRequestList
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (ServiceMapTopologyRequestList.class.equals(Integer.class)
            || ServiceMapTopologyRequestList.class.equals(Long.class)
            || ServiceMapTopologyRequestList.class.equals(Float.class)
            || ServiceMapTopologyRequestList.class.equals(Double.class)
            || ServiceMapTopologyRequestList.class.equals(Boolean.class)
            || ServiceMapTopologyRequestList.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((ServiceMapTopologyRequestList.class.equals(Integer.class)
                        || ServiceMapTopologyRequestList.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((ServiceMapTopologyRequestList.class.equals(Float.class)
                        || ServiceMapTopologyRequestList.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (ServiceMapTopologyRequestList.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (ServiceMapTopologyRequestList.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(ServiceMapTopologyRequestList.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((ServiceMapTopologyRequestList) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'ServiceMapTopologyRequestList'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(Level.FINER, "Input data does not match schema 'ServiceMapTopologyRequestList'", e);
      }

      // deserialize DataStreamsTopologyRequestList
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DataStreamsTopologyRequestList.class.equals(Integer.class)
            || DataStreamsTopologyRequestList.class.equals(Long.class)
            || DataStreamsTopologyRequestList.class.equals(Float.class)
            || DataStreamsTopologyRequestList.class.equals(Double.class)
            || DataStreamsTopologyRequestList.class.equals(Boolean.class)
            || DataStreamsTopologyRequestList.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DataStreamsTopologyRequestList.class.equals(Integer.class)
                        || DataStreamsTopologyRequestList.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DataStreamsTopologyRequestList.class.equals(Float.class)
                        || DataStreamsTopologyRequestList.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DataStreamsTopologyRequestList.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DataStreamsTopologyRequestList.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(DataStreamsTopologyRequestList.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DataStreamsTopologyRequestList) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'DataStreamsTopologyRequestList'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'DataStreamsTopologyRequestList'", e);
      }

      // deserialize NetworkPathTopologyRequestList
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (NetworkPathTopologyRequestList.class.equals(Integer.class)
            || NetworkPathTopologyRequestList.class.equals(Long.class)
            || NetworkPathTopologyRequestList.class.equals(Float.class)
            || NetworkPathTopologyRequestList.class.equals(Double.class)
            || NetworkPathTopologyRequestList.class.equals(Boolean.class)
            || NetworkPathTopologyRequestList.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((NetworkPathTopologyRequestList.class.equals(Integer.class)
                        || NetworkPathTopologyRequestList.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((NetworkPathTopologyRequestList.class.equals(Float.class)
                        || NetworkPathTopologyRequestList.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (NetworkPathTopologyRequestList.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (NetworkPathTopologyRequestList.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(NetworkPathTopologyRequestList.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((NetworkPathTopologyRequestList) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'NetworkPathTopologyRequestList'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER, "Input data does not match schema 'NetworkPathTopologyRequestList'", e);
      }

      // deserialize DataObservabilityLineageTopologyRequestList
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (DataObservabilityLineageTopologyRequestList.class.equals(Integer.class)
            || DataObservabilityLineageTopologyRequestList.class.equals(Long.class)
            || DataObservabilityLineageTopologyRequestList.class.equals(Float.class)
            || DataObservabilityLineageTopologyRequestList.class.equals(Double.class)
            || DataObservabilityLineageTopologyRequestList.class.equals(Boolean.class)
            || DataObservabilityLineageTopologyRequestList.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((DataObservabilityLineageTopologyRequestList.class.equals(Integer.class)
                        || DataObservabilityLineageTopologyRequestList.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((DataObservabilityLineageTopologyRequestList.class.equals(Float.class)
                        || DataObservabilityLineageTopologyRequestList.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (DataObservabilityLineageTopologyRequestList.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (DataObservabilityLineageTopologyRequestList.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp =
              tree.traverse(jp.getCodec())
                  .readValueAs(DataObservabilityLineageTopologyRequestList.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((DataObservabilityLineageTopologyRequestList) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(
              Level.FINER,
              "Input data matches schema 'DataObservabilityLineageTopologyRequestList'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'DataObservabilityLineageTopologyRequestList'",
            e);
      }

      // deserialize CustomTopologyMapTileDefRequestList
      try {
        boolean attemptParsing = true;
        // ensure that we respect type coercion as set on the client ObjectMapper
        if (CustomTopologyMapTileDefRequestList.class.equals(Integer.class)
            || CustomTopologyMapTileDefRequestList.class.equals(Long.class)
            || CustomTopologyMapTileDefRequestList.class.equals(Float.class)
            || CustomTopologyMapTileDefRequestList.class.equals(Double.class)
            || CustomTopologyMapTileDefRequestList.class.equals(Boolean.class)
            || CustomTopologyMapTileDefRequestList.class.equals(String.class)) {
          attemptParsing = typeCoercion;
          if (!attemptParsing) {
            attemptParsing |=
                ((CustomTopologyMapTileDefRequestList.class.equals(Integer.class)
                        || CustomTopologyMapTileDefRequestList.class.equals(Long.class))
                    && token == JsonToken.VALUE_NUMBER_INT);
            attemptParsing |=
                ((CustomTopologyMapTileDefRequestList.class.equals(Float.class)
                        || CustomTopologyMapTileDefRequestList.class.equals(Double.class))
                    && (token == JsonToken.VALUE_NUMBER_FLOAT
                        || token == JsonToken.VALUE_NUMBER_INT));
            attemptParsing |=
                (CustomTopologyMapTileDefRequestList.class.equals(Boolean.class)
                    && (token == JsonToken.VALUE_FALSE || token == JsonToken.VALUE_TRUE));
            attemptParsing |=
                (CustomTopologyMapTileDefRequestList.class.equals(String.class)
                    && token == JsonToken.VALUE_STRING);
          }
        }
        if (attemptParsing) {
          tmp = tree.traverse(jp.getCodec()).readValueAs(CustomTopologyMapTileDefRequestList.class);
          // TODO: there is no validation against JSON schema constraints
          // (min, max, enum, pattern...), this does not perform a strict JSON
          // validation, which means the 'match' count may be higher than it should be.
          if (!((CustomTopologyMapTileDefRequestList) tmp).unparsed) {
            deserialized = tmp;
            match++;
          }
          log.log(Level.FINER, "Input data matches schema 'CustomTopologyMapTileDefRequestList'");
        }
      } catch (Exception e) {
        // deserialization failed, continue
        log.log(
            Level.FINER,
            "Input data does not match schema 'CustomTopologyMapTileDefRequestList'",
            e);
      }

      TopologyMapWidgetDefinitionRequests ret = new TopologyMapWidgetDefinitionRequests();
      if (match == 1) {
        ret.setActualInstance(deserialized);
      } else if (match == 0 && matchUnparsed == 1) {
        ret.setActualInstance(deserializedUnparsed);
        ret.unparsed = true;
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
    public TopologyMapWidgetDefinitionRequests getNullValue(DeserializationContext ctxt)
        throws JsonMappingException {
      throw new JsonMappingException(
          ctxt.getParser(), "TopologyMapWidgetDefinitionRequests cannot be null");
    }
  }

  // store a list of schema names defined in oneOf
  public static final Map<String, GenericType> schemas = new HashMap<String, GenericType>();

  public TopologyMapWidgetDefinitionRequests() {
    super("oneOf", Boolean.FALSE);
  }

  public TopologyMapWidgetDefinitionRequests(ServiceMapTopologyRequestList o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public TopologyMapWidgetDefinitionRequests(DataStreamsTopologyRequestList o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public TopologyMapWidgetDefinitionRequests(NetworkPathTopologyRequestList o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public TopologyMapWidgetDefinitionRequests(DataObservabilityLineageTopologyRequestList o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  public TopologyMapWidgetDefinitionRequests(CustomTopologyMapTileDefRequestList o) {
    super("oneOf", Boolean.FALSE);
    setActualInstance(o);
  }

  static {
    schemas.put(
        "ServiceMapTopologyRequestList", new GenericType<ServiceMapTopologyRequestList>() {});
    schemas.put(
        "DataStreamsTopologyRequestList", new GenericType<DataStreamsTopologyRequestList>() {});
    schemas.put(
        "NetworkPathTopologyRequestList", new GenericType<NetworkPathTopologyRequestList>() {});
    schemas.put(
        "DataObservabilityLineageTopologyRequestList",
        new GenericType<DataObservabilityLineageTopologyRequestList>() {});
    schemas.put(
        "CustomTopologyMapTileDefRequestList",
        new GenericType<CustomTopologyMapTileDefRequestList>() {});
    JSON.registerDescendants(
        TopologyMapWidgetDefinitionRequests.class, Collections.unmodifiableMap(schemas));
  }

  @Override
  public Map<String, GenericType> getSchemas() {
    return TopologyMapWidgetDefinitionRequests.schemas;
  }

  /**
   * Set the instance that matches the oneOf child schema, check the instance parameter is valid
   * against the oneOf child schemas: ServiceMapTopologyRequestList, DataStreamsTopologyRequestList,
   * NetworkPathTopologyRequestList, DataObservabilityLineageTopologyRequestList,
   * CustomTopologyMapTileDefRequestList
   *
   * <p>It could be an instance of the 'oneOf' schemas. The oneOf child schemas may themselves be a
   * composed schema (allOf, anyOf, oneOf).
   */
  @Override
  public void setActualInstance(Object instance) {
    if (JSON.isInstanceOf(ServiceMapTopologyRequestList.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        DataStreamsTopologyRequestList.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        NetworkPathTopologyRequestList.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        DataObservabilityLineageTopologyRequestList.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    if (JSON.isInstanceOf(
        CustomTopologyMapTileDefRequestList.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }

    if (JSON.isInstanceOf(UnparsedObject.class, instance, new HashSet<Class<?>>())) {
      super.setActualInstance(instance);
      return;
    }
    throw new RuntimeException(
        "Invalid instance type. Must be ServiceMapTopologyRequestList,"
            + " DataStreamsTopologyRequestList, NetworkPathTopologyRequestList,"
            + " DataObservabilityLineageTopologyRequestList, CustomTopologyMapTileDefRequestList");
  }

  /**
   * Get the actual instance, which can be the following: ServiceMapTopologyRequestList,
   * DataStreamsTopologyRequestList, NetworkPathTopologyRequestList,
   * DataObservabilityLineageTopologyRequestList, CustomTopologyMapTileDefRequestList
   *
   * @return The actual instance (ServiceMapTopologyRequestList, DataStreamsTopologyRequestList,
   *     NetworkPathTopologyRequestList, DataObservabilityLineageTopologyRequestList,
   *     CustomTopologyMapTileDefRequestList)
   */
  @Override
  public Object getActualInstance() {
    return super.getActualInstance();
  }

  /**
   * Get the actual instance of `ServiceMapTopologyRequestList`. If the actual instance is not
   * `ServiceMapTopologyRequestList`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `ServiceMapTopologyRequestList`
   * @throws ClassCastException if the instance is not `ServiceMapTopologyRequestList`
   */
  public ServiceMapTopologyRequestList getServiceMapTopologyRequestList()
      throws ClassCastException {
    return (ServiceMapTopologyRequestList) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DataStreamsTopologyRequestList`. If the actual instance is not
   * `DataStreamsTopologyRequestList`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `DataStreamsTopologyRequestList`
   * @throws ClassCastException if the instance is not `DataStreamsTopologyRequestList`
   */
  public DataStreamsTopologyRequestList getDataStreamsTopologyRequestList()
      throws ClassCastException {
    return (DataStreamsTopologyRequestList) super.getActualInstance();
  }

  /**
   * Get the actual instance of `NetworkPathTopologyRequestList`. If the actual instance is not
   * `NetworkPathTopologyRequestList`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `NetworkPathTopologyRequestList`
   * @throws ClassCastException if the instance is not `NetworkPathTopologyRequestList`
   */
  public NetworkPathTopologyRequestList getNetworkPathTopologyRequestList()
      throws ClassCastException {
    return (NetworkPathTopologyRequestList) super.getActualInstance();
  }

  /**
   * Get the actual instance of `DataObservabilityLineageTopologyRequestList`. If the actual
   * instance is not `DataObservabilityLineageTopologyRequestList`, the ClassCastException will be
   * thrown.
   *
   * @return The actual instance of `DataObservabilityLineageTopologyRequestList`
   * @throws ClassCastException if the instance is not `DataObservabilityLineageTopologyRequestList`
   */
  public DataObservabilityLineageTopologyRequestList
      getDataObservabilityLineageTopologyRequestList() throws ClassCastException {
    return (DataObservabilityLineageTopologyRequestList) super.getActualInstance();
  }

  /**
   * Get the actual instance of `CustomTopologyMapTileDefRequestList`. If the actual instance is not
   * `CustomTopologyMapTileDefRequestList`, the ClassCastException will be thrown.
   *
   * @return The actual instance of `CustomTopologyMapTileDefRequestList`
   * @throws ClassCastException if the instance is not `CustomTopologyMapTileDefRequestList`
   */
  public CustomTopologyMapTileDefRequestList getCustomTopologyMapTileDefRequestList()
      throws ClassCastException {
    return (CustomTopologyMapTileDefRequestList) super.getActualInstance();
  }
}
