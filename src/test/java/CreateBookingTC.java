import EndPoints.ProjectEndpoints;
import Pojo.CommonClasses.bookingdates;
import Pojo.CommonClasses.RequestBodyClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreateBookingTC extends BaseClass {

    @Test
    public void CreateBookingWithValidData()
    {

        bookingdates bookingdates = new bookingdates();
        bookingdates.setCheckin("2005-05-05");
        bookingdates.setCheckout("2009-09-09");
        RequestBodyClass bookingData = new RequestBodyClass();

        bookingData.setFirstname("ahmed");
        bookingData.setLastname("hamdy");
        bookingData.setTotalprice(5000);
        bookingData.setDepositpaid(true);
        bookingData.setbookingdates(bookingdates);
        bookingData.setadditionalneeds("breakfast");

        given().log().all().header("Content-Type","application/json")
                .header("Accept","application/json")
                .body(bookingData)
                .when().post(ProjectEndpoints.Booking)
                .then().log().all().statusCode(200);
    }
}
