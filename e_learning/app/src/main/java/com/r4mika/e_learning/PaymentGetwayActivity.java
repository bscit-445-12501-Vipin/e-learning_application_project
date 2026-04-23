package com.r4mika.e_learning;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.razorpay.Checkout;
import com.razorpay.PaymentResultListener;
import com.r4mika.e_learning.databinding.ActivityPaymentgetwayBinding;
import org.json.JSONObject;
import java.util.HashMap;
import java.util.Map;

public class PaymentGetwayActivity extends AppCompatActivity implements PaymentResultListener {

    private long price;
    ActivityPaymentgetwayBinding binding;
    DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPaymentgetwayBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        price = getIntent().getLongExtra("price", 0);
        binding.coursePrice.setText(price + ".0");

        // Initialize Firebase Database Reference
        databaseReference = FirebaseDatabase.getInstance().getReference("Payments");

        // Initialize Razorpay
        Checkout.preload(this);

        // Set click listener for Pay Now button
        binding.btnPay.setOnClickListener(v -> openCheckout());
    }

    private void openCheckout() {
        Checkout checkout = new Checkout();
        checkout.setKeyID("rzp_test_CrbDsalYjYvbmm");  // Your Razorpay Test Key

        try {
            JSONObject options = new JSONObject();
            options.put("name", "Career Vision");
            options.put("description", "Batch Payment");
            options.put("currency", "INR");
            options.put("amount", price * 100);  // Convert rupees to paise

            JSONObject prefill = new JSONObject();
            prefill.put("contact", "8210091029");
            prefill.put("email", "sourav13112005noawan@gmail.com");
            options.put("prefill", prefill);

            checkout.open(this, options);
        } catch (Exception e) {
            Toast.makeText(this, "Payment Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onPaymentSuccess(String razorpayPaymentID) {
        Toast.makeText(this, "Payment Successful! ID: " + razorpayPaymentID, Toast.LENGTH_LONG).show();
        savePaymentToFirebase(razorpayPaymentID);
    }

    @Override
    public void onPaymentError(int code, String response) {
        Toast.makeText(this, "Payment Failed: " + response, Toast.LENGTH_LONG).show();
    }

    private void savePaymentToFirebase(String paymentID) {
        // Create a unique key for each payment
        String paymentKey = databaseReference.push().getKey();

        // Create a HashMap to store payment details
        Map<String, Object> paymentData = new HashMap<>();
        paymentData.put("paymentID", paymentID);
        paymentData.put("amount", price);
        paymentData.put("email", "sourav13112005noawan@gmail.com");
        paymentData.put("contact", "8210091029");
        paymentData.put("status", "Success");

        if (paymentKey != null) {
            databaseReference.child(paymentKey).setValue(paymentData)
                    .addOnSuccessListener(aVoid ->
                            Toast.makeText(PaymentGetwayActivity.this, "Payment Saved in Firebase", Toast.LENGTH_SHORT).show()
                    )
                    .addOnFailureListener(e ->
                            Toast.makeText(PaymentGetwayActivity.this, "Failed to Save Payment: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                    );
        }
    }
}
