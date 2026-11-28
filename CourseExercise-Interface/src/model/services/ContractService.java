package model.services;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import model.entities.Contract;
import model.entities.Installments;

public class ContractService {
	
	private OnlinePaymentService payment;
	
	public ContractService(OnlinePaymentService payment) {
		this.payment = payment;
	}


	public void processContract(Contract contract, int months) {	

		for(int i = 1; i <= months; i++) {
			
			LocalDate dueDate = contract.getDate().plusMonths(i);
			double monthValue = contract.getTotalValue() / months;
			double fee = payment.paymentFee(monthValue);
			double tax = payment.interest(monthValue + fee, i);
			double updatedInstallment = monthValue + fee + tax;
			
			contract.getInstallments().add(new Installments(dueDate, updatedInstallment));
		}
	}

}
