package com.example.fifthapp;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fifthapp.databinding.ItemCategoryBinding;

import java.util.ArrayList;

public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder> {

    private ArrayList<Category> categories;
    private ArrayList<Category> allCategories;
    private RecyclerView recyclerView;

    public CategoryAdapter(ArrayList<Category> categories, RecyclerView recyclerView) {
        this.categories = categories;
        this.allCategories = new ArrayList<>(categories);
        this.recyclerView = recyclerView;
    }

    @NonNull
    @Override
    public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCategoryBinding binding = ItemCategoryBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false
        );
        return new CategoryViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
        holder.bind(categories.get(position), position);
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    public class CategoryViewHolder extends RecyclerView.ViewHolder {
        private ItemCategoryBinding binding;

        public CategoryViewHolder(ItemCategoryBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Category category, int position) {
            binding.categName.setText(category.getName());
            binding.categImage.setImageResource(category.getImageResId());


            if (category.isSelected()) {
                binding.categoryFrame.setImageDrawable(null);
                binding.categoryFrame.setBackgroundResource(R.drawable.ic_category_frame_selected);
                binding.categName.setTextColor(ContextCompat.getColor(binding.getRoot().getContext(), R.color.red));
                binding.categImage.setColorFilter(ContextCompat.getColor(binding.getRoot().getContext(), R.color.red));
            } else {
                binding.categoryFrame.setImageDrawable(null);
                binding.categoryFrame.setBackgroundResource(R.drawable.ic_category_frame);
                binding.categName.setTextColor(ContextCompat.getColor(binding.getRoot().getContext(), R.color.gray_dark));
                binding.categImage.setColorFilter(ContextCompat.getColor(binding.getRoot().getContext(), R.color.gray_dark));
            }

            binding.getRoot().setOnClickListener(view -> selectCategory(position));
        }

        private void selectCategory(int position) {
            for (Category c : categories) c.setSelected(false);
            Category category = categories.get(position);
            category.setSelected(true);
            categories.remove(position);
            categories.add(0, category);
            notifyDataSetChanged();
            recyclerView.scrollToPosition(0);
        }
    }

    public void filter(String text){
        categories.clear();
        if(text.isEmpty()){
            categories.addAll(allCategories);
        } else {
            text = text.toLowerCase();
            for(Category c : allCategories){
                if (c.getName().toLowerCase().contains(text)) {
                    categories.add(c);
                }
            }
        }

        if(!categories.isEmpty()){
            for (Category c : categories){
                c.setSelected(false);
                categories.get(0).setSelected(true);
            }
        }

        notifyDataSetChanged();
        recyclerView.scrollToPosition(0);
    }
}
