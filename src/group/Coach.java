package group;

public class Coach {

    //фамилия
    private String surname;
    //имя
    private String name;
    //отчество
    private String middleName;

    public Coach(String surname, String name, String middleName) {
        this.surname = surname;
        this.name = name;
        this.middleName = middleName;
    }

    public String getSurname() {
        return this.surname;
    }

    public String getName() {
        return this.name;
    }

    public String getMiddleName() {
        return this.middleName;
    }

    @Override
    public String toString() {
        return "Coach {" +
                "firstName= " + surname + '\'' +
                ", name= " + name + '\'' +
                ", middleName= " + middleName +
                "} ";
    }
}