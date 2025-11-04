import java.util.Random;
void main() {
    Random rnd = new Random();
    int res = 0;
    int[] arr = new int[100];
    for (int i = 0; i < arr.length;i++){
        arr[i] = rnd.nextInt(101) - 50;
    }
    System.out.println(Arrays.toString(arr));
    for (int i = 0; i < arr.length - 1;i++){
        if ((arr[i] >= 0 && arr[i + 1] >= 0) || (arr[i] < 0 && arr[i + 1] < 0)){
            res++;
        }
    }
    System.out.print(res);
}