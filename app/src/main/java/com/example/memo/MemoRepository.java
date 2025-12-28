package com.example.memo;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.memo.model.Memo;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class MemoRepository {
    private static final String PREFS_NAME = "MemoPrefs";
    private static final String KEY_MEMOS = "memos";
    private SharedPreferences sharedPreferences;
    private Gson gson;

    public MemoRepository(Context context) {
        this.sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        this.gson = new Gson();
    }

    public List<Memo> allMemos() {
        String json = sharedPreferences.getString(KEY_MEMOS, null);
        if (json == null) {
            return new ArrayList<>();
        }

        Type type = new TypeToken<List<Memo>>(){}.getType();
        List<Memo> memos = gson.fromJson(json, type);
        return memos != null ? memos : new ArrayList<>();
    }

    public void save(List<Memo> memos) {
        String json = gson.toJson(memos);
        sharedPreferences.edit().putString(KEY_MEMOS, json).apply();
    }
}
