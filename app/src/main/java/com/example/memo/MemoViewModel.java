package com.example.memo;

import android.app.Application;
import android.util.Log;

import androidx.lifecycle.AndroidViewModel;

import com.example.memo.model.Memo;

import java.util.ArrayList;
import java.util.List;

public class MemoViewModel extends AndroidViewModel {
    private MemoRepository repository;
    private List<Memo> memoList;
    private int memoCounter = 1;

    public MemoViewModel(Application application) {
        super(application);
        repository = new MemoRepository(application);
        memoList = repository.allMemos();
    }

    public List<Memo> getMemoList() {
        return memoList;
    }

    public void addMemo() {
        try {
          Memo memo = new Memo("メモ" + memoCounter, "コンテント" + memoCounter);
          memoList.add(memo);
          memoCounter++;
          repository.save(memoList);
        } catch (IllegalArgumentException e) {

        }
    }

    public void saveAll() {
        repository.save(memoList);
    }

    public void deleteMemo(Memo memo) {
        memoList.remove(memo);
        repository.save(memoList);
    }
}
