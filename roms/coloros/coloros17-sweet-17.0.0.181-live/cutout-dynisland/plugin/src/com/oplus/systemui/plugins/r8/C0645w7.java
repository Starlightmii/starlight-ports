package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.w7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0645w7 {
    public final int a;
    public int b;
    public final Object c;

    public C0645w7(int i) {
        this.c = new Configuration();
        this.a = i;
    }

    public boolean a(Configuration configuration) {
        if (configuration == null) {
            return false;
        }
        Configuration configuration2 = (Configuration) this.c;
        int iUpdateFrom = configuration2.updateFrom(Configuration.generateDelta(configuration2, configuration));
        int i = this.b;
        int i2 = configuration.densityDpi;
        if (i == i2 && (iUpdateFrom & this.a) == 0) {
            return false;
        }
        this.b = i2;
        return true;
    }

    public boolean b(Resources resources) {
        Configuration configuration = resources.getConfiguration();
        Configuration configuration2 = (Configuration) this.c;
        int iUpdateFrom = configuration2.updateFrom(Configuration.generateDelta(configuration2, configuration));
        if (this.b == resources.getDisplayMetrics().densityDpi && (iUpdateFrom & this.a) == 0) {
            return false;
        }
        this.b = resources.getDisplayMetrics().densityDpi;
        return true;
    }

    public C0645w7(Context context, XmlResourceParser xmlResourceParser) {
        this.c = new ArrayList();
        this.b = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), Yi.g);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.a = typedArrayObtainStyledAttributes.getResourceId(index, this.a);
            } else if (index == 1) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.b);
                this.b = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new D7().e((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
