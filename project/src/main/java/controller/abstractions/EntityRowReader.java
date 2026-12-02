package controller.abstractions;

import shared.entites.abstractions.Entity;

public interface EntityRowReader<T extends Entity> {
	T readRow(String row);
	String getType();
}
