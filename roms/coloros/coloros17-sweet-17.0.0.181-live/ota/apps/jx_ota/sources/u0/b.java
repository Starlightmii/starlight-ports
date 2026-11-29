package u0;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.heytap.mcssdk.mode.Message;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f13223a = Uri.parse("content://com.android.settings.outward.provider/message_entries");

    public static void a(Context context, a aVar) {
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("message_id", aVar.f13215a);
        contentValues.put("package_name", aVar.f13219g);
        contentValues.put("module", aVar.f13216b);
        contentValues.put("module_res_name", aVar.c);
        contentValues.put(Message.TITLE, aVar.d);
        contentValues.put("title_res_name", aVar.f13217e);
        contentValues.put("display_order", Integer.valueOf(aVar.f13218f));
        contentValues.put("target_action", aVar.f13221i);
        contentValues.put("target_package_name", aVar.f13220h);
        contentValues.put("entrance_path", aVar.f13222j);
        contentValues.put("recommend", (Integer) 0);
        contentResolver.insert(f13223a, contentValues);
    }
}
