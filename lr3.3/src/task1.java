import java.util.Scanner;
void main() {

    double[] newarr = {2, 5, -5, 7, 8, -2, 3, 0};
    double[] arr = new double[newarr.length];
    int[] arr3 = {2, 6, 2, -5, 0, 54, -4, 8, 0};
    int[] arr4 = new int[arr3.length];
    int[] arr5 = new int[arr3.length/2 + 1];
    int[] arr6 = new int[arr3.length/2];
    Integer[] arr7 = new Integer[arr3.length];
    double res = 0;
    int index = 0;
    int res1 = 1;

    System.out.println("Завдання 1");
    if (newarr != null) {
        System.out.println(newarr[0]);
    }
    else{
        System.out.println("Масив порожній");
    }
    System.out.println();

    System.out.println("Завдання 2");
    for (int i = 1;i < newarr.length - 1;i++){
        newarr[i] = Math.round((newarr[i] + newarr[i - 1]) / 2.0 * 100.0) / 100.0;
    }
    System.out.println(Arrays.toString(newarr));
    System.out.println();

    System.out.println("Завдання 3");
    double min = Arrays.stream(newarr).min().getAsDouble();
    System.out.println(min);
    for (int i = 0;i < newarr.length;i++){
        if (newarr[i]>0) {
            res = res + newarr[i];
        }
        else{
            break;
        }
    }
    System.out.println(Math.round(res * 100.0) / 100.0);
    for (double num1 : newarr) {
        if (num1 == 0) {
            arr[index++] = 0;
        }
    }
    for (double num1 : newarr) {
        if (num1 != 0) {
            arr[index++] = num1;
        }
    }
    System.out.println(Arrays.toString(arr));
    System.out.println();

    System.out.println("Завдання 4");
    int max = Arrays.stream(arr3).max().getAsInt();
    System.out.println(max);
    for (int i = 0; i < arr3.length; i++) {
        if (arr3[i] == 0){
            for (int j = i+1; j < arr3.length; j++) {
                if (arr3[j] == 0){
                    break;
                }else{
                    res1 = res1*arr3[j];
                }
            }
            break;
        }
    }
    System.out.println(res1);

    index = 0;
    for (int i = 0; i < arr3.length; i++) {
        if ((i % 2) == 0){
            arr4[index++]=arr3[i];
        }
    }
    for (int i = 0; i < arr3.length; i++) {
        if ((i % 2) != 0){
            arr4[index++]=arr3[i];
        }
    }
    System.out.println(Arrays.toString(arr4));
    System.out.println();

    res1 = 1;
    System.out.println("Завдання 5");
    for (int i = 0; i < arr3.length; i++) {
        if (arr3[i] > 0){
            res1 *= arr3[i];
        }
    }
    System.out.println(res1);
    res1 = 0;
    for (int i : arr3) {
        if (i > Arrays.stream(arr3).min().getAsInt()){
            res1 += i;
        }
        else{
            break;
        }
    }
    System.out.println(res1);
    index = 0;
    for (int i = 0; i < arr3.length; i++) {
        if ((i % 2) == 0){
            arr5[index++]=arr3[i];
        }
    }
    Arrays.sort(arr5);
    System.out.println(Arrays.toString(arr5));
    index = 0;
    for (int i = 0; i < arr3.length; i++) {
        if ((i % 2) != 0){
            arr6[index++]=arr3[i];
        }
    }
    Arrays.sort(arr6);
    System.out.println(Arrays.toString(arr6));
    System.out.println();

    System.out.println("Завдання 6");
    Scanner console = new Scanner(System.in);
    int start = -1, stop = -1;
    while (start < 0 || stop < 0 || start >= arr3.length || stop >= arr3.length) {
        System.out.println("Початок і кінець числом: (від 0 до " + (arr3.length - 1) + ")");
        start = console.nextInt();
        stop = console.nextInt();
    }
    res1 = stop - start;
    if (res1 < 0){
        res1 = res1 * -1;
    }
    System.out.println("У цьому діапазоні " + res1 + " елементів");

    res1 = 0;
    for (int i = 0; i < arr3.length; i++) {
        if (arr3[i] == Arrays.stream(arr3).max().getAsInt()){
            for (int j = i+1; j < arr3.length; j++) {
                res1 += arr3[j];
            }
        }
    }
    System.out.println(res1);

    index = 0;
    for (int i = 0; i < arr3.length; i++) {
        if (arr3[i] < 0){
            arr7[index++] = arr3[i] * -1;
        }
        else{
            arr7[index++] = arr3[i];
        }
    }
    Arrays.sort(arr7, Comparator.reverseOrder());
    System.out.println(Arrays.toString(arr7));
}
