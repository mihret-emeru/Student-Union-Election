import com.example.thelast_android_project.utils.SharedPrefManager;

import android.content.Context;
import android.content.SharedPreferences;

public class SharedPrefManager {
    private static final String SHARED_PREF_NAME = "voting_app_prefs";
    private static final String KEY_STUDENT_ID = "student_id";
    private static SharedPrefManager instance;
    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;

    private SharedPrefManager(Context context) {
        sharedPreferences = context.getSharedPreferences(SHARED_PREF_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    public static synchronized SharedPrefManager getInstance(Context context) {
        if (instance == null) instance = new SharedPrefManager(context);
        return instance;
    }

    public void loginUser(String studentId) {
        editor.putString(KEY_STUDENT_ID, studentId);
        editor.apply();
    }

    public String getStudentId() {
        return sharedPreferences.getString(KEY_STUDENT_ID, null);
    }

    public void logout() {
        editor.clear();
        editor.apply();
    }
}
