package com.android.launcher3.allapps;

import android.content.Context;
import com.android.launcher3.model.data.AppInfo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class CategoryManager {

    public static List<AppCategory> buildCategories(Context context, List<AppInfo> apps) {

        HashMap<String, AppCategory> map = new HashMap<>();

        map.put("Social", new AppCategory("Social"));
        map.put("Tools", new AppCategory("Tools"));
        map.put("Photography", new AppCategory("Photography"));
        map.put("Entertainment", new AppCategory("Entertainment"));

        for (AppInfo app : apps) {

            String pkg = app.componentName.getPackageName();

            if(pkg.contains("whatsapp") || pkg.contains("telegram"))
                map.get("Social").addApp(app);

            else if(pkg.contains("camera"))
                map.get("Photography").addApp(app);

            else if(pkg.contains("youtube"))
                map.get("Entertainment").addApp(app);

            else
                map.get("Tools").addApp(app);
        }

        return new ArrayList<>(map.values());
    }
}
