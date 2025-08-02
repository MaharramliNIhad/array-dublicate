public class Main {
    public static void main(String[] args) {
        String[] arr = {"a", "b", "c", "d","b", "e", "f","a"};
        for (int i = 0; i < arr.length; i++) {
            int count=0;
            for (int j = 0; j < arr.length; j++) {

                if (arr[i].equals(arr[j])) {
                    count++;
                    if (count == 2) {
                        System.out.println(arr[i]);

                    }
                }

            }
        }



    }
}