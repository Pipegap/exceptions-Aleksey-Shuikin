package com.exceptions;

public class MyException extends Exception{

    public MyException(Throwable cause){
        super("Поймали стандартное исключение", cause);
    }

}
