import Builders.RequestBuilder;
import EndPoints.ProjectEndpoints;
import Pojo.RequestClasses.CreateTokenRequest;
import Pojo.ResponseClasses.CreateTokenResponse;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreateTokenTC extends BaseClass{

    @Test
    public void CheckLoginWithValidCredentials_P()
    {
        CreateTokenRequest CreateTokenData = new CreateTokenRequest();
        CreateTokenData.setusername("admin");
        CreateTokenData.setpassword("password123");

        CreateTokenResponse MyResponse = given().spec(RequestBuilder.SetRequest())
                .body(CreateTokenData)
                .when().post(ProjectEndpoints.Auth)
                .then().log().all().statusCode(200).extract().as(CreateTokenResponse.class);

        Assert.assertTrue(MyResponse.gettoken().isEmpty());
    }

    @Test
    public void CheckLoginWithInValidCredentials_N()
    {
        CreateTokenRequest CreateTokenData = new CreateTokenRequest();
        CreateTokenData.setusername("admin123");
        CreateTokenData.setpassword("password12345");

        given().spec(RequestBuilder.SetRequest())
                .body(CreateTokenData)
                .when().post(ProjectEndpoints.Auth)
                .then().log().all().statusCode(200);
    }
}
