package dk.easv.exercise431.bll;

public class DateProcessorResponsible {

    public String processData(String name, String ageText){
        if (name == null || name.isBlank()) {
            return "Name cannot be empty.";
        }

        int age;
        try {
            age = Integer.parseInt(ageText);
        } catch (NumberFormatException e) {
            return "Age must be a number.";
        }

        if (age <= 0) {
            return "Age must be a positive number.";
        }
                else if (age < 21) {
            return "Hello " + name + ", your age is " + age + ", and is invalid!";
        }

        return "Hello " + name + ", your age is " + age + " and is valid!";
    }
}

