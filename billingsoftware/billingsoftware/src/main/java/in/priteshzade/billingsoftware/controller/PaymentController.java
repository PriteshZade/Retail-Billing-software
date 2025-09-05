package in.priteshzade.billingsoftware.controller;

import com.razorpay.RazorpayException;
import in.priteshzade.billingsoftware.io.OrderResponse;
import in.priteshzade.billingsoftware.io.PaymentRequest;
import in.priteshzade.billingsoftware.io.PaymentVerificationRequest;
import in.priteshzade.billingsoftware.io.RazorpayOrderResponse;
import in.priteshzade.billingsoftware.service.OrderService;
import in.priteshzade.billingsoftware.service.RazorpayService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final RazorpayService razorpayService;
    private final OrderService orderService;

    public PaymentController(RazorpayService razorpayService, OrderService orderService) {
        this.razorpayService = razorpayService;
        this.orderService = orderService;
    }
    @PostMapping("/create-order")
    @ResponseStatus(HttpStatus.CREATED)
    public RazorpayOrderResponse createRazorpayOrder(@RequestBody PaymentRequest request) throws RazorpayException {
        return razorpayService.createOrder(request.getAmount(), request.getCurrency());
    }

    @PostMapping("/verify")
    public OrderResponse verifyPayment(@RequestBody PaymentVerificationRequest request) {
        return orderService.verifyPayment(request);
    }
}
