package entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import entities.enums.OrderStatus;

public class Order {
	
	private LocalDateTime moment;
	private OrderStatus status;
	private List<OrderItem> orderItem  = new ArrayList();
	
	
	public Order(LocalDateTime moment, OrderStatus status) {
		this.moment = moment;
		this.status = status;
	}

	public LocalDateTime getMoment() {
		return moment;
	}

	public void setMoment(LocalDateTime moment) {
		this.moment = moment;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

	public List<OrderItem> getOrderItem() {
		return orderItem;
	}


	public void addItem(OrderItem item){
		orderItem.add(item);
	}
	
	public void removeItem(OrderItem item){
		orderItem.remove(item);
	}
	
	public double total() {
		Double total = 0.0; 
	   for(int i = 0; i <  orderItem.size(); i++) {
		   total += orderItem.get(i).subTotal();
	   }
	   return total;
	}
	
	
	
	
	
	

}
