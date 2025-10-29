package com.example.wechat.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import java.security.MessageDigest;
import java.util.Arrays;

@RestController
@RequestMapping("/wechat")
public class WeChatController {

    @Value("${wechat.token}")
    private String token;

    /**
     * WeChat will send a GET request to verify the URL.
     * If valid, we must echo back echostr.
     */
    @GetMapping
    public String verifyWeChatURL(
            @RequestParam("signature") String signature,
            @RequestParam("timestamp") String timestamp,
            @RequestParam("nonce") String nonce,
            @RequestParam("echostr") String echostr) {

        try {
            String[] arr = new String[]{token, timestamp, nonce};
            Arrays.sort(arr);
            StringBuilder content = new StringBuilder();
            for (String s : arr) content.append(s);

            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] digest = md.digest(content.toString().getBytes());
            String tmpStr = bytesToHex(digest);

            if (tmpStr.equalsIgnoreCase(signature)) {
                return echostr; // Verification success
            } else {
                return "Invalid signature";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Error verifying request";
        }
    }

    private static String bytesToHex(byte[] byteArray) {
        StringBuilder hexStr = new StringBuilder();
        for (byte b : byteArray) {
            String shaHex = Integer.toHexString(b & 0xFF);
            if (shaHex.length() < 2) hexStr.append(0);
            hexStr.append(shaHex);
        }
        return hexStr.toString();
    }

    // Optional: POST handler for receiving messages
    @PostMapping
    public String receiveMessage(@RequestBody String requestBody) {
        // You can log or parse XML from requestBody here
        System.out.println("Received WeChat message:\n" + requestBody);
        return "success";
    }
}
