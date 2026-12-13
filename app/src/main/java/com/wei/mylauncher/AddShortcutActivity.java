package com.wei.mylauncher;

import android.app.Activity;
import android.content.Context;
import android.content.pm.LauncherApps;
import android.content.pm.ShortcutInfo;
import android.os.Bundle;
import android.widget.Toast;

/**
 * 接收「加到主畫面」的要求（例如 Chrome 網頁、App 的捷徑）。
 * 瀏覽器已經問過你一次了，所以這裡直接加入，不再多問。
 */
public class AddShortcutActivity extends Activity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        try {
            LauncherApps la = (LauncherApps) getSystemService(Context.LAUNCHER_APPS_SERVICE);
            LauncherApps.PinItemRequest req = la.getPinItemRequest(getIntent());
            if (req != null && req.isValid()
                    && req.getRequestType() == LauncherApps.PinItemRequest.REQUEST_TYPE_SHORTCUT) {
                ShortcutInfo si = req.getShortcutInfo();
                if (si != null && req.accept()) {
                    MainActivity.addPinnedShortcut(this, si);
                    CharSequence lb = si.getShortLabel();
                    Toast.makeText(this, "已把「" + (lb == null ? "捷徑" : lb) + "」加到主畫面", Toast.LENGTH_SHORT).show();
                }
            } else if (req != null && req.getRequestType() == LauncherApps.PinItemRequest.REQUEST_TYPE_APPWIDGET) {
                Toast.makeText(this, "請到左滑頁「＋ 新增項目」加入小工具", Toast.LENGTH_LONG).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "加入主畫面失敗", Toast.LENGTH_SHORT).show();
        }
        finish();
    }
}
