import EndPoints.ProjectEndpoints;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GetBookingIDsTC extends BaseClass{

    @Test
    public void CheckBookingIDsISObtained()
    {
        given().
                when().get(ProjectEndpoints.Booking)
                .then().log().all().statusCode(200);
    }
}
