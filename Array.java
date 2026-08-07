import java.util.*;

class Array {
  static Scanner sc = new Scanner(System.in);

  void insert(int arr[], int n) {
    System.out.print("enter number to be inserted:-");
    int num = sc.nextInt();
    System.out.print("enter index of element to be inserted:-");
    int index = sc.nextInt();
    for (int i = n - 1; i >= index; i--) {
      arr[i + 1] = arr[i];
    }
    arr[index] = num;
    for (int i = 0; i <= n; i++) {
      System.out.print(arr[i] + " ");
    }
  }

  void delete(int arr[], int n) {
    System.out.println("enter index of element to be deleted:-");
    int index = sc.nextInt();
    for (int i = index; i < n - 1; i++) {
      arr[i] = arr[i + 1];
    }
    for (int i = 0; i < n - 1; i++) {
      System.out.print(arr[i] + " ");
    }
  }

  void search(int arr[], int n) {
    System.out.println("enter the number to be searched");
    int num = sc.nextInt();
    int u = 0;
    for (int i = 0; i < n; i++) {
      if (arr[i] == num) {
        u = 1;
        System.out.println("element " + num + " is found at index " + i);
      }
    }
    if (u == 0) {
      System.out.println("element " + num + " not found");
    }
  }

  void duplicate(int arr[], int n) {
    int c = 0;
    for (int i = 0; i < n - 1; i++) {
      for (int j = i + 1; j < n; j++) {
        if (arr[i] == arr[j]) {
          c = 1;
          System.out.println(arr[i] + " is a duplicate element");
          break;
        }
      }
    }
    if (c == 0) {
      System.out.println("no duplicate elements");
    }
  }

  void addition(int arr[], int n) {
    System.out.println("enter elements of another array :- ");
    int brr[] = new int[n];
    for (int i = 0; i < n; i++) {
      brr[i] = sc.nextInt();
    }
    for (int i = 0; i < n; i++) {
      System.out.print(brr[i] + " ");
    }

    System.out.println("\nthe result of addition is:-");
    for (int i = 0; i < n; i++) {
      brr[i] = brr[i] + arr[i];
      System.out.print(brr[i] + " ");
    }
  }

  void maximum(int arr[], int n) {
    int max = arr[0];
    for (int i = 0; i < n; i++) {
      if (max <= arr[i])
        max = arr[i];
    }
    System.out.println("the maximum element is " + max);
  }

  void minimum(int arr[], int n) {
    int min = arr[0];
    for (int i = 0; i < n; i++) {
      if (min >= arr[i])
        min = arr[i];
    }
    System.out.println("the minimum element is " + min);
  }

  void SumAndProduct(int arr[], int n) {
    int total = 0, prod = 1;
    for (int i = 0; i < n; i++) {
      prod *= arr[i];
      total += arr[i];
    }
    System.out.println("the total of all element is " + total);
    System.out.println("the product of all element is " + prod);
  }

  void ascending(int arr[], int n) {
    for (int i = 0; i < n; i++) {
      for (int j = i + 1; j < n; j++) {
        if (arr[i] > arr[j]) {
          int t = arr[i];
          arr[i] = arr[j];
          arr[j] = t;
        }
      }
    }
    for (int i = 0; i < n; i++) {
      System.out.print(arr[i] + " ");
    }
  }

  void descending(int arr[], int n) {
    for (int i = 0; i < n; i++) {
      for (int j = i + 1; j < n; j++) {
        if (arr[i] < arr[j]) {
          int t = arr[i];
          arr[i] = arr[j];
          arr[j] = t;
        }
      }
    }
    for (int i = 0; i < n; i++) {
      System.out.print(arr[i] + " ");
    }
  }

  void reverse(int arr[], int n) {
    for (int i = 0; i < n / 2; i++) {
      int t = arr[i];
      arr[i] = arr[n - 1 - i];
      arr[n - 1 - i] = t;
    }
    for (int i = 0; i < n; i++) {
      System.out.print(arr[i] + " ");
    }
  }

  public static void main(String arg[]) {
    System.out.print("enter the size of array:-");
    int n = sc.nextInt();
    int arr[] = new int[n + 1];
    System.out.println("enter elements in array:-");
    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt();
    }
    for (int i = 0; i < n; i++) {
      System.out.print(arr[i] + " ");
    }
    Array ob = new Array();
    System.out.println(
        "\n1.insert an element\n2.delete an element\n3.search an element\n4.duplicate elements\n5.maximum element\n6.minimum element\n7.addition of two array\n8.sort in ascending order\n9.sort in descending order\n10.reverse array \n11.total of all elements\nenter your choice:-");
    int op = sc.nextInt();

    switch (op) {
      case 1:
        ob.insert(arr, n);
        break;
      case 2:
        ob.delete(arr, n);
        break;
      case 3:
        ob.search(arr, n);
        break;
      case 4:
        ob.duplicate(arr, n);
        break;
      case 5:
        ob.maximum(arr, n);
        break;
      case 6:
        ob.minimum(arr, n);
        break;
      case 7:
        ob.addition(arr, n);
        break;
      case 8:
        ob.ascending(arr, n);
        break;
      case 9:
        ob.descending(arr, n);
        break;
      case 10:
        ob.reverse(arr, n);
        break;
      case 11:
        ob.SumAndProduct(arr, n);
        break;

      default:
        System.out.println("invalid choice");
    }
  }
}
