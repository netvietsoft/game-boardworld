package f9;

import d3.g;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class f {
    public static void a(String str, Object... objArr) {
        com.mygdx.b bVar = (com.mygdx.b) g.f64387a.j();
        if (bVar == null || bVar.f60723d == null) {
            return;
        }
        HashMap map = new HashMap();
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (i11 >= objArr.length) {
                bVar.f60723d.b(str, map);
                return;
            }
            String strValueOf = String.valueOf(objArr[i10]);
            Object obj = objArr[i11];
            if (obj != null) {
                map.put(strValueOf, obj);
                if (obj instanceof Number) {
                    map.put(strValueOf + "_string", String.valueOf(obj));
                }
            }
            i10 += 2;
        }
    }
}
