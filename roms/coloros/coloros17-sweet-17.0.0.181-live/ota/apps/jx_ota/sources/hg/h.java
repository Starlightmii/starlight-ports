package hg;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f9719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9720b;
    public String c;

    public h(ArrayList arrayList) {
        this.f9719a = arrayList;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object proxy, Method method, Object[] objArr) {
        kotlin.jvm.internal.j.g(proxy, "proxy");
        kotlin.jvm.internal.j.g(method, "method");
        if (objArr == null) {
            objArr = new Object[0];
        }
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (kotlin.jvm.internal.j.b(name, "supports") && kotlin.jvm.internal.j.b(Boolean.TYPE, returnType)) {
            return Boolean.TRUE;
        }
        if (kotlin.jvm.internal.j.b(name, "unsupported") && kotlin.jvm.internal.j.b(Void.TYPE, returnType)) {
            this.f9720b = true;
            return null;
        }
        boolean zB = kotlin.jvm.internal.j.b(name, "protocols");
        ArrayList arrayList = this.f9719a;
        if (zB && objArr.length == 0) {
            return arrayList;
        }
        if ((kotlin.jvm.internal.j.b(name, "selectProtocol") || kotlin.jvm.internal.j.b(name, "select")) && String.class.equals(returnType) && objArr.length == 1) {
            Object obj = objArr[0];
            if (obj instanceof List) {
                kotlin.jvm.internal.j.e(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                List list = (List) obj;
                int size = list.size();
                if (size >= 0) {
                    int i9 = 0;
                    while (true) {
                        Object obj2 = list.get(i9);
                        kotlin.jvm.internal.j.e(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj2;
                        if (arrayList.contains(str)) {
                            this.c = str;
                            return str;
                        }
                        if (i9 != size) {
                            i9++;
                        }
                    }
                }
                String str2 = (String) arrayList.get(0);
                this.c = str2;
                return str2;
            }
        }
        if ((!kotlin.jvm.internal.j.b(name, "protocolSelected") && !kotlin.jvm.internal.j.b(name, "selected")) || objArr.length != 1) {
            return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
        }
        Object obj3 = objArr[0];
        kotlin.jvm.internal.j.e(obj3, "null cannot be cast to non-null type kotlin.String");
        this.c = (String) obj3;
        return null;
    }
}
