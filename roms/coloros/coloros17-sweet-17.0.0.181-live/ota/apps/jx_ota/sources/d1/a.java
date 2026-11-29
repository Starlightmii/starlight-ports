package d1;

import android.content.ComponentName;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TextUtils.SimpleStringSplitter f8478a = new TextUtils.SimpleStringSplitter(':');

    public static boolean a(Context context) {
        Set setEmptySet;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
        if (string == null) {
            setEmptySet = Collections.emptySet();
        } else {
            HashSet hashSet = new HashSet();
            TextUtils.SimpleStringSplitter simpleStringSplitter = f8478a;
            simpleStringSplitter.setString(string);
            while (simpleStringSplitter.hasNext()) {
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(simpleStringSplitter.next());
                if (componentNameUnflattenFromString != null) {
                    hashSet.add(componentNameUnflattenFromString);
                }
            }
            setEmptySet = hashSet;
        }
        if (setEmptySet != null && !setEmptySet.isEmpty()) {
            Iterator it = setEmptySet.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(((ComponentName) it.next()).getPackageName(), "com.google.android.marvin.talkback")) {
                    AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
                    if (accessibilityManager == null || !accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                        break;
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
