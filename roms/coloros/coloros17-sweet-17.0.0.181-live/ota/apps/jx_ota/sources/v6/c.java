package v6;

import android.content.Context;
import android.util.AttributeSet;
import android.view.InflateException;
import java.lang.reflect.Constructor;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c extends c7.g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f13368f = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashMap f13369g = new HashMap();
    public final Object[] c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f13370e;

    public c(Context context) {
        super(context.getResources(), 6);
        this.c = new Object[2];
        this.f13370e = context;
        this.d = a.class.getPackage().getName() + ".";
    }

    @Override // c7.g
    public final Object m(String str, AttributeSet attributeSet) {
        String str2 = this.d;
        Object[] objArr = this.c;
        String strConcat = (str2 == null || str.indexOf(46) != -1) ? str : str2.concat(str);
        HashMap map = f13369g;
        Constructor<?> constructor = (Constructor) map.get(strConcat);
        Context context = this.f13370e;
        if (constructor == null) {
            try {
                constructor = context.getClassLoader().loadClass(strConcat).getConstructor(f13368f);
                constructor.setAccessible(true);
                map.put(str, constructor);
            } catch (Exception e3) {
                throw new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + strConcat, e3);
            }
        }
        objArr[0] = context;
        objArr[1] = attributeSet;
        Object objNewInstance = constructor.newInstance(objArr);
        objArr[0] = null;
        objArr[1] = null;
        return objNewInstance;
    }
}
