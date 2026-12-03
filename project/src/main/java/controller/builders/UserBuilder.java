//АВТОР: Вятчанин Дмитрий

package controller.builders;

import java.security.InvalidParameterException;

import shared.entites.User;

public class UserBuilder {
	private String name;
	private String password;
	private String email;
	private int age;
	
    public UserBuilder setName(String name) {

        this.name = name;

		if (name.isBlank())
			throw new InvalidParameterException("Имя пользователя не может быть пустым");

        return this;
    }

    public UserBuilder setPassword(String password) {

        this.password = password;

		if (password.isBlank())
			throw new InvalidParameterException("Пароль пользователя не может быть пустым");

        return this;
    }

    public UserBuilder setEmail(String email) {
        this.email = email;

		if (email.isBlank())
			throw new InvalidParameterException("Почта пользователя не может быть пустой");

        return this;
    }

    public UserBuilder setAge(int age){

        this.age = age;

		if (age < 18)
			throw new InvalidParameterException("Пользователь должен быть совершеннолетним");

        return this;
    }
    
    
    public User build() {
    	return new User(name, password, email, age);
    }
}
