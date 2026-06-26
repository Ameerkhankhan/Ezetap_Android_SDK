package com.example.ezetap;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;

import com.eze.api.EzeAPI;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class PaymentForEzetapJava   extends Activity implements View.OnClickListener{



    private final int REQUEST_CODE_INITIALIZE = 10001;
    private final int REQUEST_CODE_QR_CODE_TXN = 10017;
    private final int REQUESTCODE_UPI = 10014;


    private final int REQUEST_CODE_SALE_TXN = 10007;

    private final int REQUEST_CODE_PRINT_BITMAP = 10029;


    private Button btnInitializeForPos, btnUPi, btnQR, btnCard, btnPrinter;
    private TextView resultView;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_for_pos);

        resultView = findViewById(R.id.resultView);  // this MUST be called here




        findViewById(R.id.btnInitializeForPos).setOnClickListener(this);
        findViewById(R.id.btnUPi).setOnClickListener(this);
        findViewById(R.id.btnCard).setOnClickListener(this);
        findViewById(R.id.btnQR).setOnClickListener(this);
        findViewById(R.id.btnPrinter).setOnClickListener(this);


        checkAndRequestPermissions();
    }

    @Override
    public void onClick(View view) {
        int id=view.getId();

        if(id == R.id.btnInitializeForPos) {
         initialize();
        }else if(id == R.id.btnUPi){
            upiPayment();
        }else if(id == R.id.btnQR){
            qrPayments();
        }else if(id == R.id.btnCard){
            cardPayment();
        }else if(id == R.id.btnPrinter){
            printReceipts();
        }

    }


    private void checkAndRequestPermissions() {
        String[] permissions = new String[]{
                android.Manifest.permission.ACCESS_FINE_LOCATION,
                android.Manifest.permission.BLUETOOTH,
                android.Manifest.permission.BLUETOOTH_ADMIN
        };

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            requestPermissions(permissions, 101);
        }
    }

    private void onInitializeClicked() {
        Toast.makeText(this, "Initializing...", Toast.LENGTH_SHORT).show();
        initialize();
    }

    private void onUpiClicked() {
        Toast.makeText(this, "UPI Payment initiated", Toast.LENGTH_SHORT).show();
        upiPayment();
    }

    private void onQrClicked() {
        Toast.makeText(this, "QR Payment initiated", Toast.LENGTH_SHORT).show();
        qrPayments();
    }

    private void onCardClicked() {
        Toast.makeText(this, "Card Payment initiated", Toast.LENGTH_SHORT).show();
        cardPayment();
    }

    private void onPrintClicked() {
        Toast.makeText(this, "Printing Receipt...", Toast.LENGTH_SHORT).show();
        printReceipts();
    }




    private void initialize() {
        try {
            JSONObject jsonRequest = new JSONObject();
            jsonRequest.put("demoAppKey", "f6dbd6ed-19a7-4a0a-bcf4-225bb88d47cd");
            jsonRequest.put("prodAppKey", "f6dbd6ed-19a7-4a0a-bcf4-225bb88d47cd");
            jsonRequest.put("merchantName", "DVDP_38900259018");
            jsonRequest.put("userName", "1200067391");
            jsonRequest.put("currencyCode", "INR");
            jsonRequest.put("appMode", "DEMO");
            jsonRequest.put("captureSignature", "false");
            jsonRequest.put("prepareDevice", "false");

            // Add logs to debug
            Log.d("EzeAPI-Init", "Initializing EzeAPI with request: " + jsonRequest.toString());

            EzeAPI.initialize(this, REQUEST_CODE_INITIALIZE, jsonRequest);



            Log.d("EzeAPI-Init", "EzeAPI initialization triggered successfully.");

        } catch (Exception e) {
            Log.e("EzeAPI-Init", "Error during EzeAPI initialization: " + e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }



    private void upiPayment() {
        try {
            JSONObject jsonRequest = new JSONObject();
            JSONObject jsonOptionalParams = new JSONObject();
            JSONObject jsonReferences = new JSONObject();
            JSONObject jsonCustomer = new JSONObject();
            JSONObject jsonUpi = new JSONObject();

            jsonCustomer.put("name", "Amirsohel");
            jsonCustomer.put("mobileNo", "9898029891");
            jsonCustomer.put("email", "customer@email.com");

            jsonReferences.put("reference1", "Refdasd6567wdqwdqasffdsfda1443jhghj334234");
            jsonReferences.put("reference2", "Refdasdf3432dadada2ssefdds44kjbj43334567");
//            jsonReferences.put("reference3", "Refdasdf34322ssefdds44kjbj43334567");
//            jsonReferences.put("reference4", "Refdasdf34322ssefdds44kjbj43334567");
//            jsonReferences.put("reference5", "Refdasdf34322ssefdds44kjbj43334567");




            JSONArray array = new JSONArray();
            array.put("addRsdasddfweqwdssfef1");
            array.put("wqqww");
            jsonReferences.put("additionalReferences", array);

            jsonOptionalParams.put("references", jsonReferences);
            jsonOptionalParams.put("customer", jsonCustomer);

            jsonUpi.put("payerVPA", "demoezetaphdfc@hdfcbank");

            jsonRequest.put("amount", 2000.00);
            jsonRequest.put("upi", jsonUpi);
            jsonRequest.put("options", jsonOptionalParams);

            EzeAPI.upiTransaction(this, REQUESTCODE_UPI, jsonRequest);


           // EzeAPI.getTransaction(this,REQUESTCODE_UPI,jsonRequest);

            EzeAPI.upiTransaction(this, REQUESTCODE_UPI, jsonRequest);

        } catch (Exception e) {
            Toast.makeText(this, "UPI Payment Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            Log.e("UPI Error", "Exception: ", e);
        }
    }

    private void qrPayments() {
        try {
            JSONObject jsonRequest = new JSONObject();
            JSONObject jsonOptionalParams = new JSONObject();
            JSONObject jsonReferences = new JSONObject();
            JSONObject jsonCustomer = new JSONObject();

            jsonCustomer.put("name", "Ameer");
            jsonCustomer.put("mobileNo", "1234567890");
            jsonCustomer.put("email", "customer@email.com");

            jsonReferences.put("reference1", "Ref1vchchg1111111");
            jsonReferences.put("reference2", "Ref2cgh1111111");
            jsonReferences.put("reference3", "Ref3fhfj1111111");

            JSONArray array = new JSONArray();
            array.put("addRef111");
            array.put("addRef211");
            jsonReferences.put("additionalReferences", array);

            jsonOptionalParams.put("references", jsonReferences);
            jsonOptionalParams.put("customer", jsonCustomer);

            jsonRequest.put("amount", 400.00);
            jsonRequest.put("options", jsonOptionalParams);

            EzeAPI.qrCodeTransaction(this, REQUEST_CODE_QR_CODE_TXN, jsonRequest);

        } catch (Exception e) {
            Toast.makeText(this, "QR Payment Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            Log.e("QR Error", "Exception: ", e);
        }
    }


    private void cardPayment() {
        try {

            JSONObject jsonRequest = new JSONObject();
            JSONObject jsonOptionalParams = new JSONObject();
            JSONObject jsonReferences = new JSONObject();
            JSONObject jsonCustomer = new JSONObject();

            // --- Customer ---
            jsonCustomer.put("name", "Name");
            jsonCustomer.put("mobileNo", "8792344100");
            jsonCustomer.put("email", "name@gmail.com");

            // --- References ---
            jsonReferences.put("reference1", "11");
            jsonReferences.put("reference2", "22");
            jsonReferences.put("reference3", "33");
            jsonReferences.put("reference4", "34");
            jsonReferences.put("reference5", "35");



            // Additional references (optional)
            JSONArray array = new JSONArray();
            array.put("addRef_xx1");
            array.put("addRef_xx2");
            jsonReferences.put("additionalReferences", array);

            // --- Optional Params ---
            jsonOptionalParams.put("amountTip", 0.00);        // allowed
            jsonOptionalParams.put("references", jsonReferences);
            jsonOptionalParams.put("customer", jsonCustomer);

            // Only if required by 3PL setup
          //  jsonOptionalParams.put("payToAccount", "Ezetap provided label");

            // --- Final request ---
            jsonRequest.put("amount", 1234);     // integer amount
            jsonRequest.put("mode", "SALE");    // ✅ choose ONE mode only
            jsonRequest.put("options", jsonOptionalParams);

            EzeAPI.cardTransaction(this, REQUEST_CODE_SALE_TXN, jsonRequest);
            

        } catch (Exception e) {
            Toast.makeText(this, "Card Payment Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }




    private void printReceipts() {
        try {
            Bitmap receiptBitmap = createReceiptBitmapFromXml();

            String encodedImageData = getEncoded64ImageStringFromBitmap(receiptBitmap);

            JSONObject jsonRequest = new JSONObject();
            JSONObject jsonImageObj = new JSONObject();

            jsonImageObj.put("imageData", encodedImageData);
            jsonImageObj.put("imageType", "JPEG");

            jsonRequest.put("image", jsonImageObj);

            EzeAPI.printBitmap(this, REQUEST_CODE_PRINT_BITMAP, jsonRequest);

        } catch (Exception e) {
            Toast.makeText(this, "Payment Receipt Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            Log.e("PrintError", "Exception", e);
        }
    }



    private Bitmap createReceiptBitmapFromXml() {
        LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View view = inflater.inflate(R.layout.layout_receipt, null);

        // Measure and layout the view
        view.measure(View.MeasureSpec.makeMeasureSpec(384, View.MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());

        // Create the bitmap
        Bitmap bitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmap);
        view.draw(canvas);

        return bitmap;
    }






    private String getEncoded64ImageStringFromBitmap(Bitmap bitmap) {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteFormat = stream.toByteArray();
        Log.d("Base64", "Byte size: " + byteFormat.length);
        return Base64.encodeToString(byteFormat, Base64.NO_WRAP);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent intent) {
        super.onActivityResult(requestCode, resultCode, intent);
        Log.d("SampleAppLogs", "requestCode = " + requestCode + ", resultCode = " + resultCode);

        if (intent == null || !intent.hasExtra("response")) {
            Log.w("onActivityResult", "Intent is null or missing 'response' extra");
            Toast.makeText(this, "No response received", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            String responseStr = intent.getStringExtra("response");
            Log.d("SampleAppLogs", "Raw Response: " + responseStr);
            Toast.makeText(this, responseStr, Toast.LENGTH_LONG).show();

            resultView.setVisibility(View.VISIBLE);
            resultView.setText(responseStr);

            JSONObject response = new JSONObject(responseStr);

            switch (requestCode) {
                case REQUEST_CODE_INITIALIZE:
                case REQUEST_CODE_QR_CODE_TXN:
                case REQUEST_CODE_PRINT_BITMAP:
                    handleCommonResponse(response, resultCode);
                    break;

                case REQUESTCODE_UPI:
                    handleUpiResponse(response, resultCode);
                    break;

                default:
                    Log.w("UnhandledRequest", "Unknown requestCode: " + requestCode);
                    break;
            }

        } catch (Exception e) {
            Toast.makeText(this, "Response Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            Log.e("onActivityResultError", "Exception: ", e);
        }
    }

    // --- Handle Card/QR/Print responses ---
    private void handleCommonResponse(JSONObject response, int resultCode) throws Exception {
        if (resultCode == RESULT_OK) {
            if (response.has("result")) {
                JSONObject result = response.getJSONObject("result");

                if (result.has("txn")) {
                    JSONObject txn = result.getJSONObject("txn");
                    String txnId = txn.optString("txnId", "N/A");
                    Log.d("Txn Success", "Txn ID: " + txnId);
                } else {
                    Log.w("Txn Info", "No 'txn' object in 'result'");
                }
            } else {
                Log.w("Response Info", "No 'result' object in response");
            }
        } else if (resultCode == RESULT_CANCELED) {
            if (response.has("error")) {
                JSONObject error = response.getJSONObject("error");
                String errorCode = error.optString("code", "Unknown");
                String errorMessage = error.optString("message", "No message");
                Log.e("Txn Cancelled", errorCode + ": " + errorMessage);
            } else {
                Log.e("Txn Cancelled", "No error object in response");
            }
        }
    }

    // --- Handle UPI responses specifically ---
    private void handleUpiResponse(JSONObject response, int resultCode) throws Exception {
        // UPI response usually contains Status, txnRef, ApprovalRefNo, txnId
        String status = response.optString("Status", "");
        String txnId = response.optString("txnId", "N/A");
        String txnRef = response.optString("txnRef", "N/A");
        String approvalRef = response.optString("ApprovalRefNo", "N/A");

        Log.d("UPI Response", "Status: " + status + ", txnId: " + txnId +
                ", txnRef: " + txnRef + ", ApprovalRefNo: " + approvalRef);

        if ("SUCCESS".equalsIgnoreCase(status)) {
            Toast.makeText(this, "UPI Payment Successful\nTxnId: " + txnId, Toast.LENGTH_LONG).show();
        } else if ("FAILURE".equalsIgnoreCase(status)) {
            Toast.makeText(this, "UPI Payment Failed", Toast.LENGTH_LONG).show();
        } else if ("SUBMITTED".equalsIgnoreCase(status)) {
            Toast.makeText(this, "UPI Payment Pending", Toast.LENGTH_LONG).show();
        } else {
            // Fallback if no status is present
            if (resultCode == RESULT_OK) {
                Toast.makeText(this, "UPI Payment Response Received", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "UPI Payment Cancelled or Failed", Toast.LENGTH_LONG).show();
            }
        }
    }


//    @Override
//    protected void onActivityResult(int requestCode, int resultCode, Intent intent) {
//        super.onActivityResult(requestCode, resultCode, intent);
//        Log.d("SampleAppLogs", "requestCode = " + requestCode + ", resultCode = " + resultCode);
//
//        if (intent == null || !intent.hasExtra("response")) {
//            Log.w("onActivityResult", "Intent is null or missing 'response' extra");
//            Toast.makeText(this, "No response received", Toast.LENGTH_SHORT).show();
//            return;
//        }
//
//        try {
//            String responseStr = intent.getStringExtra("response");
//            Log.d("SampleAppLogs", "Response: " + responseStr);
//            Toast.makeText(this, responseStr, Toast.LENGTH_LONG).show();
//
//            resultView.setVisibility(View.VISIBLE);
//            resultView.setText(responseStr);
//
//            JSONObject response = new JSONObject(responseStr);
//
//            switch (requestCode) {
//                case REQUEST_CODE_INITIALIZE:
//                case REQUESTCODE_UPI:
//                case REQUEST_CODE_QR_CODE_TXN:
//                case REQUEST_CODE_PRINT_BITMAP:
//
//                    if (resultCode == RESULT_OK) {
//                        if (response.has("result")) {
//                            JSONObject result = response.getJSONObject("result");
//
//                            if (result.has("txn")) {
//                                JSONObject txn = result.getJSONObject("txn");
//                                String txnId = txn.optString("txnId", "N/A");
//                                Log.d("Txn Success", "Txn ID: " + txnId);
//                            } else {
//                                Log.w("Txn Info", "No 'txn' object in 'result'");
//                            }
//                        } else {
//                            Log.w("Response Info", "No 'result' object in response");
//                        }
//                    } else if (resultCode == RESULT_CANCELED) {
//                        if (response.has("error")) {
//                            JSONObject error = response.getJSONObject("error");
//                            String errorCode = error.optString("code", "Unknown");
//                            String errorMessage = error.optString("message", "No message");
//                            Log.e("Txn Cancelled", errorCode + ": " + errorMessage);
//                        } else {
//                            Log.e("Txn Cancelled", "No error object in response");
//                        }
//                    }
//
//                    break;
//
//                default:
//                    Log.w("UnhandledRequest", "Unknown requestCode: " + requestCode);
//                    break;
//            }
//
//        } catch (Exception e) {
//            Toast.makeText(this, "Response Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
//            Log.e("onActivityResultError", "Exception: ", e);
//        }
//    }
//

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }
}
