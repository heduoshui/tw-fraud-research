package n;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import c.LaunchFix;
import d.v0;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import net.nimbus.note.app.BaseSupport;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uri f511b = Uri.parse("https://play.google.com/store");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Uri f512c = Uri.parse("https://play.google.com");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a.a f513a;

    public n(a.a aVar) {
        this.f513a = aVar;
    }

    public static void b(File file, PackageInstaller.Session session) throws IllegalAccessException, IOException, InvocationTargetException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 65536);
        try {
            OutputStream outputStreamOpenWrite = session.openWrite("base.apk", 0L, file.length());
            try {
                outputStreamOpenWrite.getClass();
                a.j.o(bufferedInputStream, outputStreamOpenWrite);
                session.fsync(outputStreamOpenWrite);
                outputStreamOpenWrite.close();
                bufferedInputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    a.j.k(outputStreamOpenWrite, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                a.j.k(bufferedInputStream, th3);
                throw th4;
            }
        }
    }

    public final void a(Context context, String str, v0 v0Var, b.h hVar) {
        String str2 = v0Var.f198c;
        File file = new File(str2);
        if (!file.isFile() || !file.canRead() || file.length() <= 0) {
            throw new IOException("APK 文件为空或不可读取：".concat(str2));
        }
        PackageInstaller packageInstaller = context.getPackageManager().getPackageInstaller();
        packageInstaller.getClass();
        String str3 = v0Var.f196a;
        long length = file.length();
        boolean z2 = ((f.a) this.f513a.b()).f211a;
        PackageInstaller.SessionParams sessionParams = new PackageInstaller.SessionParams(1);
        sessionParams.setAppPackageName(str3);
        sessionParams.setSize(length);
        if (z2) {
            sessionParams.setOriginatingUri(f511b);
        }
        if (z2) {
            sessionParams.setReferrerUri(f512c);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            sessionParams.setInstallReason(4);
            LaunchFix.tuneSessionParams(sessionParams);
        }
        int iCreateSession = packageInstaller.createSession(sessionParams);
        hVar.l(Integer.valueOf(iCreateSession));
        try {
            PackageInstaller.Session sessionOpenSession = packageInstaller.openSession(iCreateSession);
            try {
                sessionOpenSession.getClass();
                b(file, sessionOpenSession);
                Intent intent = new Intent(context, (Class<?>) BaseSupport.class);
                intent.setAction("net.nimbus.note.app.install.SESSION_INSTALL_RESULT");
                intent.putExtra("net.nimbus.note.app.install.OPERATION_ID", str);
                intent.putExtra("net.nimbus.note.app.install.SESSION_ID", iCreateSession);
                PendingIntent broadcast = PendingIntent.getBroadcast(context, iCreateSession, intent, i2 >= 31 ? 167772160 : 134217728);
                broadcast.getClass();
                sessionOpenSession.commit(broadcast.getIntentSender());
                sessionOpenSession.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    a.j.k(sessionOpenSession, th);
                    throw th2;
                }
            }
        } catch (Exception e2) {
            try {
                packageInstaller.abandonSession(iCreateSession);
            } catch (RuntimeException e3) {
                Log.w("SessionPackageInstaller", "放弃安装 Session 失败", e3);
            }
            throw e2;
        }
    }
}
