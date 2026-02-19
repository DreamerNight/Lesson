public class Lesson_2 {
    public static void main(String[] args) {
        System.out.println(" Задание 1");
        printThreeWords();

        System.out.println("\n Задание 2");
        checkSumSign();

        System.out.println("\n Задание 3");
        printColor();

        System.out.println("\n Задание 4");
        compareNumbers();

        System.out.println("\n Задание 5");
        System.out.println("2 и 9: " + isSumInRange(2, 9));  
        System.out.println("12 и 2: " + isSumInRange(12, 2)); 
        System.out.println("19 и 2: " + isSumInRange(19, 2));  
        System.out.println("2 и 2: " + isSumInRange(2, 2));    

        System.out.println("\n Задание 6");
        printSign(10);
        printSign(-5);
        printSign(0);

        System.out.println("\n Задание 7");
        System.out.println("-5 отрицательное? " + isNegative(-5)); 
        System.out.println("2 отрицательное? " + isNegative(2));   
        System.out.println("0 отрицательное? " + isNegative(0));   

        System.out.println("\n Задание 8");
        printStringMultipleTimes("Тест", 5);

        System.out.println("\n Задание 9");
        System.out.println("2000 високосный? " + isLeapYear(2000)); 
        System.out.println("2011 високосный? " + isLeapYear(2011)); 
        System.out.println("2020 високосный? " + isLeapYear(2020)); 
        System.out.println("1900 високосный? " + isLeapYear(1900));

        System.out.println("\n Задание 10");
        int[] binaryArray = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        System.out.print("Исходный массив: [");
        for (int i = 0; i < binaryArray.length; i++) {
            System.out.print(binaryArray[i]);
            if (i < binaryArray.length - 1) System.out.print(", ");
        }
        System.out.println("]");
        invertArray(binaryArray);
        System.out.print("После замены:   [");
        for (int i = 0; i < binaryArray.length; i++) {
            System.out.print(binaryArray[i]);
            if (i < binaryArray.length - 1) System.out.print(", ");
        }
        System.out.println("]");

       System.out.println("\n Задание 11");
        int[] filledArray = fillArrayWithNumbers(100);
        System.out.println("Массив от 1 до 100 (первые 10 элементов):");
        System.out.print("[");
        for (int i = 0; i < 10; i++) {
            System.out.print(filledArray[i]);
            if (i < 9) System.out.print(", ");
        }
        System.out.println("]");

        System.out.println("\n Задание 12");
        int[] numbers = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        System.out.print("Исходный массив: ["); 
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) System.out.print(", ");
        }
        System.out.println("]");
        multiplyLessThanSix(numbers);
        System.out.print("После умножения (<6 на 2): [");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) System.out.print(", ");
        }
        System.out.println("]");

        System.out.println("\n Задание 13");
        int[][] squareMatrix = createSquareMatrix(5);
        System.out.println("Квадратная матрица 5x5 с единицами на диагоналях:");
        for (int i = 0; i < squareMatrix.length; i++) {
            for (int j = 0; j < squareMatrix[i].length; j++) {
                System.out.print(squareMatrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\n Задание 14");
        int[] customArray = createArray(5, 6);
        System.out.print("Массив длины 5, заполненный 6: [");
        for (int i = 0; i < customArray.length; i++) {
            System.out.print(customArray[i]);
            if (i < customArray.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }


    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }


    public static void checkSumSign() {
        int a = 15;
        int b = -5;
        int sum = a + b;
        if (sum >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }


    public static void printColor() {
        int value = 50; 
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value <= 100) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
    }


    public static void compareNumbers() {
        int a = 11;
        int b = 4;
        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }


    public static boolean isSumInRange(int a, int b) {
        int sum = a + b;
        return sum >= 10 && sum <= 20;
    }


    public static void printSign(int number) {
        if (number >= 0) {
            System.out.println(number + " — положительное");
        } else {
            System.out.println(number + " — отрицательное");
        }
    }


    public static boolean isNegative(int number) {
        return number < 0;
    }


    public static void printStringMultipleTimes(String str, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println(str);
        }
    }


    public static boolean isLeapYear(int year) {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }


    public static void invertArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (arr[i] == 0) ? 1 : 0;
        }
    }


    public static int[] fillArrayWithNumbers(int len) {
        int[] arr = new int[len];
        for (int i = 0; i < len; i++) {
            arr[i] = i + 1;
        }
        return arr;
    }


    public static void multiplyLessThanSix(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] *= 2;
            }
        }
    }


    public static int[][] createSquareMatrix(int size) {
        int[][] matrix = new int[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (i == j || i + j == size - 1) {
                    matrix[i][j] = 1;
                }
            }
        }
        return matrix;
    }


    public static int[] createArray(int len, int initialValue) {
        int[] arr = new int[len];
        for (int i = 0; i < len; i++) {
            arr[i] = initialValue;
        }
        return arr;
    }
}