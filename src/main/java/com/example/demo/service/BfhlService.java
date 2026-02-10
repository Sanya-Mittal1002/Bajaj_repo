package com.example.demo.service;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class BfhlService {

    public List<Integer> fibonacci(int n) {
        List<Integer> res = new ArrayList<>();
        int a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            res.add(a);
            int c = a + b;
            a = b;
            b = c;
        }
        return res;
    }

    public List<Integer> prime(List<Integer> nums) {
        return nums.stream().filter(this::isPrime).toList();
    }

    private boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++)
            if (n % i == 0) return false;
        return true;
    }

    public int lcm(List<Integer> nums) {
        return nums.stream().reduce(this::lcmTwo).orElse(0);
    }

    private int lcmTwo(int a, int b) {
        return a * (b / hcfTwo(a, b));
    }

    public int hcf(List<Integer> nums) {
        return nums.stream().reduce(this::hcfTwo).orElse(0);
    }

    private int hcfTwo(int a, int b) {
        return b == 0 ? a : hcfTwo(b, a % b);
    }
}
