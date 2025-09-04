package com.practice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashSet;
import java.util.Set;

@SpringBootApplication
public class PracticeApplication {

	public static void main(String[] args) {
		SpringApplication.run(PracticeApplication.class, args);
		System.out.println(lengthOfLongestSubstring("abcabcacns"));
		System.out.println(longestPalindrome("abba"));
	}

	public static int lengthOfLongestSubstring(String s) {
		Set<Character> chars = new HashSet<>();
		int left = 0;
		int maxLength = 0;
		int n = s.length();
		for(int right=0; right< n; right++) {
			char c = s.charAt(right);
			if (chars.contains(c)) {
				while(chars.contains(c)) {
					chars.remove(s.charAt(left));
					left++;
				}
				chars.add(c);
			} else {
				chars.add(c);
				maxLength = Math.max(maxLength, right - left +1);
			}
		}
		return maxLength;
	}

	public static String longestPalindrome(String s) {
		if(s.length() <=1) {
			return s;
		}
		String maxStr = s.substring(0, 1);
		for(int i=0; i< s.length() - 1; i++) {
			String odd = expandFromCenter(s, i, i);
			String even = expandFromCenter(s, i, i+1);
			if(odd.length() > maxStr.length()) {
				maxStr = odd;
			}
			if(even.length() > maxStr.length()) {
				maxStr = even;
			}
		}
		return maxStr;
	}

	private static String expandFromCenter(String s, int left, int right) {
		while(left >=0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
			left--;
			right++;
		}

		return s.substring(left + 1, right);
	}
}
