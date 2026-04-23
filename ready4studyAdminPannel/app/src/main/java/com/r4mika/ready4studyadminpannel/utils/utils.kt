package com.r4mika.ready4studyadminpannel.utils

import android.app.ProgressDialog
import android.net.Uri
import com.google.firebase.firestore.firestoreSettings
import com.google.firebase.storage.FirebaseStorage
import java.util.UUID

//for reel
fun uploadvideo(uri: Uri,folderName:String,progressDialog: ProgressDialog,callback:(String?)->Unit){
    var videoUrl:String?= null

    progressDialog.setTitle("Uploading . . .")
    progressDialog.show()

    FirebaseStorage.getInstance().getReference(folderName).child(UUID.randomUUID().toString())
        .putFile(uri)
        .addOnSuccessListener {
            it.storage.downloadUrl.addOnSuccessListener {
                videoUrl=it.toString()
                progressDialog.dismiss()
                callback(videoUrl)
            }
        }
        //show upload percentage
        .addOnProgressListener {
            val uploadedValue:Long=(it.bytesTransferred/it.totalByteCount)*100
            progressDialog.setMessage("Uploaded $uploadedValue %")

        }
}