package BookingApplication.payload;

public class BodyPayload {

    public static String bookingPayload() {
        return "{\n" +
                "    \"firstname\" : \"QA\",\n" +
                "    \"lastname\" : \"Test\",\n" +
                "    \"totalprice\" : 99,\n" +
                "    \"depositpaid\" : false,\n" +
                "    \"bookingdates\" : {\n" +
                "        \"checkin\" : \"2022-01-01\",\n" +
                "        \"checkout\" : \"2023-01-01\"\n" +
                "    },\n" +
                "    \"additionalneeds\" : \"Dinner\"\n" +
                "}";
    }

    public static String payload() {
        return "{" +
                "\"firstname\":\"QA\"," +
                "\"lastname\":\"Test\"," +
                "\"totalprice\":99," +
                "\"depositpaid\":false," +
                "\"bookingdates\":{" +
                "\"checkin\":\"2022-01-01\"," +
                "\"checkout\":\"2023-01-01\"" +
                "}," +
                "\"additionalneeds\":\"Dinner\"" +
                "}";
    }

    public static String updatedPayload() {
        return "{\n" +
                "    \"firstname\" : \"QA\",\n" +
                "    \"lastname\" : \"Test\",\n" +
                "    \"totalprice\" : 350,\n" +
                "    \"depositpaid\" : false,\n" +
                "    \"bookingdates\" : {\n" +
                "        \"checkin\" : \"2022-01-01\",\n" +
                "        \"checkout\" : \"2023-01-01\"\n" +
                "    },\n" +
                "    \"additionalneeds\" : \"Dinner\"\n" +
                "}";
    }

    public static String partiallyUpdatedPayload() {
        return "{\n" +
                "    \"depositpaid\" : true\n" +
                "}";
    }

    public static String tokenBody() {
        return "{\n" +
                "    \"username\" : \"admin\",\n" +
                "    \"password\" : \"password123\"\n" +
                "}";
    }


}
