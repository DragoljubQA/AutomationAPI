package BookstoreApplication.POJO;

public class CreateUserPOJO {
    // Svaka POJO klasa je jedinstven body koji se salje u zahtevu
    // Svaki atribut tog body-a se upisuje i kreira geter i seter
    // Naziv varijable mora biti ISTI nazivu atributa u body-u

    // Ako je body:
    /*{
        "userName": "string",
        "password": "string"
    }*/
    // Onda String mora da ima naziv userName i password

    private String userName;
    private String password;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        if (password == null) password = "Qwerty123!@#";
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
