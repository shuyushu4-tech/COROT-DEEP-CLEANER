package com.corot.deepcleaner;

import android.app.Activity;
import android.os.Bundle;
import android.os.Build;
import android.os.Environment;
import android.text.format.Formatter;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import java.io.File;

public class MainActivity extends Activity {

    TextView info;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 40, 30, 30);

        TextView title = new TextView(this);
        title.setText("COROT DEEP CLEANER");
        title.setTextSize(24);
        layout.addView(title);

        info = new TextView(this);
        info.setTextSize(16);
        layout.addView(info);

        Button refresh = new Button(this);
        refresh.setText("刷新设备信息");
        layout.addView(refresh);

        Button clean = new Button(this);
        clean.setText("清理本工具缓存");
        layout.addView(clean);

        refresh.setOnClickListener(v -> showInfo());

        clean.setOnClickListener(v -> {
            clearCache(getCacheDir());
            clearCache(getCodeCacheDir());
            info.setText("本工具缓存清理完成！\n\n");
            showInfo();
        });

        setContentView(layout);
        showInfo();
    }

    void showInfo() {
        long free = Environment.getDataDirectory().getFreeSpace();

        info.setText(
            "\n设备：" + Build.MODEL +
            "\n系统：" + Build.VERSION.RELEASE +
            "\n设备代号：" + Build.DEVICE +
            "\n内部存储可用：" +
            Formatter.formatFileSize(this, free) +
            "\n\n清理范围仅限本工具自身缓存。"
        );
    }

    void clearCache(File dir) {
        if (dir == null || !dir.exists()) return;

        File[] files = dir.listFiles();

        if (files != null) {
            for (File file : files) {
                deleteFile(file);
            }
        }
    }

    void deleteFile(File file) {
        if (file.isDirectory()) {
            File[] children = file.listFiles();
            if (children != null) {
                for (File child : children) {
                    deleteFile(child);
                }
            }
        }
        file.delete();
    }
}