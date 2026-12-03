//АВТОР: Вятчанин Дмитрий

package controller.builders;

import java.security.InvalidParameterException;
import java.time.LocalDate;

import shared.entites.Car;

public class CarBuilder {
	private int enginePower;
	private String model;
	private LocalDate releaseDate;
	
	public CarBuilder setEnginePower(int enginePower){

        this.enginePower = enginePower;

		if (enginePower <= 0)
			throw new InvalidParameterException("Мощность автомобиля должна быть больше нуля");

        return this;

    }

    public CarBuilder setModel(String model){

        this.model = model;

		if (model.isBlank())
			throw new InvalidParameterException("Номер машины не может быть пустой");

        return this;
    }

    public CarBuilder setReleaseDate(LocalDate releaseDate){

        this.releaseDate = releaseDate;
        
		if (releaseDate == null)
			throw new InvalidParameterException("Дата выпуска автомобиля не может быть пустой");

        return this;
    }
    
    public Car build() {
    	return new Car(enginePower, model, releaseDate);
    }
}
