package com.example.memo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.memo.model.Memo;

import org.w3c.dom.Text;

import java.util.List;

public class MemoAdapter extends RecyclerView.Adapter<MemoAdapter.MemoViewHolder> {
    private List<Memo> memoList;
    private OnMemoListener listener;

    public interface OnMemoListener {
        void onDeleteClick(Memo memo);
    }

    public MemoAdapter(List<Memo> memoList, OnMemoListener listener) {
        this.memoList = memoList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MemoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_memo, parent, false);
        return new MemoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MemoViewHolder holder, int position) {
        Memo memo = memoList.get(position);
        holder.bind(memo, listener);
    }

    @Override
    public int getItemCount() {
        return memoList.size();
    }

    static class MemoViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvContent, tvTime;
        Button btnDelete;

        public MemoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvContent = itemView.findViewById(R.id.tvContent);
            tvTime = itemView.findViewById(R.id.tvTime);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }

        public void bind(Memo memo, OnMemoListener listener) {
            tvTitle.setText(memo.getTitle());
            tvContent.setText(memo.getContent());
            tvTime.setText(memo.getFormattedDate());
            btnDelete.setOnClickListener(v -> listener.onDeleteClick(memo));
        }
    }
}
