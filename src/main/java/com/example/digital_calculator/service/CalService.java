package com.example.digital_calculator.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;


@Service
public class CalService {

    public int sum(int a, int b) {
        return a + b;
    }
    public int sub(int a, int b) {
        return a - b;
    }
    public int mul(int a, int b) {
        return a * b;
    }
    public ResponseEntity<String> div(int a, int b) {
        if (b == 0) {
            return ResponseEntity.badRequest().body("Division by zero");
        }
        double result = (double)a / b;
        return ResponseEntity.ok(String.valueOf(result));
    }
    public int modulo(int a, int b) {
        return a % b;
    }
    public double pow(double a,double b){
        return Math.pow(a,b);
    }
    public ResponseEntity<String> squareRoot(int a){
        if (a < 0){
            return ResponseEntity.
                    badRequest().
                    body("Negative values are not allowed");
        }
        double result =  Math.sqrt(a);
        return ResponseEntity.ok(String.valueOf(result));
    }
    public double percent(@RequestParam double a, @RequestParam int b){
        if(b == 0){
            throw new IllegalArgumentException("Divided By Zero");
        }
        return (a*100)/b;
    }
    public long factorial(@RequestParam long a){
        long fact = 1;
        for(int i=1;i<=a;i++){
            fact = fact * i;
        }
        return fact;
    }
    public int absValue(@RequestParam int a){
        return Math.abs(a);
    }
    public double cubeRoot(@RequestParam int a){
        return Math.cbrt(a);
    }
    public long square(long a){
        return a*a;
    }
    public long combination(long n,long r){
        if( n== 0 || r == 0 || r > n){
            throw new IllegalArgumentException("Invalid input");
        }
        return factorial(n) / (factorial(r) * factorial(n-r));
    }
    public long permutation(long n,long r){
        if( n == 0 || r == 0 || r > n){
            throw new IllegalArgumentException("Invalid input");
        }
        return factorial(n) / factorial(n-r);
    }
    public double discount(double a,long b){
        double dis =  (a * b) / 100;
        return a - dis;
    }
    public double gst(double a,long b){
        double gst =  (a * b) / 100;
        return a + gst;
    }
    public String prime(long a){
        if(a < 0){
            return "Not a prime number";
        }
        int count = 0;
        for(int i=1;i<=a;i++){
            if(a % i == 0){
                count++;
            }
            if(count > 2){
                return "Not Prime Number";
            }
        }

        return "Prime Number";
    }
    public long gcd(long a,long b){
        while(b!=0){
            long rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }
    public long lcm(long a,long b){
        long den = gcd(a,b);
        return Math.abs(a*b)/den;
    }
    public List<Long> fibonacci(int n){
        List<Long> list = new ArrayList<>();
        if(n == 0){
            return list;
        }
        long first = 0;
        list.add(first);
        if(n == 1){
            return list;
        }
        long second = 1;
        list.add(second);
        for(int i=3;i<=n;i++){
            long sum = first + second;
            first = second;
            second = sum;
            list.add(sum);
        }
        return list;
    }
    public boolean armstrong(int a){
        if(a<0){
            return false;
        }
        int copy = a;
        String s = String.valueOf(a);
        double sum = 0;
        int digit = s.length();
        while(a!=0){
            int rem = a % 10;
            sum = sum + pow(rem,digit);
            a = a/10;
        }
        return copy == sum;
    }
    public boolean palindrome(int a){
        if(a<0){
            return false;
        }
        String s = String.valueOf(a);
        int first = 0;
        int last = s.length()-1;
        while(last>first){
            if(s.charAt(first) != s.charAt(last)){
                return false;
            }
            first++;
            last--;
        }
        return true;
    }
//    public List<Long> primeFactor(long n){
//        List<Long> list = new ArrayList<>();
//        if(n == 0){
//            return list;
//        }
//        for(int i=2;i<=n/2;i++){
//            if(n%i==0){
//                String isPrime = prime(i);
//                if(isPrime == "Prime Number"){
//                    list.add((long)i);
//                }
//            }
//        }
//        return list;
//    }
    public boolean isPerfect(long a){
        int sum = 0;
        for(int i=1;i<=a/2;i++){
            if(a % i == 0){
                sum = sum + i;
            }
        }
        return sum == a;
    }
    public boolean isStrong(long a){
        long copy = a;
        long sum = 0;
        while(a != 0){
            long rem = a % 10;
            long last = factorial(rem);
            sum = sum + last;
            a = a/10;
        }
        return sum == copy;
    }
    public boolean isHashed(long a){
        long copy = a;
        long sum = 0;
        while(a != 0){
            long rem = a % 10;
            sum = sum + rem;
            a = a/10;
        }
        if(copy % sum == 0){
            return true;
        }
        return false;
    }
    public boolean isAutomorphic(long a){
        if(a < 0){
            return false;
        }
        long sqr = square(a);
        while(a!=0){
            long rem = sqr % 10;
            long last = a % 10;
            if(last != rem){
                return false;
            }
            sqr = sqr/10;
            a = a/10;
        }
        return true;
    }
    public boolean isNeon(long a){
        long copy = a;
        if(a < 0){
            return false;
        }
        long sqr = square(a);
        long sum = 0;
        while(sqr!=0){
            long rem = sqr % 10;
            sum = sum + rem;
            sqr = sqr/10;
        }
        return sum == copy;
    }
}
