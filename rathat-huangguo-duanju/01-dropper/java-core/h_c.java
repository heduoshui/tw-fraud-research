package h;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import net.nimbus.note.app.CalendarProvider;
import net.nimbus.note.app.UploadModel;
import p.AccWatcher;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/dex/classes.dex */
public final class c implements kotlinx.coroutines.flow.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f256b;

    public c(File file) throws IOException {
        this.f255a = 5;
        file.getClass();
        File canonicalFile = file.getCanonicalFile();
        if (canonicalFile.isDirectory()) {
            this.f256b = canonicalFile;
        } else {
            throw new IOException("Vault 目录不存在：" + file);
        }
    }

    public static void e(Context context) {
        Context applicationContext = context.getApplicationContext();
        UploadModel uploadModel = UploadModel.f589f;
        UploadModel uploadModel2 = UploadModel.f589f;
        if (uploadModel2 == null) {
            UploadModel.f590g = false;
            applicationContext.stopService(new Intent(applicationContext, (Class<?>) UploadModel.class));
        } else {
            UploadModel.f590g = false;
            try {
                ParcelFileDescriptor parcelFileDescriptor = uploadModel2.f593c;
                if (parcelFileDescriptor != null) {
                    parcelFileDescriptor.close();
                }
            } catch (IOException e2) {
                Log.w("BlockingVpnService", "关闭 VPN 接口失败", e2);
            }
            uploadModel2.f593c = null;
            AccWatcher.scheduleStopService(uploadModel2);
        }
        applicationContext.getClass();
        applicationContext.getApplicationContext().getSharedPreferences("shell_vpn_protected_package", 0).edit().clear().apply();
    }

    public String a(File file, String str) throws Exception {
        CalendarProvider calendarProvider = (CalendarProvider) this.f256b;
        if (!file.isFile() || file.length() <= 0) {
            throw new IOException("子包 APK 不存在或为空");
        }
        String string = q0.k.t0(str).toString();
        if (string.length() == 0) {
            string = "child.apk";
        }
        if (Build.VERSION.SDK_INT < 29) {
            File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
            if (!externalStoragePublicDirectory.isDirectory() && !externalStoragePublicDirectory.mkdirs()) {
                throw new IOException("无法访问系统下载目录");
            }
            File file2 = new File(externalStoragePublicDirectory, string);
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    a.j.o(fileInputStream, fileOutputStream);
                    fileOutputStream.close();
                    fileInputStream.close();
                    MediaScannerConnection.scanFile(calendarProvider, new String[]{file2.getAbsolutePath()}, new String[]{"application/vnd.android.package-archive"}, null);
                    return string;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        a.j.k(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    a.j.k(fileInputStream, th3);
                    throw th4;
                }
            }
        }
        ContentResolver contentResolver = calendarProvider.getContentResolver();
        contentResolver.delete(MediaStore.Downloads.EXTERNAL_CONTENT_URI, "_display_name=?", new String[]{string});
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", string);
        contentValues.put("mime_type", "application/vnd.android.package-archive");
        contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS);
        contentValues.put("is_pending", (Integer) 1);
        Uri uriInsert = contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null) {
            throw new IOException("无法在系统下载目录创建文件");
        }
        try {
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
            if (outputStreamOpenOutputStream == null) {
                throw new IOException("无法写入系统下载目录");
            }
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                try {
                    a.j.o(fileInputStream2, outputStreamOpenOutputStream);
                    outputStreamOpenOutputStream.close();
                    fileInputStream2.close();
                    contentValues.clear();
                    contentValues.put("is_pending", (Integer) 0);
                    contentResolver.update(uriInsert, contentValues, null, null);
                    return string;
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        a.j.k(outputStreamOpenOutputStream, th5);
                        throw th6;
                    }
                }
            } catch (Throwable th7) {
                try {
                    throw th7;
                } catch (Throwable th8) {
                    a.j.k(fileInputStream2, th7);
                    throw th8;
                }
            }
        } catch (Exception e2) {
            contentResolver.delete(uriInsert, null, null);
            if (e2 instanceof IOException) {
                throw e2;
            }
            throw new IOException("导出子包失败", e2);
        }
    }

    @Override // kotlinx.coroutines.flow.a
    public Object b(kotlinx.coroutines.flow.b bVar, z.d dVar) {
        switch (this.f255a) {
            case 2:
                ((kotlinx.coroutines.flow.h) this.f256b).b(bVar, dVar);
                break;
            default:
                ((kotlinx.coroutines.flow.l) this.f256b).b(bVar, dVar);
                break;
        }
        return a0.a.f34b;
    }

    public String c(String str) throws IllegalAccessException, IOException, InvocationTargetException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(d(str)), 65536);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            a.j.o(bufferedInputStream, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArray.getClass();
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            String str2 = new String(byteArray, charset);
            bufferedInputStream.close();
            return str2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a.j.k(bufferedInputStream, th);
                throw th2;
            }
        }
    }

    public File d(String str) throws IOException {
        File file = (File) this.f256b;
        if (q0.k.p0(str) || q0.k.i0(str, (char) 0) || new File(str).isAbsolute()) {
            throw new IOException("Vault 相对路径无效");
        }
        File canonicalFile = new File(file, str).getCanonicalFile();
        String str2 = file.getPath() + File.separator;
        String path = canonicalFile.getPath();
        path.getClass();
        if (!path.startsWith(str2)) {
            throw new IOException("Vault 路径越界：".concat(str));
        }
        if (canonicalFile.isFile()) {
            return canonicalFile;
        }
        throw new FileNotFoundException("Vault 文件不存在：".concat(str));
    }

    public String toString() {
        switch (this.f255a) {
            case 4:
                return "<" + ((String) this.f256b) + '>';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ c(int i2, Object obj) {
        this.f255a = i2;
        this.f256b = obj;
    }
}
