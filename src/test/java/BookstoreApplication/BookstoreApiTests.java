package BookstoreApplication;

import BookstoreApplication.POJO.CreateTokenPOJO;
import BookstoreApplication.POJO.CreateUserPOJO;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class BookstoreApiTests {
    String accountParameter;
    String bookstoreParameter;
    String userParameter;
    String singleBookParameter;
    String multipleBooksParameter;
    String tokenParameter;
    String username;
    String password;
    String userID;
    String token;
    CreateUserPOJO createUserPOJO = new CreateUserPOJO();
    CreateTokenPOJO createTokenPOJO = new CreateTokenPOJO();


    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "https://demoqa.com";
        accountParameter = "Account/v1";
        bookstoreParameter = "Bookstore/v1";
        userParameter = "User";
        singleBookParameter = "Book";
        multipleBooksParameter = "Books";
        tokenParameter = "GenerateToken";

        username = "QATest1239";
        password = "Qwerty123!@#";
    }

    @Test
    public void getAllBooks() {
        given().log().all()
                .when()
                .get("/"+bookstoreParameter+"/"+multipleBooksParameter)
                .then().log().all()
                .assertThat().statusCode(200);
    }

    /*@Test
    public void createUser() {
        given().log().all()
                .header("Content-Type", "application/json")
                .body("{\n" +
                        "  \"userName\": \"QATest1234\",\n" +
                        "  \"password\": \"Qwerty123!@#\"\n" +
                        "}")
                .when()
                .post("/"+accountParameter+"/"+userParameter)
                .then().log().all()
                .assertThat().statusCode(201);
    }*/

    @Test(priority = 1)
    public void createUserWithPOJO() {
        createUserPOJO.setUserName("QATest1357");
        //createUserPOJO.setPassword(password);

        String response =
        given().log().all()
                .header("Content-Type", "application/json")
                .body(createUserPOJO)
                .when()
                .post("/"+accountParameter+"/"+userParameter)
                .then().log().all()
                .assertThat().statusCode(201)
                .extract().response().asString();

        JsonPath js = new JsonPath(response);
        userID = js.getString("userID");
    }

    public String createToken() {
        String tokenValue;
        createTokenPOJO.setUserName(username);
        createTokenPOJO.setPassword(password);

        String response =
        given().log().all()
                .header("Content-Type", "application/json")
                .body(createTokenPOJO)
                .when()
                .post("/"+accountParameter+"/"+tokenParameter)
                .then().log().all()
                .extract().response().asString();
        JsonPath js = new JsonPath(response);
        tokenValue = js.getString("token");

        return tokenValue;
    }

    @Test(priority = 2)
    public void getUser() {
        given().log().all()
                .header("Authorization", "Bearer " + createToken())
                .when()
                .get("/"+accountParameter+"/"+userParameter+"/"+userID)
                .then().log().all()
                .assertThat().statusCode(200);
    }


}
