package com.heytap.mcssdk.c;

import com.heytap.mcssdk.constant.MessageConstant;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b extends f7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4992a = "&";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f4994c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f4995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f4997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f4998h = -2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f4999i;
    private String j;

    public String a() {
        return this.f4993b;
    }

    public String b() {
        return this.f4994c;
    }

    public String c() {
        return this.d;
    }

    public String d() {
        return this.f4995e;
    }

    public int e() {
        return this.f4996f;
    }

    public String f() {
        return this.f4997g;
    }

    public int g() {
        return this.f4998h;
    }

    @Override // f7.a
    public int getType() {
        return MessageConstant.MessageType.MESSAGE_CALL_BACK;
    }

    public String h() {
        return this.j;
    }

    public String i() {
        return this.f4999i;
    }

    public String toString() {
        return "CallBackResult{, mRegisterID='" + this.d + "', mSdkVersion='" + this.f4995e + "', mCommand=" + this.f4996f + "', mContent='" + this.f4997g + "', mAppPackage=" + this.f4999i + "', mResponseCode=" + this.f4998h + ", miniProgramPkg=" + this.j + '}';
    }

    public static <T> String a(List<T> list) {
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(f4992a);
        }
        return sb.toString();
    }

    public void b(int i7) {
        this.f4998h = i7;
    }

    public void c(String str) {
        this.d = str;
    }

    public void d(String str) {
        this.f4995e = str;
    }

    public void e(String str) {
        this.f4997g = str;
    }

    public void f(String str) {
        this.j = str;
    }

    public void g(String str) {
        this.f4999i = str;
    }

    public void a(int i7) {
        this.f4996f = i7;
    }

    public void b(String str) {
        this.f4994c = str;
    }

    public void a(String str) {
        this.f4993b = str;
    }
}
