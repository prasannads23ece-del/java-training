


class stringcase{
    public static void main(String[] args) {
        String a = "";
        String ra = new String("rakesh ECE");
        System.out.println(ra);
        System.out.println(ra.length());
        System.out.println(a.isEmpty());
        System.out.println(ra.isBlank());

        //comparison
        System.out.println(ra.equals("rakesh ECE"));
        System.out.println(ra.equalsIgnoreCase("rakesh ECE"));
        System.out.println(ra.compareTo(a));
        System.out.println(ra.contains(" "));

        //Extraction
        System.out.println(ra.charAt(6));
        System.out.println(ra.substring(0, 5));
        System.out.println(ra.indexOf("k"));
        System.out.println(ra.lastIndexOf("v"));

    }
}