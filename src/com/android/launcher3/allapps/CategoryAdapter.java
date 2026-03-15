package com.android.launcher3.allapps;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.android.launcher3.R;

import java.util.List;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.ViewHolder> {

    List<AppCategory> categories;

    public CategoryAdapter(List<AppCategory> categories) {
        this.categories = categories;
    }

    class ViewHolder extends RecyclerView.ViewHolder {

        TextView title;

        ViewHolder(View v) {
            super(v);
            title = v.findViewById(R.id.category_name);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.app_category_card, parent, false);

        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        holder.title.setText(categories.get(position).name);
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }
}
