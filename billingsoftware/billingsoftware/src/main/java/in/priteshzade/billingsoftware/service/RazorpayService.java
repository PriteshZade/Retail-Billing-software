package in.priteshzade.billingsoftware.service;

import com.razorpay.RazorpayException;
import in.priteshzade.billingsoftware.io.RazorpayOrderResponse;

public interface RazorpayService {

    RazorpayOrderResponse createOrder(Double amount, String currency) throws RazorpayException;
}
