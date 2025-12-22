package jpabook.jpashop.repository.order.simplequery;

import jpabook.jpashop.domain.Address;
import jpabook.jpashop.domain.Order;
import jpabook.jpashop.domain.OrderStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderSimpleQueryDto {
	private Long orderId;
	private String name;
	private LocalDateTime orderDate;
	private OrderStatus orderStatus;
	private Address address;

	public OrderSimpleQueryDto(Order order) {
		this.orderId = order.getId();
		this.name = order.getMember().getName();  // Lazy 초기화
		this.orderDate = order.getOrderDate();
		this.orderStatus = order.getStatus();
		this.address = order.getDelivery().getAddress();  // Lazy 초기화
	}

	public OrderSimpleQueryDto(Long orderId, String name, LocalDateTime orderDate, OrderStatus status, Address address) {
		this.orderId = orderId;
		this.name = name;  // Lazy 초기화
		this.orderDate = orderDate;
		this.orderStatus = status;
		this.address = address;  // Lazy 초기화
	}
}
