package com.blackmamba.myexpensetrackerelvin;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class SharedPrefManager {

    private static final String PREF_NAME = "MyExpenseTracker";
    private static final String KEY_LIST = "expense_list";

    private SharedPreferences sharedPreferences;
    private Gson gson;

    public SharedPrefManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void saveData(ArrayList<ExpenseModel> list) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        String json = gson.toJson(list);
        editor.putString(KEY_LIST, json);
        editor.apply();
    }

    public ArrayList<ExpenseModel> loadData() {
        String json = sharedPreferences.getString(KEY_LIST, null);
        Type type = new TypeToken<ArrayList<ExpenseModel>>(){}.getType();

        if (json == null) return new ArrayList<>();

        return gson.fromJson(json, type);
    }
}