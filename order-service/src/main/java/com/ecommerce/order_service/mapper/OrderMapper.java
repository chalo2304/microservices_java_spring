package com.ecommerce.order_service.mapper;

import com.ecommerce.order_service.dto.OrderLineItemsRequest;
import com.ecommerce.order_service.dto.OrderLineItemsResponse;
import com.ecommerce.order_service.dto.OrderRequest;
import com.ecommerce.order_service.dto.OrderResponse;
import com.ecommerce.order_service.model.Order;
import com.ecommerce.order_service.model.OrderLineItems;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    /*// 1. De Request a Entidad
    // Mapeamos explícitamente la lista porque los nombres no coinciden
    @Mapping(source = "orderLineItemsDtoList", target = "orderLineItemsList")
    Order toOrder(OrderRequest orderRequest);

    // Metodo auxiliar (MapStruct lo usa automáticamente para convertir cada ítem de la lista)
    // Aquí NO hace falta @Mapping porque los campos (sku, price, quantity) se llaman igual.
    OrderLineItems toOrderLineItems(OrderLineItemsRequest orderLineItemsRequest);


    // 2. De Entidad a Response
    // Mapeamos explícitamente la lista de vuelta
    @Mapping(source = "orderLineItemsList", target = "orderLineItemsDtoList")
    OrderResponse toOrderResponse(Order order);

    // Metodo auxiliar para la respuesta
    // Aquí NO hace falta @Mapping porque los campos (id, sku, price, quantity) se llaman igual.
    OrderLineItemsResponse toOrderLineItemsResponse(OrderLineItems orderLineItems);*/

    // 1. De Request a Entidad
    Order toOrder(OrderRequest orderRequest);

    // (MapStruct usará este método para convertir cada elemento de la lista del Request)
    OrderLineItems toOrderLineItems(OrderLineItemsRequest orderLineItemsRequest);


    // 2. De Entidad a Response
    OrderResponse toOrderResponse(Order order);

    // (MapStruct usará este método para convertir cada elemento de la lista hacia el Response)
    OrderLineItemsResponse toOrderLineItemsResponse(OrderLineItems orderLineItems);

}
