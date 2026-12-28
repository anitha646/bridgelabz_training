import java.util.Arrays;
import java.util.Scanner;

public class NumberChecker {

    // Part 1 & 2 & 3: Digit count and digit array
    public static int countDigits(int number) {
        int n = Math.abs(number);
        if (n == 0) return 1;
        int count = 0;
        while (n > 0) {
            count++;
            n /= 10;
        }
        return count;
    }

    public static int[] getDigitsArray(int number) {
        int n = Math.abs(number);
        int count = countDigits(n);
        int[] digits = new int[count];
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = n % 10;
            n /= 10;
        }
        return digits;
    }

    // Part 1: Duck, Armstrong, Largest/2nd Largest, Smallest/2nd Smallest
    public static boolean isDuckNumber(int[] digits) {
        for (int digit : digits) {
            if (digit != 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean isArmstrongNumber(int number, int[] digits) {
        int power = digits.length;
        double sum = 0;
        for (int digit : digits) {
            sum += Math.pow(digit, power);
        }
        return (int) sum == number;
    }

    public static int[] findTwoLargest(int[] digits) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int digit : digits) {
            if (digit > largest) {
                secondLargest = largest;
                largest = digit;
            } else if (digit > secondLargest && digit != largest) {
                secondLargest = digit;
            }
        }
        return new int[]{largest, secondLargest};
    }

    public static int[] findTwoSmallest(int[] digits) {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        for (int digit : digits) {
            if (digit < smallest) {
                secondSmallest = smallest;
                smallest = digit;
            } else if (digit < secondSmallest && digit != smallest) {
                secondSmallest = digit;
            }
        }
        return new int[]{smallest, secondSmallest};
    }

    // Part 2: Sum of digits, Sum of squares, Harshad, Digit Frequency
    public static int sumOfDigits(int[] digits) {
        int sum = 0;
        for (int digit : digits) {
            sum += digit;
        }
        return sum;
    }

    public static double sumOfSquaresOfDigits(int[] digits) {
        double sum = 0;
        for (int digit : digits) {
            sum += Math.pow(digit, 2);
        }
        return sum;
    }

    public static boolean isHarshadNumber(int number, int[] digits) {
        int sum = sumOfDigits(digits);
        return sum != 0 && number % sum == 0;
    }

    public static int[][] digitFrequency(int[] digits) {
        int[] freq = new int[10];
        for (int digit : digits) {
            freq[digit]++;
        }
        int uniqueCount = 0;
        for (int f : freq) {
            if (f > 0) uniqueCount++;
        }
        int[][] result = new int[uniqueCount][2];
        int index = 0;
        for (int d = 0; d < 10; d++) {
            if (freq[d] > 0) {
                result[index][0] = d;
                result[index][1] = freq[d];
                index++;
            }
        }
        return result;
    }

    // Part 3: Reverse digits, Compare arrays, Palindrome
    public static int[] reverseDigits(int[] digits) {
        int[] reversed = new int[digits.length];
        for (int i = 0; i < digits.length; i++) {
            reversed[i] = digits[digits.length - 1 - i];
        }
        return reversed;
    }

    public static boolean areArraysEqual(int[] arr1, int[] arr2) {
        if (arr1.length != arr2.length) return false;
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) return false;
        }
        return true;
    }

    public static boolean isPalindrome(int[] digits) {
        int[] reversed = reverseDigits(digits);
        return areArraysEqual(digits, reversed);
    }

    // Part 4: Prime, Neon, Spy, Automorphic, Buzz
    public static boolean isPrime(int number) {
        if (number <= 1) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    public static boolean isNeonNumber(int number) {
        int square = number * number;
        int sum = 0;
        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }
        return sum == number;
    }

    public static boolean isSpyNumber(int number) {
        int[] digits = getDigitsArray(number);
        int sum = 0;
        int product = 1;
        for (int digit : digits) {
            sum += digit;
            product *= digit;
        }
        return sum == product;
    }

    public static boolean isAutomorphicNumber(int number) {
        long square = (long) number * number;
        return String.valueOf(square).endsWith(String.valueOf(number));
    }

    public static boolean isBuzzNumber(int number) {
        return number % 7 == 0 || Math.abs(number) % 10 == 7;
    }

    // Part 5: Factors, Greatest Factor, Sum/Product/Product of Cubes, Perfect/Abundant/Deficient/Strong
    public static int[] findFactors(int number) {
        int count = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) count++;
        }
        int[] factors = new int[count];
        int index = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index++] = i;
            }
        }
        return factors;
    }

    public static int findGreatestFactor(int[] factors) {
        int max = factors[0];
        for (int factor : factors) {
            if (factor > max) max = factor;
        }
        return max;
    }

    public static int sumOfFactors(int[] factors) {
        int sum = 0;
        for (int factor : factors) {
            sum += factor;
        }
        return sum;
    }

    public static long productOfFactors(int[] factors) {
        long product = 1;
        for (int factor : factors) {
            product *= factor;
        }
        return product;
    }

    public static double productOfCubeOfFactors(int[] factors) {
        double product = 1;
        for (int factor : factors) {
            product *= Math.pow(factor, 3);
        }
        return product;
    }

    public static boolean isPerfectNumber(int number) {
        if (number <= 1) return false;
        int[] factors = findFactors(number);
        int properDivisorsSum = sumOfFactors(factors) - number;
        return properDivisorsSum == number;
    }

    public static boolean isAbundantNumber(int number) {
        if (number <= 1) return false;
        int[] factors = findFactors(number);
        int properDivisorsSum = sumOfFactors(factors) - number;
        return properDivisorsSum > number;
    }

    public static boolean isDeficientNumber(int number) {
        if (number <= 0) return false;
        int[] factors = findFactors(number);
        int properDivisorsSum = sumOfFactors(factors) - number;
        return properDivisorsSum < number;
    }

    private static int factorial(int d) {
        int fact = 1;
        for (int i = 2; i <= d; i++) {
            fact *= i;
        }
        return fact;
    }

    public static boolean isStrongNumber(int number) {
        int[] digits = getDigitsArray(number);
        int sum = 0;
        for (int digit : digits) {
            sum += factorial(digit);
        }
        return sum == number;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer to analyze: ");
        int num = sc.nextInt();

        int[] digits = getDigitsArray(num);
        System.out.println("Digit Count: " + countDigits(num));
        System.out.println("Digits Array: " + Arrays.toString(digits));
        System.out.println("Reversed Digits: " + Arrays.toString(reverseDigits(digits)));
        System.out.println("Duck Number: " + isDuckNumber(digits));
        System.out.println("Armstrong Number: " + isArmstrongNumber(num, digits));
        System.out.println("Largest & 2nd Largest: " + Arrays.toString(findTwoLargest(digits)));
        System.out.println("Smallest & 2nd Smallest: " + Arrays.toString(findTwoSmallest(digits)));
        System.out.println("Sum of Digits: " + sumOfDigits(digits));
        System.out.println("Sum of Squares of Digits: " + sumOfSquaresOfDigits(digits));
        System.out.println("Harshad Number: " + isHarshadNumber(num, digits));

        System.out.println("Digit Frequencies (Digit | Count):");
        for (int[] row : digitFrequency(digits)) {
            System.out.println("  " + row[0] + " -> " + row[1]);
        }

        System.out.println("Palindrome Number: " + isPalindrome(digits));
        System.out.println("Prime Number: " + isPrime(num));
        System.out.println("Neon Number: " + isNeonNumber(num));
        System.out.println("Spy Number: " + isSpyNumber(num));
        System.out.println("Automorphic Number: " + isAutomorphicNumber(num));
        System.out.println("Buzz Number: " + isBuzzNumber(num));

        int[] factors = findFactors(num);
        System.out.println("Factors: " + Arrays.toString(factors));
        System.out.println("Greatest Factor: " + findGreatestFactor(factors));
        System.out.println("Sum of Factors: " + sumOfFactors(factors));
        System.out.println("Product of Factors: " + productOfFactors(factors));
        System.out.println("Product of Cubes of Factors: " + productOfCubeOfFactors(factors));
        System.out.println("Perfect Number: " + isPerfectNumber(num));
        System.out.println("Abundant Number: " + isAbundantNumber(num));
        System.out.println("Deficient Number: " + isDeficientNumber(num));
        System.out.println("Strong Number: " + isStrongNumber(num));

        sc.close();
    }
}
