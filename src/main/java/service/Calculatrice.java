package service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

@WebService(endpointInterface = "service.ICalculatrice")
public class Calculatrice implements ICalculatrice {

    @Override
    @WebMethod
    public double somme(@WebParam(name="a") double a, @WebParam(name="b")double b)
    {
        return a + b;
    }
    @Override
    @WebMethod
    public double soustraction(@WebParam(name="a")double a, @WebParam(name="b")double b) {
        return a - b;
    }

    @Override
    @WebMethod
    public double multiplication(@WebParam(name="a")double a, @WebParam(name="b")double b) {
        return a * b;
    }

    @Override
    @WebMethod
    public double division(@WebParam(name="a")double a, @WebParam(name="b")double b) {
        if (b == 0) throw new IllegalArgumentException("Division par zéro !");
        return a / b;
    }

}

