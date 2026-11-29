package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.ComponentActivity;
import defpackage.g0;
import defpackage.i5;
import defpackage.k3;
import defpackage.o9;
import defpackage.zd;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity {
    public boolean b;
    public boolean c;

    public static void a(int i) {
        if ((i & (-65536)) == 0) {
            return;
        }
        k3.w("Can only use lower 16 bits for requestCode");
    }

    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(true);
        printWriter.print(" mResumed=");
        printWriter.print(this.b);
        printWriter.print(" mStopped=");
        printWriter.print(this.c);
        if (getApplication() == null) {
            throw null;
        }
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.a == null) {
            i5 i5Var = (i5) getLastNonConfigurationInstance();
            if (i5Var != null) {
                this.a = i5Var.a;
            }
            if (this.a == null) {
                g0 g0Var = new g0(7);
                g0Var.b = new HashMap();
                VarHandle.storeStoreFence();
                this.a = g0Var;
            }
        }
        g0 g0Var2 = this.a;
        String canonicalName = o9.class.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        String strConcat = "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName);
        o9 o9Var = (o9) ((HashMap) g0Var2.b).get(strConcat);
        if (!o9.class.isInstance(o9Var)) {
            o9Var = new o9();
            o9 o9Var2 = (o9) ((HashMap) g0Var2.b).put(strConcat, o9Var);
            if (o9Var2 != null) {
                zd zdVar = o9Var2.a;
                if (zdVar.a) {
                    zdVar.b();
                }
                int i = zdVar.d;
                if (i > 0) {
                    if (zdVar.a) {
                        zdVar.b();
                    }
                    zdVar.c[0].getClass();
                    throw new ClassCastException();
                }
                Object[] objArr = zdVar.c;
                for (int i2 = 0; i2 < i; i2++) {
                    objArr[i2] = null;
                }
                zdVar.d = 0;
                zdVar.a = false;
            }
        }
        zd zdVar2 = o9Var.a;
        if (zdVar2.a) {
            zdVar2.b();
        }
        if (zdVar2.d <= 0) {
            throw null;
        }
        printWriter.print(str2);
        printWriter.println("Loaders:");
        if (zdVar2.a) {
            zdVar2.b();
        }
        if (zdVar2.d <= 0) {
            throw null;
        }
        if (zdVar2.a) {
            zdVar2.b();
        }
        if (zdVar2.c[0] != null) {
            throw new ClassCastException();
        }
        printWriter.print(str2);
        printWriter.print("  #");
        if (zdVar2.a) {
            zdVar2.b();
        }
        printWriter.print(zdVar2.b[0]);
        printWriter.print(": ");
        throw null;
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        throw null;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        throw null;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return super.onCreatePanelMenu(i, menu);
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        throw null;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        throw null;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        throw null;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0 || i == 6) {
            throw null;
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        throw null;
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        if (i == 0) {
            throw null;
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.b = false;
        throw null;
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        throw null;
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0) {
            return super.onPreparePanel(i, view, menu);
        }
        super.onPreparePanel(0, view, menu);
        throw null;
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        throw null;
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.b = true;
        throw null;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        throw null;
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.c = false;
        throw null;
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        throw null;
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.c = true;
        throw null;
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        if (i != -1) {
            a(i);
        }
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        if (i != -1) {
            a(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        throw null;
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        if (i != -1) {
            a(i);
        }
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (i != -1) {
            a(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }
}
