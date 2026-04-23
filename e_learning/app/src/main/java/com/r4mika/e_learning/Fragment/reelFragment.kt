package com.r4mika.e_learning.Fragment

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageReference
import com.r4mika.e_learning.Adapter.ReelAdapter
import com.r4mika.e_learning.Model.Reel
import com.r4mika.e_learning.databinding.FragmentReelBinding

class reelFragment : Fragment() {

    private lateinit var binding: FragmentReelBinding
    private lateinit var adapter: ReelAdapter
    private var reelList = ArrayList<Reel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentReelBinding.inflate(inflater, container, false)
        adapter = ReelAdapter(requireContext(), reelList)
        binding.viewpager.adapter = adapter

        // Fetch reels from Firebase Storage
        fetchReelsFromStorage()

        return binding.root
    }

    private fun fetchReelsFromStorage() {
        val storageReference: StorageReference = FirebaseStorage.getInstance().reference.child("PostReel")

        storageReference.listAll()
            .addOnSuccessListener { listResult ->
                val tempList = ArrayList<Reel>()
                reelList.clear()

                for (item in listResult.items) {
                    item.downloadUrl.addOnSuccessListener { uri ->
                        // Create Reel object with the download URL and other attributes if necessary
                        var reel =Reel(uri.toString()) // Update this if Reel has additional fields
                        tempList.add(reel)

                        // Check if all items are processed
                        if (tempList.size == listResult.items.size) {
                            reelList.addAll(tempList)
                            reelList.reverse() // Optional, if you want reverse order
                            adapter.notifyDataSetChanged()
                        }
                    }.addOnFailureListener { e ->
                        Log.e("ReelFragment", "Failed to get download URL: ${e.message}")
                    }
                }
            }
            .addOnFailureListener { e ->
                Log.e("ReelFragment", "Failed to list items in PostReel folder: ${e.message}")
            }
    }
}
