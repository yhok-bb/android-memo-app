package com.example.memo;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.memo.model.Memo;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private MemoViewModel viewModel;
    private MemoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewModel = new ViewModelProvider(this).get(MemoViewModel.class);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager((new LinearLayoutManager(this)));

        adapter = new MemoAdapter(viewModel.getMemoList(), memo -> {
            viewModel.deleteMemo(memo);
            adapter.notifyDataSetChanged();
        });
        recyclerView.setAdapter(adapter);

        FloatingActionButton fabAdd = findViewById(R.id.btnAdd);

        fabAdd.setOnClickListener(v -> {
            viewModel.addMemo();
            adapter.notifyDataSetChanged();
        });

        // 長押しで1000件生成
        fabAdd.setOnLongClickListener(v -> {
            long startTime = System.currentTimeMillis();
            long startMem = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();

            // データ追加（保存なし）
            for (int i = 0; i < 1000; i++) {
                Memo memo = new Memo("メモ" + i, "コンテント" + i);
                viewModel.getMemoList().add(memo);
            }

            // 一括保存
            viewModel.saveAll();

            long endTime = System.currentTimeMillis();

            adapter.notifyDataSetChanged();

            recyclerView.post(() -> {
                long endMem = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
                int viewCount = countChildViews(recyclerView);

                Log.d("PERF", "=== RecyclerView版 ===");
                Log.d("PERF", "メモ件数: " + viewModel.getMemoList().size());
                Log.d("PERF", "生成+保存時間: " + (endTime - startTime) + "ms");
                Log.d("PERF", "メモリ使用量: " + (endMem - startMem) / 1024 + "KB");
                Log.d("PERF", "生成されたView数: " + viewCount);
            });

            return true;
        });
    }

    private int countChildViews(ViewGroup parent) {
        int count = 0;
        for (int i = 0; i < parent.getChildCount(); i++) {
            View child = parent.getChildAt(i);
            count++;
            if (child instanceof ViewGroup) {
                count += countChildViews((ViewGroup) child);
            }
        }
        return count;
    }
}