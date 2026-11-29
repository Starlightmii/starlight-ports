package com.starlight.aboutlink;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;

public class VideoPickActivity extends Activity {
    private static final int REQUEST_PICK = 1;
    private static final String PICKED_ACTION = "com.starlight.aboutlink.VIDEO_PICKED";
    private static final String PREFS = "about_prefs";
    private static final String KEY_URI = "custom_video_uri";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent pick = new Intent(Intent.ACTION_GET_CONTENT);
        pick.setType("video/*");
        pick.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION
                | Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
        try {
            startActivityForResult(pick, REQUEST_PICK);
        } catch (Exception e) {
            finish();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_PICK && resultCode == RESULT_OK && data != null) {
            Uri uri = data.getData();
            if (uri != null) {
                try {
                    getContentResolver().takePersistableUriPermission(
                            uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                } catch (Exception ignored) {
                }
                SharedPreferences prefs = getSharedPreferences(PREFS, Context.MODE_PRIVATE);
                prefs.edit().putString(KEY_URI, uri.toString()).apply();
                Intent done = new Intent(PICKED_ACTION);
                done.setPackage(getPackageName());
                sendBroadcast(done);
            }
        }
        finish();
    }
}
