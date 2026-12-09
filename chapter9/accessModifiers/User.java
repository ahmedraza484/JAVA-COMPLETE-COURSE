package chapter9.accessModifiers;

class User {
    private String password = "hudjjd";

    protected String userToken = "userToken";

    void privatePassword() {
        System.out.println(password);
    }

}

class Main {
    public static void main(String[] args) {
        User user = new User();
        System.out.println(user.password); // THIS IS HAPPENING BECUASE OF PRIVATE ACCESS MODIFIER
        System.out.println(user.userToken);
    }
}