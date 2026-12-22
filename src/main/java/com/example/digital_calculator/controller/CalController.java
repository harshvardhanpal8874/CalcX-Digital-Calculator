package com.example.digital_calculator.controller;


import com.example.digital_calculator.service.CalService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/calculator")
@Tag(name = "Digital_Calculator",description = "add,subtract,multiply,divide,modulo,power,square Root")
public class CalController {

    private final CalService calService;
    public CalController(CalService calService) {
        this.calService = calService;
    }
    @GetMapping("/sum")
    public int sum(@RequestParam int a,@RequestParam int b){
        return calService.sum(a,b);
    }
    @GetMapping("/subtract")
    public int sub(@RequestParam int a,@RequestParam int b){
        return calService.sub(a,b);
    }
    @GetMapping("/multiply")
    public int mul(@RequestParam int a,@RequestParam int b){
        return calService.mul(a,b);
    }
    @GetMapping("/divide")
    public ResponseEntity<String> div(@RequestParam int a, @RequestParam int b){
        return calService.div(a,b);
    }
    @GetMapping("/modulo")
    public int modulo(@RequestParam int a,@RequestParam int b){
        return calService.modulo(a,b);
    }
    @GetMapping("/power")
    public double power(@RequestParam double a,@RequestParam double b){
        return calService.pow(a,b);
    }
    @GetMapping("/squareRoot")
    public ResponseEntity<String> squareRoot(@RequestParam int a){
        return calService.squareRoot(a);
    }
    @GetMapping("/percentage")
    public double percent(@RequestParam int a,@RequestParam int b){
        return calService.percent(a,b);
    }
    @GetMapping("/factorial")
    public long factorial(@RequestParam long a){
        return calService.factorial(a);
    }
    @GetMapping("/absValue")
    public int absValue(@RequestParam int a){
        return calService.absValue(a);
    }
    @GetMapping("/cubeRoot")
    public double cubeRoot(@RequestParam int a){
        return calService.cubeRoot(a);
    }
    @GetMapping("/square")
    public long square(@RequestParam long a){
        return calService.square(a);
    }
    @GetMapping("/permutation")
    public long permutation(@RequestParam long n,@RequestParam long r){
        return calService.permutation(n,r);
    }
    @GetMapping("/combination")
    public long combination(@RequestParam long n,@RequestParam long r){
        return calService.combination(n,r);
    }
    @GetMapping("/discount")
    public double discount(@RequestParam long a,@RequestParam long b){
        return calService.discount(a,b);
    }
    @GetMapping("/gst")
    public double gst(@RequestParam long a,@RequestParam long b){
        return calService.gst(a,b);
    }
    @GetMapping("/prime")
    public String isPrime(@RequestParam long a){
        return calService.prime(a);
    }
    @GetMapping("/gcd")
    public long gcd(long a,long b){
        return calService.gcd(a,b);
    }
    @GetMapping("/lcm")
    public long lcm(@RequestParam long a,@RequestParam long b){
        return calService.lcm(a,b);
    }
    @GetMapping("/fibonacci")
    public List<Long> fibonacci(int n){
        return calService.fibonacci(n);
    }
    @GetMapping("/armstrong")
    public boolean armstrong(int a){
        return calService.armstrong(a);
    }
    @GetMapping("/palindrome")
    public boolean palindrome(int a){
        return calService.palindrome(a);
    }
    @GetMapping("/perfectNumber")
    public boolean perfectNumber(long a){
        return calService.isPerfect(a);
    }
    @GetMapping("/strongNumber")
    public boolean strongNumber(long a){
        return calService.isStrong(a);
    }
    @GetMapping("/hashedNumber")
    public boolean hashedNumber(long a){
        return calService.isHashed(a);
    }
    @GetMapping("/automorphicNumber")
    public boolean automorphicNumber(long a){
        return calService.isAutomorphic(a);
    }
    @GetMapping("/neonNumber")
    public boolean neonNumber(long a){
        return calService.isNeon(a);
    }
}
