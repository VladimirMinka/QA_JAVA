public final class Modification {
    private final String name = "Vladimir";
    private final int age = 43;
    private final String sex = "man";


    @Override
    public String toString() {
        return "Modification{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", sex='" + sex + '\'' +
                '}';
    }


    public static void main(String[] args) {
        Modification modification = new Modification();
        //modification.age = 45;
        System.out.println(modification);
    }
}
