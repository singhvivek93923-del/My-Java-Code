public class Main {
    public static void main(String[] args) {

        String s = "[ {id:1, tech:React}, {id:2, tech:Django}, {id:3, tech:Python} ]";

        s = s.replace("[", "").replace("]", "").replace("{", "").replace("}", "");

        String[] arr = s.split(",");

        int[] ids = new int[3];
        String[] tech = new String[3];

        int j = 0;

        for (int i = 0; i < arr.length; i += 2) {
            ids[j] = Integer.parseInt(arr[i].split(":")[1]);
            tech[j] = arr[i + 1].split(":")[1];
            j++;
        }

        for (int i = 0; i < ids.length; i++) {
            System.out.println(ids[i] + " " + tech[i]);
        }
    }
}