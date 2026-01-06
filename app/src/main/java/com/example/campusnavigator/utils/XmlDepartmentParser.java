package com.example.campusnavigator.utils;

import android.content.Context;

import com.example.campusnavigator.R;
import com.example.campusnavigator.models.Department;

import org.xmlpull.v1.XmlPullParser;

import java.util.ArrayList;

public class XmlDepartmentParser {

    public static ArrayList<Department> loadDepartments(Context context) {

        ArrayList<Department> list = new ArrayList<>();

        try {
            XmlPullParser parser = context.getResources().getXml(R.xml.departments);

            String name = null, faculty = null, description = null;

            int eventType = parser.getEventType();

            while (eventType != XmlPullParser.END_DOCUMENT) {

                String tagName = parser.getName();

                if (eventType == XmlPullParser.START_TAG) {

                    if ("name".equals(tagName)) {
                        name = parser.nextText();
                    }
                    else if ("faculty".equals(tagName)) {
                        faculty = parser.nextText();
                    }
                    else if ("description".equals(tagName)) {
                        description = parser.nextText();
                    }

                } else if (eventType == XmlPullParser.END_TAG) {

                    if ("department".equals(tagName)) {
                        list.add(new Department(name, faculty, description));
                    }
                }

                eventType = parser.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
