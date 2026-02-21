package com.exceptions;

public class AgeLimitException extends Exception{

    public AgeLimitException() {
        super("Не проходите по возрастному ограничению");
    }

}
