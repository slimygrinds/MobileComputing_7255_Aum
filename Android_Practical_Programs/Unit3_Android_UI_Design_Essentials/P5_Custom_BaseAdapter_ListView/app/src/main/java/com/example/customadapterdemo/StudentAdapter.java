package com.example.customadapterdemo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

public class StudentAdapter extends BaseAdapter {

    private final Context context;
    private final String[] names;
    private final String[] courses;

    public StudentAdapter(Context context, String[] names, String[] courses) {
        this.context = context;
        this.names = names;
        this.courses = courses;
    }

    @Override
    public int getCount() {
        return names.length;
    }

    @Override
    public Object getItem(int position) {
        return names[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    // ViewHolder pattern: avoids repeated findViewById() calls
    static class ViewHolder {
        TextView txtName;
        TextView txtCourse;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_student, parent, false);
            holder = new ViewHolder();
            holder.txtName = convertView.findViewById(R.id.txtName);
            holder.txtCourse = convertView.findViewById(R.id.txtCourse);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.txtName.setText(names[position]);
        holder.txtCourse.setText(courses[position]);
        return convertView;
    }
}
