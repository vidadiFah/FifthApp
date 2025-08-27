package com.example.fifthapp;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fifthapp.databinding.ItemCategoryBinding;
import com.example.fifthapp.databinding.ItemDishBinding;

import java.util.ArrayList;

public class DishAdapter extends RecyclerView.Adapter<DishAdapter.DishViewHolder> {

    private ArrayList<Dish> dishes;

    public DishAdapter(ArrayList<Dish> dishes) {
        this.dishes = dishes;
    }

    @NonNull
    @Override
    public DishViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemDishBinding binding = ItemDishBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false
        );
        return new DishViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull DishViewHolder holder, int position) {
        holder.bind(dishes.get(position));
    }

    @Override
    public int getItemCount() {
        return dishes.size();
    }

    public static class DishViewHolder extends RecyclerView.ViewHolder{
        private ItemDishBinding binding;

        public DishViewHolder(ItemDishBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(Dish dish){
            binding.dishName.setText(dish.getName());
            binding.dishPrice.setText(String.valueOf(dish.getPrice()));
            binding.dishImage.setImageResource(dish.getImageResId());
        }
    }
}