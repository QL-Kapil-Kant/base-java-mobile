package com.ql.base_java_mobile.constant;

import java.util.Map;

public class Constants {

    public static final Map<Integer, String> RESPONSE = Map.ofEntries(

            Map.entry(210, "Otp Generated Successfully"),
            Map.entry(211, "Otp Verified Successfully."),
            Map.entry(212,"Test Successful."),


            Map.entry(400, "Bad Request."),
            Map.entry(401, "Unauthorized Access."),
            Map.entry(402, "Payment Required."),
            Map.entry(403, "Forbidden Access (insufficient permissions)."),
            Map.entry(404, "Not Found."),

            Map.entry(410,"Invalid Otp."),
            Map.entry(411,"Contact Not Found."),
            Map.entry(412,"Otp Not Found."),


            Map.entry(452,"Bad Credentials."),
            Map.entry(453,"Method Not Allowed"),



            Map.entry(500, "Internal Server Error.")



    );

}
