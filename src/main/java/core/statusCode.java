package core;

public enum statusCode
{

    success(201,"Request Succeeded"),
    BAD_REQUEST(400,"bad request");
    public final int code;
    public final String msg;
    statusCode(int code,String msg)
    {
        this.code = code;
        this.msg = msg;
    }






}
