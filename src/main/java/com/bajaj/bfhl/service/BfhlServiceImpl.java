package com.bajaj.bfhl.service;

import com.bajaj.bfhl.dto.BfhlRequest;
import com.bajaj.bfhl.dto.BfhlResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of BfhlService.
 *
 * Business logic:
 * - Numbers (any token that is a valid integer) → split into even/odd lists (kept as strings)
 * - Alphabetic tokens (all chars are letters) → uppercased in the alphabets list
 * - Anything else → special_characters list
 * - sum  → sum of all numeric token values (as string)
 * - concat_string → collect every individual letter from every token (preserving order),
 *   reverse the full letter sequence, then apply alternating caps
 *   (index-0 = uppercase, index-1 = lowercase, index-2 = uppercase …)
 */
@Service
public class BfhlServiceImpl implements BfhlService {

    // ── Hardcoded user details (update before submission) ──────────────────────
    private static final String FULL_NAME = "rishi_saxena";
    private static final String DOB       = "05032005";          // ddmmyyyy
    private static final String EMAIL     = "rishisaxena2005@gmail.com";
    private static final String ROLL_NO   = "23070122181";
    // ──────────────────────────────────────────────────────────────────────────

    @Override
    public BfhlResponse processData(BfhlRequest request) {

        List<String> data = request.getData();

        List<String> evenNumbers      = new ArrayList<>();
        List<String> oddNumbers       = new ArrayList<>();
        List<String> alphabets        = new ArrayList<>();
        List<String> specialChars     = new ArrayList<>();
        long         numericSum       = 0;
        StringBuilder allLetters      = new StringBuilder(); // individual chars in order

        for (String token : data) {
            if (isNumeric(token)) {
                long value = Long.parseLong(token);
                numericSum += value;
                if (value % 2 == 0) {
                    evenNumbers.add(token);
                } else {
                    oddNumbers.add(token);
                }
            } else if (isAlphabetic(token)) {
                alphabets.add(token.toUpperCase());
                // collect individual letters for concat_string
                for (char c : token.toCharArray()) {
                    allLetters.append(c);
                }
            } else {
                // Mixed tokens (e.g. "a1", "!2") go to special_characters
                // Pure special-character tokens also land here
                specialChars.add(token);
                // Still collect any letters that may be inside mixed tokens
                for (char c : token.toCharArray()) {
                    if (Character.isLetter(c)) {
                        allLetters.append(c);
                    }
                }
            }
        }

        // Build concat_string: reverse the collected letter sequence, then alternate caps
        String reversed = allLetters.reverse().toString();
        StringBuilder concatString = new StringBuilder();
        int capsIndex = 0;
        for (char c : reversed.toCharArray()) {
            if (Character.isLetter(c)) {
                if (capsIndex % 2 == 0) {
                    concatString.append(Character.toUpperCase(c));
                } else {
                    concatString.append(Character.toLowerCase(c));
                }
                capsIndex++;
            } else {
                concatString.append(c); // keep non-letter chars as-is (safety)
            }
        }

        BfhlResponse response = new BfhlResponse();
        response.setSuccess(true);
        response.setUserId(FULL_NAME + "_" + DOB);
        response.setEmail(EMAIL);
        response.setRollNumber(ROLL_NO);
        response.setEvenNumbers(evenNumbers);
        response.setOddNumbers(oddNumbers);
        response.setAlphabets(alphabets);
        response.setSpecialCharacters(specialChars);
        response.setSum(String.valueOf(numericSum));
        response.setConcatString(concatString.toString());

        return response;
    }

    // ── Helpers ────────────────────────────────────────────────────────────────

    private boolean isNumeric(String token) {
        if (token == null || token.isEmpty()) return false;
        try {
            Long.parseLong(token);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isAlphabetic(String token) {
        if (token == null || token.isEmpty()) return false;
        for (char c : token.toCharArray()) {
            if (!Character.isLetter(c)) return false;
        }
        return true;
    }
}
