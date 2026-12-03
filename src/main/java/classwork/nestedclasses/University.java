package classwork.nestedclasses;

public class University {

    private String name;

    University(String name) {
        this.name = name;
    }

    static class AdmissionRule {
        boolean canEnter(int age) {
            return age >= 17;
        }
    }

    public static void main(String[] args) {
        University.AdmissionRule admissionRule = new University.AdmissionRule();
        System.out.println(admissionRule.canEnter(17));
    }
}
