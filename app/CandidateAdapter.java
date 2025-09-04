package com.example.moonvotingapp.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.moonvotingapp.*;
import com.example.moonvotingapp.models.Candidate;
import com.example.moonvotingapp.utils.SharedPrefManager;
import java.util.List;

public class CandidateAdapter extends RecyclerView.Adapter<CandidateAdapter.ViewHolder> {
    Context context;
    List<Candidate> candidates;
    boolean hasVoted = false;

    public CandidateAdapter(Context context, List<Candidate> candidates) {
        this.context = context;
        this.candidates = candidates;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(context).inflate(R.layout.item_candidate, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Candidate c = candidates.get(position);
        holder.name.setText(c.getName());
        Glide.with(context).load(c.getImageUrl()).into(holder.image);

        if (hasVoted) {
            holder.voteBtn.setEnabled(false);
            holder.voteBtn.setText("VOTED");
        }

        holder.voteBtn.setOnClickListener(v -> {
            // TODO: Vote request to Django backend
            hasVoted = true;
            notifyDataSetChanged();
            context.startActivity(new Intent(context, ThankYouActivity.class));
        });
    }

    @Override
    public int getItemCount() {
        return candidates.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView name;
        ImageView image;
        Button voteBtn;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.tvName);
            image = itemView.findViewById(R.id.ivCandidate);
            voteBtn = itemView.findViewById(R.id.btnVote);
        }
    }
}
