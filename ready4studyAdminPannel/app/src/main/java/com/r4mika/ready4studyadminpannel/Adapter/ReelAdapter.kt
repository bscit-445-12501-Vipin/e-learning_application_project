
package com.r4mika.ready4studyadminpannel.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.r4mika.ready4studyadminpannel.Model.Reel
import com.r4mika.ready4studyadminpannel.R
import com.r4mika.ready4studyadminpannel.databinding.ReelDgBinding
import com.squareup.picasso.Picasso

class ReelAdapter(
    private val context: android.content.Context, // Corrected the context type
    private val reelList: ArrayList<Reel>
) : RecyclerView.Adapter<ReelAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ReelDgBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        var binding = ReelDgBinding.inflate(LayoutInflater.from(context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return reelList.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {


        Picasso.get().load(reelList.get(position).profileLink).placeholder(R.drawable.user).into(holder.binding.profile)
        holder.binding.reelcaption.setText(reelList.get(position).caption)
        holder.binding.videoView.setVideoPath(reelList.get(position).reelUrl)
        holder.binding.videoView.setOnPreparedListener {
            holder.binding.videoView.start()
        }
    }
}
//package com.r4mika.instagram.adapters
//
//import android.view.LayoutInflater
//import android.view.ViewGroup
//import androidx.recyclerview.widget.RecyclerView
//import com.google.api.Context
//import com.r4mika.instagram.databinding.ReelDgBinding
//import com.r4mika.instagram.models.Reel
//import com.squareup.picasso.Picasso
//
//class ReelAdapter(var context:Context,var reelList:ArrayList<Reel>) :RecyclerView.Adapter<ReelAdapter.viewHolder>(){
//
//    inner class viewHolder(var binding:ReelDgBinding):RecyclerView.ViewHolder(binding.root)
//
//    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): viewHolder {
//         var binding=ReelDgBinding.inflate(LayoutInflater.from(context),parent,false)
//        return viewHolder(binding)
//    }
//
//    override fun getItemCount(): Int {
//        return  reelList.size
//     }
//
//    override fun onBindViewHolder(holder: viewHolder, position: Int) {
//
//        Picasso.get().load(reelList.get(position).profileLink).into(holder.binding.profile)
//        holder.binding.reelcaption.setText(reelList.get(position).caption)
//        holder.binding.videoView.setVideoPath(reelList.get(position).reelUrl)
//        holder.binding.videoView.setOnPreparedListener {
//            holder.binding.videoView.start()
//        }
//    }
//}

