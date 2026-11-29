package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import okhttp3.Authenticator;
import okhttp3.Dns;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k3 implements Authenticator, Dns, a8 {
    public static /* synthetic */ void A(String str) {
        throw new Error(str);
    }

    public static /* synthetic */ void B(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void C(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void d() throws EOFException {
        throw new EOFException();
    }

    public static /* synthetic */ void e(int i, String str) throws IOException {
        throw new IOException(str + i);
    }

    public static /* synthetic */ void f(long j) {
        throw new ArithmeticException("The byte count " + j + ((Object) " is too large to be converted to an int"));
    }

    public static /* synthetic */ void g(Object obj, Object obj2) {
        throw new Error("Trying to rewrite " + obj + obj2);
    }

    public static /* synthetic */ void h(Object obj, Object obj2, int i) {
        throw new Error("Trying to rewrite " + obj + obj2 + i + ((Object) " but this won't fit in the rewrite array"));
    }

    public static /* synthetic */ void i(Object obj, Object obj2, Object obj3, Throwable th) {
        throw new q8("Failed parsing '" + obj + obj2 + obj3, th);
    }

    public static /* synthetic */ void j(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void k(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void l(String str, int i, Object obj, int i2) throws IOException {
        throw new IOException(str + i + obj + i2);
    }

    public static /* synthetic */ void m(String str, long j) throws IOException {
        throw new IOException(str + j);
    }

    public static /* synthetic */ void n(String str, Object obj, Object obj2) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void o(String str, Object obj, Object obj2, long j) throws IOException {
        throw new IOException(str + obj + obj2 + j);
    }

    public static /* synthetic */ void p(String str, Object obj, Object obj2, Object obj3) {
        throw new q8(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void q(int i, String str) {
        throw new IllegalStateException(str + i);
    }

    public static /* synthetic */ void r(Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void s(Object obj, String str) {
        throw new q8(str + ((Object) obj.toString()));
    }

    public static /* synthetic */ void t(String str) {
        throw new NullPointerException(str);
    }

    public static /* synthetic */ void u(String str, Object obj, Object obj2) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    public static /* synthetic */ void v(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void w(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void x(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void y(String str) throws IOException {
        throw new IOException(str);
    }

    public static /* synthetic */ void z(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    @Override // defpackage.a8
    public Object a(ve veVar) {
        return gb.a;
    }

    @Override // okhttp3.Authenticator
    public Request authenticate(Route route, Response response) {
        return Authenticator.lambda$static$0(route, response);
    }

    @Override // okhttp3.Dns
    public List lookup(String str) {
        return Dns.lambda$static$0(str);
    }
}
