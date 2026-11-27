package com.escola.exception.user.name;

public class InvalidNameSizeException
        extends RuntimeException{

    public InvalidNameSizeException(
            String messagem) {

        super(messagem);
    }
}
