package main.java.network;

import java.io.Serializable;
import java.util.*;

import main.java.model.*;

public class Response implements Serializable {
    public boolean success;
    public String message;
    public Object data;

    public Response(boolean success, String message, Object data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }
}
