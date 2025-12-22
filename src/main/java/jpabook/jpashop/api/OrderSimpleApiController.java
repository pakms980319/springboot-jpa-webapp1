package jpabook.jpashop.api;

import jpabook.jpashop.domain.Order;
import jpabook.jpashop.repository.OrderRepository;
import jpabook.jpashop.repository.OrderSearch;
import jpabook.jpashop.repository.order.simplequery.OrderQuerySimpleRepository;
import jpabook.jpashop.repository.order.simplequery.OrderSimpleQueryDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

/**
 * xToOne 관계 (ManyToOne, OneToOne)
 * Order
 * Order -> Member
 * Order -> Delivery
 */
@RestController
@RequiredArgsConstructor
public class OrderSimpleApiController {
	private final OrderRepository orderRepository;
	private final OrderQuerySimpleRepository orderQuerySimpleRepository;

	@GetMapping("/api/v1/simple-orders")
	public List<Order> ordersV1() {
		List<Order> all = orderRepository.findAllByString(new OrderSearch());
		for (Order order : all) {
			// Lazy 강제 초기화
			order.getMember().getName();
			order.getDelivery().getAddress();
		}
		return all;
	}

	@GetMapping("/api/v2/simple-orders")
	public List<OrderSimpleQueryDto> ordersV2() {
		// 여전히 N + 1 문제 발생중
		List<Order> orders = orderRepository.findAllByString(new OrderSearch());
		return orders.stream()
		             .map(OrderSimpleQueryDto::new)
		             .collect(Collectors.toList());
	}

	@GetMapping("/api/v3/simple-orders")
	public List<OrderSimpleQueryDto> ordersV3() {
		List<Order> orders = orderRepository.findAllWithMemberDelivery();
		return orders.stream()
		             .map(OrderSimpleQueryDto::new)
		             .collect(Collectors.toList());
	}

	@GetMapping("/api/v4/simple-orders")
	public List<OrderSimpleQueryDto> ordersV4() {
		List<OrderSimpleQueryDto> orderDtos = orderQuerySimpleRepository.findOrderDtos();

		return orderDtos;
	}
}
