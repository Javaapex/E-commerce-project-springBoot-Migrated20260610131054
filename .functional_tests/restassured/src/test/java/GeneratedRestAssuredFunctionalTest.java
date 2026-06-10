import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;

class GeneratedRestAssuredFunctionalTest {
    @Test
    void functionalApiTest1() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .get("/admin/index")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest2() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .get("/admin/login")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest3() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .get("/admin/")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest4() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .get("/admin/categories")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest5() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .post("/admin/categories")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest6() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .post("/admin/categories/delete")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest7() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .post("/admin/categories/update")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest8() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .get("/admin/products")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest9() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .get("/admin/products/add")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest10() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .post("/admin/products/add")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest11() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .get("/admin/products/update/{id}")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest12() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .post("/admin/products/update/{id}")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest13() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .post("/admin/products/delete")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest14() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .post("/admin/products")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest15() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .get("/admin/customers")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest16() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .get("/admin/profileDisplay")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest17() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .post("/admin/updateuser")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest18() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .get("/403")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest19() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .get("/register")
        .then()
            .statusCode(200);
    }

    @Test
    void functionalApiTest20() {
        given()
            .baseUri("http://localhost:59902")
        .when()
            .get("/buy")
        .then()
            .statusCode(200);
    }
}
