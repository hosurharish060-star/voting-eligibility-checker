class Citizen {
    private String name;
    private int age;
    private boolean citizen;

    Citizen(String name, int age, boolean citizen) {
        this.name = name;
        this.age = age;
        this.citizen = citizen;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean isCitizen() {
        return citizen;
    }

    public boolean isEligible() {
        return age >= 18 && citizen;
    }

    public String getReason() {
        if (isEligible())
            return "-";

        if (age < 18 && !citizen)
            return "Under 18 and not a citizen";

        if (age < 18)
            return "Under 18";

        return "Not a citizen";
    }
}