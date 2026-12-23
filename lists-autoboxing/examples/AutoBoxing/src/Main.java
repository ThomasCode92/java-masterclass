public class Main {

    public static void main(String[] args) {

        Integer boxedInt = Integer.valueOf(10); // preferred, but unnecessary
        Integer deprecatedBoxedInt = new Integer(10); // deprecated since Java 9
        int unboxedInt = boxedInt.intValue(); // unnecessary

        // Automatic
        Integer autoBoxed = 15;
        int autoUnboxed = autoBoxed;
        System.out.println(autoBoxed.getClass().getName());
//        System.out.println(autoUnboxed.getClass().getName());

        Double resultBoxed = getLiteralDoublePrimitive();
        double resultUnboxed = getDoubleObject();
    }

    private static Double getDoubleObject() {
        return Double.valueOf(100.);
    }

    private static double getLiteralDoublePrimitive() {
        return 100.;
    }
}
