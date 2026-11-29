package d3;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public final class b implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5358c;

    public /* synthetic */ b(int i7, Object obj, Object obj2) {
        this.f5356a = i7;
        this.f5358c = obj;
        this.f5357b = obj2;
    }

    @Override // d3.s
    public final boolean a(Object obj) {
        switch (this.f5356a) {
            case 0:
                Uri uri = (Uri) obj;
                return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
            case 1:
                return true;
            case 2:
                ArrayList arrayList = (ArrayList) this.f5358c;
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj2 = arrayList.get(i7);
                    i7++;
                    if (((s) obj2).a(obj)) {
                        return true;
                    }
                }
                return false;
            case 3:
                return true;
            default:
                Uri uri2 = (Uri) obj;
                return "android.resource".equals(uri2.getScheme()) && ((Context) this.f5358c).getPackageName().equals(uri2.getAuthority());
        }
    }

    /* JADX WARN: Type inference failed for: r8v4, types: [d3.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2, types: [d3.a, java.lang.Object] */
    @Override // d3.s
    public final r b(Object obj, int i7, int i10, x2.i iVar) {
        r rVarB;
        Uri uri;
        switch (this.f5356a) {
            case 0:
                Uri uri2 = (Uri) obj;
                return new r(new r3.b(uri2), this.f5357b.j((AssetManager) this.f5358c, uri2.toString().substring(22)));
            case 1:
                Integer num = (Integer) obj;
                Resources.Theme theme = (Resources.Theme) iVar.c(i3.c.f6365b);
                return new r(new r3.b(num), new f(theme, theme != null ? theme.getResources() : ((Context) this.f5358c).getResources(), this.f5357b, num.intValue()));
            case 2:
                ArrayList arrayList = (ArrayList) this.f5358c;
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(size);
                x2.f fVar = null;
                for (int i11 = 0; i11 < size; i11++) {
                    s sVar = (s) arrayList.get(i11);
                    if (sVar.a(obj) && (rVarB = sVar.b(obj, i7, i10, iVar)) != null) {
                        arrayList2.add(rVarB.f5398c);
                        fVar = rVarB.f5396a;
                    }
                }
                if (arrayList2.isEmpty() || fVar == null) {
                    return null;
                }
                return new r(fVar, new w(arrayList2, (t8.a) this.f5357b));
            case 3:
                Integer num2 = (Integer) obj;
                Resources resources = (Resources) this.f5357b;
                try {
                    uri = Uri.parse("android.resource://" + resources.getResourcePackageName(num2.intValue()) + IOUtils.DIR_SEPARATOR_UNIX + resources.getResourceTypeName(num2.intValue()) + IOUtils.DIR_SEPARATOR_UNIX + resources.getResourceEntryName(num2.intValue()));
                    break;
                } catch (Resources.NotFoundException e10) {
                    if (Log.isLoggable("ResourceLoader", 5)) {
                        Log.w("ResourceLoader", "Received invalid resource id: " + num2, e10);
                    }
                    uri = null;
                }
                if (uri == null) {
                    return null;
                }
                return ((s) this.f5358c).b(uri, i7, i10, iVar);
            default:
                Uri uri3 = (Uri) obj;
                List<String> pathSegments = uri3.getPathSegments();
                int size2 = pathSegments.size();
                s sVar2 = (s) this.f5357b;
                r rVarB2 = null;
                if (size2 == 1) {
                    try {
                        int i12 = Integer.parseInt(uri3.getPathSegments().get(0));
                        if (i12 != 0) {
                            rVarB2 = sVar2.b(Integer.valueOf(i12), i7, i10, iVar);
                        } else if (Log.isLoggable("ResourceUriLoader", 5)) {
                            Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri3);
                        }
                        return rVarB2;
                    } catch (NumberFormatException e11) {
                        if (!Log.isLoggable("ResourceUriLoader", 5)) {
                            return rVarB2;
                        }
                        Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri3, e11);
                        return rVarB2;
                    }
                }
                if (pathSegments.size() != 2) {
                    if (!Log.isLoggable("ResourceUriLoader", 5)) {
                        return null;
                    }
                    Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri3);
                    return null;
                }
                List<String> pathSegments2 = uri3.getPathSegments();
                String str = pathSegments2.get(0);
                String str2 = pathSegments2.get(1);
                Context context = (Context) this.f5358c;
                int identifier = context.getResources().getIdentifier(str2, str, context.getPackageName());
                if (identifier != 0) {
                    return sVar2.b(Integer.valueOf(identifier), i7, i10, iVar);
                }
                if (!Log.isLoggable("ResourceUriLoader", 5)) {
                    return null;
                }
                Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri3);
                return null;
        }
    }

    public String toString() {
        switch (this.f5356a) {
            case 2:
                return "MultiModelLoader{modelLoaders=" + Arrays.toString(((ArrayList) this.f5358c).toArray()) + '}';
            default:
                return super.toString();
        }
    }

    public b(Resources resources, s sVar) {
        this.f5356a = 3;
        this.f5357b = resources;
        this.f5358c = sVar;
    }

    public b(Context context, g gVar) {
        this.f5356a = 1;
        this.f5358c = context.getApplicationContext();
        this.f5357b = gVar;
    }

    public b(Context context, s sVar) {
        this.f5356a = 4;
        this.f5358c = context.getApplicationContext();
        this.f5357b = sVar;
    }
}
