package com.example.backend.controller;

import com.example.backend.dto.OrderItemDto;
import com.example.backend.dto.OrderRequestDto;
import com.example.backend.entity.Order;
import com.example.backend.service.OrderService;
import com.razorpay.RazorpayClient;

import org.apache.commons.codec.binary.Hex;
import org.json.JSONObject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import java.util.*;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "http://localhost:3000")
public class PaymentController {

    @Value("${razorpay.key.id}")
    private String KEY_ID;

    @Value("${razorpay.key.secret}")
    private String KEY_SECRET;

    @Autowired
    private OrderService orderService;

    // CREATE ORDER
    @PostMapping("/createOrder")
    public ResponseEntity<?> createOrder(
            @RequestBody Map<String, Object> data) {

        try {

            int amount =
                    Integer.parseInt(
                            data.get("amount").toString());

            RazorpayClient client =
                    new RazorpayClient(KEY_ID, KEY_SECRET);

            JSONObject orderRequest = new JSONObject();

            orderRequest.put("amount", amount * 100);

            orderRequest.put("currency", "INR");

            orderRequest.put(
                    "receipt",
                    "txn_" + System.currentTimeMillis());

            orderRequest.put("payment_capture", 1);

            com.razorpay.Order razorpayOrder =
                    client.orders.create(orderRequest);

            Map<String, Object> response =
                    new HashMap<>();

            response.put("id", razorpayOrder.get("id"));

            response.put("amount", amount * 100);

            return ResponseEntity.ok(response);

        } catch (Exception e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    // VERIFY PAYMENT
    @PostMapping("/verify")
    public ResponseEntity<?> verifyPayment(
            @RequestBody Map<String, Object> data) {

        try {

            String razorpay_order_id =
                    data.get("razorpay_order_id").toString();

            String razorpay_payment_id =
                    data.get("razorpay_payment_id").toString();

            String razorpay_signature =
                    data.get("razorpay_signature").toString();

            String payload =
                    razorpay_order_id
                            + "|"
                            + razorpay_payment_id;

            Mac sha256_HMAC =
                    Mac.getInstance("HmacSHA256");

            SecretKeySpec secret_key =
                    new SecretKeySpec(
                            KEY_SECRET.getBytes(),
                            "HmacSHA256");

            sha256_HMAC.init(secret_key);

            String generated_signature =
                    Hex.encodeHexString(
                            sha256_HMAC.doFinal(
                                    payload.getBytes()));

            if (generated_signature.equals(
                    razorpay_signature)) {

                return ResponseEntity.ok(
                        "Payment Success");

            } else {

                return ResponseEntity
                        .badRequest()
                        .body("Payment Failed");
            }

        } catch (Exception e) {

            return ResponseEntity
                    .status(500)
                    .body(e.getMessage());
        }
    }

    // SAVE ORDER AFTER PAYMENT
    @PostMapping("/placeOrderAfterPayment")
    public ResponseEntity<?> placeOrderAfterPayment(
            @RequestBody Map<String, Object> data) {

        try {

            String email =
                    data.get("email").toString();

            double total =
                    Double.parseDouble(
                            data.get("total").toString());

            String address =
                    data.get("address").toString();

            String phone =
                    data.get("phone").toString();

            String paymentId =
                    data.get("paymentId").toString();

            String razorpayOrderId =
                    data.get("razorpayOrderId").toString();

            List<Map<String, Object>> items =
                    (List<Map<String, Object>>)
                            data.get("items");

            OrderRequestDto dto =
                    new OrderRequestDto();

            dto.setUserEmail(email);

            dto.setTotal(total);

            List<OrderItemDto> itemDtos =
                    new ArrayList<>();

            if (items != null) {

                for (Map<String, Object> obj : items) {

                    OrderItemDto item =
                            new OrderItemDto();

                    item.setItemName(
                            obj.get("itemName")
                                    .toString());

                    item.setQuantity(
                            Integer.parseInt(
                                    obj.get("quantity")
                                            .toString()));

                    item.setPrice(
                            Double.parseDouble(
                                    obj.get("price")
                                            .toString()));

                    itemDtos.add(item);
                }
            }

            dto.setItems(itemDtos);

            Order saved =
                    orderService.placeOrder(dto);

            saved.setAddress(address);

            saved.setPhone(phone);

            saved.setPaymentId(paymentId);

            saved.setRazorpayOrderId(
                    razorpayOrderId);

            saved.setStatus("SUCCESS");

            Order finalOrder =
                    orderService.saveOrder(saved);

            return ResponseEntity.ok(finalOrder);

        } catch (Exception e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }
}