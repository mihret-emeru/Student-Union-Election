package com.example.thelast_android_project.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.thelast_android_project.R;
import com.example.thelast_android_project.models.Candidate;

import java.util.List;

public class CandidateAdapter extends RecyclerView.Adapter<CandidateAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(Candidate candidate);
        void onVoteClick(Candidate candidate);
    }

    private Context context;
    private List<Candidate> candidateList;
    private OnItemClickListener listener;
    private boolean userHasVoted;

    public CandidateAdapter(Context context, List<Candidate> candidateList, OnItemClickListener listener, boolean userHasVoted) {
        this.context = context;
        this.candidateList = candidateList;
        this.listener = listener;
        this.userHasVoted = userHasVoted;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_candidate, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Candidate candidate = candidateList.get(position);

        // ✅ Use getName() based on your model
        holder.tvName.setText(candidate.getFullName());

        // ✅ Load image
        Glide.with(context)
                .load(candidate.getPhotoUrl())
                .into(holder.ivPhoto);

        // ✅ Configure vote button
        if (userHasVoted) {
            holder.btnVote.setVisibility(View.GONE);
        } else {
            holder.btnVote.setVisibility(View.VISIBLE);
            holder.btnVote.setOnClickListener(v -> listener.onVoteClick(candidate));
        }

        // Optional: Click on item itself
        holder.itemView.setOnClickListener(v -> listener.onItemClick(candidate));
    }

    @Override
    public int getItemCount() {
        return candidateList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName;
        ImageView ivPhoto;
        Button btnVote;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvCandidateName);
            ivPhoto = itemView.findViewById(R.id.ivCandidatePhoto);
            btnVote = itemView.findViewById(R.id.btnVote);
        }
    }
}
