package com.r4mika.ready4studyadminpannel;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.List;

public class NotificationAdapter extends RecyclerView.Adapter<NotificationAdapter.ViewHolder> {

    private List<Notification> notificationList;
    private Context context;

    public NotificationAdapter(Context context, List<Notification> notificationList) {
        this.context = context;
        this.notificationList = notificationList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.notification_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Notification notification = notificationList.get(position);
        holder.notificationMessage.setText(notification.getMessage());
        holder.notificationTimestamp.setText(notification.getTimestamp());

        // Long press to delete notification
        holder.itemView.setOnLongClickListener(v -> {
            showDeleteDialog(notification.getId(), position);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return notificationList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView notificationMessage, notificationTimestamp;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            notificationMessage = itemView.findViewById(R.id.notificationMessage);
            notificationTimestamp = itemView.findViewById(R.id.notificationTimestamp);
        }
    }

    private void showDeleteDialog(String notificationId, int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Delete Notification")
                .setMessage("Are you sure you want to delete this notification?")
                .setPositiveButton("Yes", (dialog, which) -> deleteNotification(notificationId, position))
                .setNegativeButton("No", null)
                .show();
    }

    private void deleteNotification(String notificationId, int position) {
        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("Notifications");

        databaseReference.child(notificationId).removeValue()
                .addOnSuccessListener(aVoid -> {
                    if (position >= 0 && position < notificationList.size()) {
                        notificationList.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, notificationList.size()); // Update dataset properly
                    }
                    Toast.makeText(context, "Notification deleted", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> Toast.makeText(context, "Failed to delete notification", Toast.LENGTH_SHORT).show());
    }
}
