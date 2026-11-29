package s6;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.PersistableBundle;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.setupcompat.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13006b;
    public int c;

    public b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SucFooterButton);
        this.f13006b = typedArrayObtainStyledAttributes.getString(R$styleable.SucFooterButton_android_text);
        int i9 = typedArrayObtainStyledAttributes.getInt(R$styleable.SucFooterButton_sucButtonType, 0);
        if (i9 < 0 || i9 > 8) {
            throw new IllegalArgumentException("Not a ButtonType");
        }
        this.f13005a = i9;
        this.c = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SucFooterButton_android_theme, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final PersistableBundle a(String str) {
        String str2;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(str.concat("_text"), this.f13006b.toString());
        String strConcat = str.concat("_type");
        switch (this.f13005a) {
            case 1:
                str2 = "ADD_ANOTHER";
                break;
            case 2:
                str2 = "CANCEL";
                break;
            case 3:
                str2 = "CLEAR";
                break;
            case 4:
                str2 = "DONE";
                break;
            case 5:
                str2 = "NEXT";
                break;
            case 6:
                str2 = "OPT_IN";
                break;
            case 7:
                str2 = "SKIP";
                break;
            case 8:
                str2 = "STOP";
                break;
            default:
                str2 = "OTHER";
                break;
        }
        persistableBundle.putString(strConcat, str2);
        persistableBundle.putInt(str.concat("_onClickCount"), 0);
        return persistableBundle;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
    }
}
