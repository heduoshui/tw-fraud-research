package f;

import j0.g;
import j0.j;
import java.util.regex.Pattern;
import q0.k;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f215c = new j("^https?://\\S+$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f217b;

    public c(b bVar, String str) {
        this.f216a = bVar;
        this.f217b = str;
        if (str != null) {
            if (!str.equals(k.t0(str).toString())) {
                g0.j.e("launch.webUrl 不允许首尾空白");
                throw null;
            }
            if (str.length() > 2048) {
                g0.j.e("launch.webUrl 超过 2048 字符");
                throw null;
            }
            j jVar = f215c;
            jVar.getClass();
            if (!((Pattern) jVar.f324c).matcher(str).matches()) {
                g0.j.e("launch.webUrl 必须是 http(s) 地址");
                throw null;
            }
        }
        if (bVar == b.f214d && str == null) {
            g0.j.e("launch.mode=accessibility-web 时 webUrl 不能为空");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f216a == cVar.f216a && g.a(this.f217b, cVar.f217b);
    }

    public final int hashCode() {
        int iHashCode = this.f216a.hashCode() * 31;
        String str = this.f217b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "LaunchPolicy(mode=" + this.f216a + ", webUrl=" + this.f217b + ")";
    }

    public /* synthetic */ c() {
        this(b.f213c, null);
    }
}
