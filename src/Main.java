//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Integer[] arr = {1,2,3,4,5};
    int result= maximum(arr);
    String result2 = printNumberInWord(3);
    double result3 = average(arr);


    System.out.println(result);
    System.out.println(result2);
    checkOddEven(5);
    System.out.println(result3);



}

public double average(Integer[] numList) {
    int sum = 0;

    for (int i = 0; i < numList.length; i++) {
        sum += numList[i];
    }

    return (double) sum / numList.length;
}


public void checkOddEven(int num) {
    if ((num % 2) == 0) {
        System.out.println("Even Number");
    } else {
        System.out.println("Odd Number");
    }
}


public String printNumberInWord(int num) {
    switch (num) {
        case 1: return "ONE";
        case 2: return "TWO";
        case 3: return "THREE";
        case 4: return "FOUR";
        case 5: return "FIVE";
        case 6: return "SIX";
        case 7: return "SEVEN";
        case 8: return "EIGHT";
        case 9: return "NINE";
        default: return "OTHER";
    }
}

public Integer maximum(Integer[] numList) {
    int maxnum = numList[0];

    for (int i=1; i < numList.length; i++){
      if(maxnum < numList[i]){
          maxnum = numList[i];
      };

    };

    return maxnum ;

}
