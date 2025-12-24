//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //1ое задание

    int[] numbersArr = new int[3];
    for (int i = 0; i < numbersArr.length; i++) {
        numbersArr[i] = i + 1;
    }
    System.out.println(Arrays.toString(numbersArr));


    double[] doubleArr = {1.57, 7.654, 9.98};
    System.out.println(Arrays.toString(doubleArr));


    String[] stringArray = new String[5];
    for (int i = 0; i < stringArray.length; i++) {
        Scanner stringScan = new Scanner(System.in);
        System.out.println("Введите слово №" + (i + 1));
        String c = stringScan.nextLine();
        stringArray[i] = c;
    }
    System.out.println(Arrays.toString(stringArray));


    //Задание 2

    for (int index = 0; index < numbersArr.length; index++) {
        if (index == numbersArr.length - 1) {
            System.out.println(numbersArr[index]);
            break;
        }
        System.out.print(numbersArr[index] + ", ");
    }


    for (int index = 0; index < doubleArr.length; index++) {
        if (index == doubleArr.length - 1) {
            System.out.println(doubleArr[index]);
            break;
        }
        System.out.print(doubleArr[index] + ", ");
    }


    for (int index = 0; index < stringArray.length; index++) {
        if (index == stringArray.length - 1) {
            System.out.println(stringArray[index]);
            break;
        }
        System.out.print(stringArray[index] + ", ");
    }


    // Задание 3


    for (int index = 0; index < numbersArr.length; index++) {
        int len = numbersArr.length - 1 - index;
        if (index == numbersArr.length - 1) {
            System.out.println(numbersArr[len]);
            break;
        }
        System.out.print(numbersArr[len] + ", ");
    }


    for (int index = 0; index < doubleArr.length; index++) {
        int len = doubleArr.length - 1 - index;
        if (index == doubleArr.length - 1) {
            System.out.println(doubleArr[len]);
            break;
        }
        System.out.print(doubleArr[len] + ", ");
    }


    for (int index = 0; index < stringArray.length; index++) {
        int len = stringArray.length - 1 - index;
        if (index == stringArray.length - 1) {
            System.out.println(stringArray[len]);
            break;
        }
        System.out.print(stringArray[len] + ", ");
    }


    //задание 4

    for (int i = 0; i < numbersArr.length; i++) {
        if (numbersArr[i] % 2 != 0) {
            numbersArr[i] += 1;
        }
    }
    System.out.println(Arrays.toString(numbersArr));


}

