package com.android.launcher3.allapps;

import com.android.launcher3.model.data.AppInfo;
import java.util.ArrayList;
import java.util.List;

public class AppCategory {

    public String name;
    public List<AppInfo> apps = new ArrayList<>();

    public AppCategory(String name) {
        this.name = name;
    }

    public void addApp(AppInfo app) {
        apps.add(app);
    }
}
