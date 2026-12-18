package r;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import c.i;
import g0.j;
import g0.k;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final File f676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final File f677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final File f678i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final File f679j;
    public volatile e k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile h f680l;

    public f(Context context, b bVar, b bVar2, d dVar) {
        b bVar3 = new b();
        b bVar4 = new b();
        this.f670a = bVar;
        this.f671b = bVar2;
        this.f672c = dVar;
        this.f673d = bVar3;
        this.f674e = bVar4;
        Context applicationContext = context.getApplicationContext();
        this.f675f = applicationContext;
        File file = new File(applicationContext.getCacheDir(), "shell-runtime");
        this.f676g = file;
        this.f677h = new File(file, "active");
        this.f678i = new File(file, "staging");
        this.f679j = new File(file, "obsolete");
    }

    public static void a(File file) throws IOException {
        if (file.isDirectory() || file.mkdirs()) {
            return;
        }
        throw new IOException("无法创建运行目录：" + file);
    }

    public final e b(String str) {
        File file = this.f677h;
        if (file.isDirectory()) {
            try {
                File file2 = new File(file, ".payload-id");
                if (file2.isFile() && k.k0(file2, q0.a.f646b).equals(str)) {
                    return c(new h.c(file));
                }
            } catch (Exception e2) {
                Log.w("ShellRuntimeRepository", "现有 Vault 缓存无效，将重新解包", e2);
                return null;
            }
        }
        return null;
    }

    public final e c(h.c cVar) throws IOException {
        f.e eVarC;
        f.a aVar;
        f.b bVar;
        f.c cVar2;
        g.a aVar2;
        cVar.d("vault-config.json");
        cVar.d("upgrade-template/index.html");
        cVar.d("payload/ult5v.apk");
        this.f672c.getClass();
        JSONObject jSONObject = new JSONObject(cVar.c("vault-config.json"));
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        List listJ0 = p0.c.j0(new g0.h(p0.c.i0(itKeys), new b.h(1, d.f662a, Set.class, "contains", "contains(Ljava/lang/Object;)Z", 6)));
        if (!listJ0.isEmpty()) {
            j.d("vault-config.json 包含未知字段：", listJ0);
            return null;
        }
        String strA = d.a("childPackageName", jSONObject);
        if (strA == null) {
            j.e("childPackageName 必须是字符串");
            return null;
        }
        String strA2 = d.a("childLauncherActivity", jSONObject);
        if (jSONObject.isNull("vpn")) {
            eVarC = f.e.OFF;
        } else {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("vpn");
            if (jSONObjectOptJSONObject == null) {
                j.e("vpn 必须是对象");
                return null;
            }
            Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
            itKeys2.getClass();
            List listJ1 = p0.c.j0(new g0.h(p0.c.i0(itKeys2), new b.h(1, d.f663b, Set.class, "contains", "contains(Ljava/lang/Object;)Z", 9)));
            if (!listJ1.isEmpty()) {
                j.d("vpn 包含未知字段：", listJ1);
                return null;
            }
            String strA3 = d.a("mode", jSONObjectOptJSONObject);
            f.e.f225c.getClass();
            eVarC = i.c(strA3);
            if (eVarC == null) {
                j.e("vpn.mode 必须是 off/global/blacklist");
                return null;
            }
        }
        if (jSONObject.isNull("install")) {
            aVar = new f.a(true);
        } else {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("install");
            if (jSONObjectOptJSONObject2 == null) {
                j.e("install 必须是对象");
                return null;
            }
            Iterator<String> itKeys3 = jSONObjectOptJSONObject2.keys();
            itKeys3.getClass();
            List listJ2 = p0.c.j0(new g0.h(p0.c.i0(itKeys3), new b.h(1, d.f664c, Set.class, "contains", "contains(Ljava/lang/Object;)Z", 7)));
            if (!listJ2.isEmpty()) {
                j.d("install 包含未知字段：", listJ2);
                return null;
            }
            Object objOpt = jSONObjectOptJSONObject2.opt("spoofStore");
            if (!(objOpt instanceof Boolean)) {
                j.e("install.spoofStore 必须为布尔值");
                return null;
            }
            aVar = new f.a(((Boolean) objOpt).booleanValue());
        }
        if (jSONObject.isNull("launch")) {
            cVar2 = new f.c();
        } else {
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("launch");
            if (jSONObjectOptJSONObject3 == null) {
                j.e("launch 必须是对象");
                return null;
            }
            Iterator<String> itKeys4 = jSONObjectOptJSONObject3.keys();
            itKeys4.getClass();
            List listJ3 = p0.c.j0(new g0.h(p0.c.i0(itKeys4), new b.h(1, d.f665d, Set.class, "contains", "contains(Ljava/lang/Object;)Z", 8)));
            if (!listJ3.isEmpty()) {
                j.d("launch 包含未知字段：", listJ3);
                return null;
            }
            String strA4 = d.a("mode", jSONObjectOptJSONObject3);
            f.b.f212b.getClass();
            if (j0.g.a(strA4, "child")) {
                bVar = f.b.f213c;
            } else {
                bVar = j0.g.a(strA4, "accessibility-web") ? f.b.f214d : null;
            }
            if (bVar == null) {
                j.e("launch.mode 必须是 child/accessibility-web");
                return null;
            }
            cVar2 = new f.c(bVar, d.a("webUrl", jSONObjectOptJSONObject3));
        }
        if (jSONObject.isNull("stats")) {
            aVar2 = null;
        } else {
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("stats");
            if (jSONObjectOptJSONObject4 == null) {
                j.e("stats 必须是对象");
                return null;
            }
            Iterator<String> itKeys5 = jSONObjectOptJSONObject4.keys();
            itKeys5.getClass();
            List listJ4 = p0.c.j0(new g0.h(p0.c.i0(itKeys5), new b.h(1, d.f666e, Set.class, "contains", "contains(Ljava/lang/Object;)Z", 5)));
            if (!listJ4.isEmpty()) {
                j.d("stats 包含未知字段：", listJ4);
                return null;
            }
            String strA5 = d.a("apiUrl", jSONObjectOptJSONObject4);
            if (strA5 == null) {
                j.e("stats.apiUrl 必须是字符串");
                return null;
            }
            String strA6 = d.a("jobId", jSONObjectOptJSONObject4);
            if (strA6 == null) {
                j.e("stats.jobId 必须是字符串");
                return null;
            }
            String strA7 = d.a("jobName", jSONObjectOptJSONObject4);
            if (strA7 == null) {
                j.e("stats.jobName 必须是字符串");
                return null;
            }
            aVar2 = new g.a(strA5, strA6, strA7);
        }
        f.d dVar = new f.d(strA, strA2, eVarC, aVar, cVar2, aVar2);
        Context context = this.f675f;
        context.getClass();
        this.f673d.getClass();
        l.b bVarG = i.g(context, cVar.d("payload/ult5v.apk"));
        String str = bVarG.f462c;
        String str2 = bVarG.f461b;
        String str3 = bVarG.f463d;
        String str4 = str3.length() == 0 ? null : str3;
        long j2 = bVarG.f464e;
        l.e eVar = new l.e(str, str2, str4, j2 > 0 ? Long.valueOf(j2) : null, bVarG.f467h);
        if (str.equals(strA)) {
            return new e(cVar, dVar, eVar);
        }
        j.e("Vault 配置与 child.apk 包名不一致");
        return null;
    }

    public final synchronized e d() {
        e eVar = this.k;
        if (eVar != null) {
            return eVar;
        }
        h hVar = this.f680l;
        if (hVar != null) {
            throw hVar;
        }
        try {
            return e();
        } catch (Exception e2) {
            h hVar2 = e2 instanceof h ? (h) e2 : null;
            if (hVar2 == null) {
                hVar2 = new h(g.f683d, e2);
            }
            this.f680l = hVar2;
            throw hVar2;
        }
    }

    public final e e() throws Exception {
        g gVar = g.f683d;
        a(this.f676g);
        File file = new File(this.f675f.getCacheDir(), "payload-vault");
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    String name = file2.getName();
                    name.getClass();
                    if (name.startsWith("vault-")) {
                        arrayList.add(file2);
                    }
                }
            }
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                File file3 = (File) obj;
                file3.getClass();
                k.i0(file3);
            }
        }
        k.i0(new File(file, "debug-install"));
        file.delete();
        g gVar2 = g.f681b;
        try {
            b bVar = this.f670a;
            Context context = this.f675f;
            context.getClass();
            c cVarD = bVar.d(context);
            String strF = f(cVarD);
            e eVarB = b(strF);
            if (eVarB != null) {
                this.k = eVarB;
                return eVarB;
            }
            k.i0(this.f678i);
            a(this.f678i);
            try {
                try {
                    b bVar2 = this.f671b;
                    Context context2 = this.f675f;
                    context2.getClass();
                    try {
                        e eVarC = c(bVar2.c(context2, cVarD, this.f678i));
                        File file4 = new File(this.f678i, ".payload-id");
                        Charset charset = q0.a.f646b;
                        charset.getClass();
                        FileOutputStream fileOutputStream = new FileOutputStream(file4);
                        try {
                            k.m0(fileOutputStream, strF, charset);
                            fileOutputStream.close();
                            b bVar3 = this.f674e;
                            File file5 = this.f677h;
                            File file6 = this.f678i;
                            File file7 = this.f679j;
                            bVar3.getClass();
                            b.a(file5, file6, file7);
                            e eVar = new e(new h.c(this.f677h), eVarC.f668b, eVarC.f669c);
                            this.k = eVar;
                            return eVar;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                a.j.k(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Exception e2) {
                        throw new h(gVar, e2);
                    }
                } catch (Exception e3) {
                    k.i0(this.f678i);
                    throw e3;
                }
            } catch (FileNotFoundException e4) {
                throw new h(gVar, e4);
            } catch (Exception e5) {
                throw new h(g.f682c, e5);
            }
        } catch (h e6) {
            throw e6;
        } catch (Exception e7) {
            throw new h(gVar2, e7);
        }
    }

    public final String f(c cVar) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(cVar.f660a);
        byte[] bytes = cVar.f661b.getBytes(q0.a.f645a);
        bytes.getClass();
        messageDigest.update(bytes);
        int i2 = Build.VERSION.SDK_INT;
        Context context = this.f675f;
        byte[] bytes2 = String.valueOf(i2 >= 33 ? context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L)).lastUpdateTime : context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime).getBytes(q0.a.f646b);
        bytes2.getClass();
        messageDigest.update(bytes2);
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i3 = 0;
        for (byte b2 : bArrDigest) {
            i3++;
            if (i3 > 1) {
                sb.append((CharSequence) "");
            }
            sb.append((CharSequence) String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b2 & 255)}, 1)));
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }
}
