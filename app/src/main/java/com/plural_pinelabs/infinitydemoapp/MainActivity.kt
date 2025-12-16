package com.plural_pinelabs.infinitydemoapp

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.plural_pinelabs.expresscheckoutsdk.ExpressSDKCallback
import com.plural_pinelabs.expresscheckoutsdk.ExpressSDKInitializer

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setViews()

    }

    private fun setViews() {

        ExpressSDKInitializer().initializeSDK(
            this@MainActivity,
            "V3_JWKniotBVQTesksonGGlssrXDTOJygLh%2B0s3NvTWbDrsGDc8mQk2SaB1ajgMjoLL\n",
            object : ExpressSDKCallback {
                override fun onError(
                    errorCode: String?,
                    errorMessage: String?,
                    errorDescription: String?
                ) {
                    Toast.makeText(
                        this@MainActivity,
                        "Error: $errorCode, $errorMessage, $errorDescription",
                        Toast.LENGTH_LONG
                    ).show()
                    Log.e("ExpressSDK", "Error: $errorCode, $errorMessage, $errorDescription")
                }

                override fun onSuccess(
                    responseCode: String?,
                    responseMessage: String?,
                    responseDescription: String?
                ) {
                    Toast.makeText(
                        this@MainActivity,
                        "Success: $responseCode, $responseMessage, $responseDescription",
                        Toast.LENGTH_LONG
                    ).show()
                    Log.i(
                        "ExpressSDK",
                        "Success: $responseCode, $responseMessage, $responseDescription"
                    )
                }

                override fun onCancel(
                    responseCode: String?,
                    responseMessage: String?,
                    responseDescription: String?
                ) {
                    Toast.makeText(
                        this@MainActivity,
                        "Cancelled: $responseCode, $responseMessage, $responseDescription",
                        Toast.LENGTH_LONG
                    ).show()
                    Log.d(
                        "ExpressSDK",
                        "Cancelled: $responseCode, $responseMessage, $responseDescription"
                    )
                }
            }, true
        )
    }
}