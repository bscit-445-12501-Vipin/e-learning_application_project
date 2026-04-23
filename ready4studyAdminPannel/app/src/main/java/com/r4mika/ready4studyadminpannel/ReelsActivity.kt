package com.r4mika.ready4studyadminpannel

import android.app.ProgressDialog
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.r4mika.ready4studyadminpannel.Model.Reel
import com.r4mika.ready4studyadminpannel.databinding.ActivityReelsBinding
import com.r4mika.ready4studyadminpannel.utils.REEL
import com.r4mika.ready4studyadminpannel.utils.REEL_FOLDER
import com.r4mika.ready4studyadminpannel.utils.uploadvideo

class ReelsActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityReelsBinding.inflate(layoutInflater)
    }
    private lateinit var videoUrl: String
    private lateinit var progressDialog: ProgressDialog
    private val launcher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
             uploadvideo(uri,REEL_FOLDER, progressDialog) { url ->
                if (url != null) {
                    videoUrl = url
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        progressDialog = ProgressDialog(this)

        binding.selectReel.setOnClickListener {
            launcher.launch("video/*")
        }

        // Cancel button click
        binding.cancelButton.setOnClickListener {
            startActivity(Intent(this@ReelsActivity, MainActivity::class.java))
            finish()
        }

        // Post button click
        binding.postButton.setOnClickListener {
            val reel = Reel(
                videoUrl!!,
                binding.caption.editText?.text.toString()
            )

            Firebase.firestore.collection(REEL).document().set(reel)
                .addOnSuccessListener {
                    Firebase.firestore.collection(Firebase.auth.currentUser!!.uid + REEL)
                        .document()
                        .set(reel)
                        .addOnSuccessListener {
                            startActivity(
                                Intent(
                                    this@ReelsActivity,
                                    MainActivity::class.java
                                )
                            )
                            finish()

                        }
                }
        }
    }
}
