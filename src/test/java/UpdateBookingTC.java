import EndPoints.ProjectEndpoints;
import Pojo.CommonClasses.RequestBodyClass;
import Pojo.CommonClasses.bookingdates;
import Pojo.RequestClasses.CreateTokenRequest;
import Pojo.ResponseClasses.CreateBookingResponse;
import Pojo.ResponseClasses.CreateTokenResponse;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UpdateBookingTC extends BaseClass{

    CreateTokenResponse MyResponse;
    CreateBookingResponse createResponse;
    @BeforeMethod
    public void SetUp_BeforeUpdateTestCases()
    {
        //Create Token Request
        CreateTokenRequest CreateTokenData = new CreateTokenRequest();
        CreateTokenData.setusername("admin");
        CreateTokenData.setpassword("password123");

         MyResponse = given().header("Content-Type","application/json")
                .body(CreateTokenData)
                .when().post(ProjectEndpoints.Auth)
                .then().log().all().statusCode(200).extract().as(CreateTokenResponse.class);

/// /////////////////////////////////////////////////

        //Create Booking Request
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

         createResponse= given().log().all().header("Content-Type","application/json")
                .header("Accept","application/json")
                .body(bookingData)
                .when().post(ProjectEndpoints.Booking)
                .then().log().all().statusCode(200).extract().as(CreateBookingResponse.class);
    }

    @Test
    public void UpdateBookingWithValidData()
    {
        bookingdates bookingdates = new bookingdates();
        bookingdates.setCheckin("2001-01-01");
        bookingdates.setCheckout("2004-04-04");
        RequestBodyClass bookingData = new RequestBodyClass();

        bookingData.setFirstname("ibrahim");
        bookingData.setLastname("adel");
        bookingData.setTotalprice(300);
        bookingData.setDepositpaid(false);
        bookingData.setbookingdates(bookingdates);
        bookingData.setadditionalneeds("dinner");

        given().header("Content-Type","application/json")
                .header("Accept","application/json")
                .header("Cookie","token="+MyResponse.gettoken())
                .body(bookingData)
                .when().put(ProjectEndpoints.Booking+"/"+createResponse.getBookingid())
                .then().log().all().statusCode(200);
    }
}
