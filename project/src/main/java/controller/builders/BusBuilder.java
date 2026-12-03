//АВТОР: Вятчанин Дмитрий

package controller.builders;

import java.security.InvalidParameterException;

import shared.entites.Bus;

public class BusBuilder {
	private int number;
    private String model;
    private int mileage;
     
	public BusBuilder setNumber(int number) { 
		this.number = number;

		if (number <= 0)
			throw new InvalidParameterException("Номер автобуса должен быть больше нуля");

		return this; 
	}
	
	public BusBuilder setModel(String model) { 
		this.model = model;

		if (model.isBlank())
			throw new InvalidParameterException("Модель автобуса не может быть пустой");

		return this; 
	}
	
	
	public BusBuilder setMileAge(int mileage) { 

		this.mileage = mileage;

		if (mileage <= 0)
			throw new InvalidParameterException("Пробег автобуса должен быть больше нуля");

		return this; 
	}	
	
	public Bus build() {
		return new Bus(number, model, mileage);
	}
}
