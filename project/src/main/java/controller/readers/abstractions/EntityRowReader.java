package controller.readers.abstractions;

import shared.entites.abstractions.Entity;

public interface EntityRowReader {
	Entity readRow(String row) throws Exception;
}
