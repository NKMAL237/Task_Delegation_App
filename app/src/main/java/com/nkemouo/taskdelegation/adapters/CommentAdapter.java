package com.nkemouo.taskdelegation.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.nkemouo.taskdelegation.R;
import com.nkemouo.taskdelegation.models.Comment;
import java.util.List;

public class CommentAdapter extends RecyclerView.Adapter<CommentAdapter.CommentViewHolder> {

    private Context context;
    private List<Comment> comments;

    public CommentAdapter(Context context, List<Comment> comments) {
        this.context = context;
        this.comments = comments;
    }

    @NonNull
    @Override
    public CommentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_comment, parent, false);
        return new CommentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CommentViewHolder holder, int position) {
        Comment comment = comments.get(position);
        holder.tvAvatar.setText(comment.getInitials());
        holder.tvAuthor.setText(comment.getAuthorName());
        holder.tvText.setText(comment.getText());
        holder.tvTime.setText(comment.getTimeAgo());

        if (holder.tvAvatar.getParent() instanceof CardView) {
            ((CardView) holder.tvAvatar.getParent()).setCardBackgroundColor(
                ContextCompat.getColor(context, comment.getAvatarColorRes()));
        }
    }

    @Override
    public int getItemCount() { return comments.size(); }

    public void addComment(Comment comment) {
        comments.add(0, comment);
        notifyItemInserted(0);
    }

    static class CommentViewHolder extends RecyclerView.ViewHolder {
        TextView tvAvatar, tvAuthor, tvText, tvTime;

        CommentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAvatar = itemView.findViewById(R.id.tv_comment_avatar);
            tvAuthor = itemView.findViewById(R.id.tv_comment_author);
            tvText = itemView.findViewById(R.id.tv_comment_text);
            tvTime = itemView.findViewById(R.id.tv_comment_time);
        }
    }
}
