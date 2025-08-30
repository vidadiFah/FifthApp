package com.example.fifthapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.fifthapp.databinding.ActivityMainBinding;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        EdgeToEdge.enable(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Category category1 = new Category("Burgers", R.drawable.ic_burger);
        Category category2 = new Category("Pizza", R.drawable.ic_pizza);
        Category category3 = new Category("Chicken", R.drawable.ic_chicken);
        Category category4 = new Category("Stakes", R.drawable.ic_stake);
        Category category5 = new Category("Fish", R.drawable.ic_fish);

        ArrayList<Category> categoryArrayList = new ArrayList<>();
        categoryArrayList.add(category1);
        categoryArrayList.add(category2);
        categoryArrayList.add(category3);
        categoryArrayList.add(category4);
        categoryArrayList.add(category5);


        CategoryAdapter categoryAdapter = new CategoryAdapter(categoryArrayList, binding.recyclerViewCat);

        binding.recyclerViewCat.setAdapter(categoryAdapter);
        binding.recyclerViewCat.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));


        Dish dish1 = new Dish("Chicken Burger", R.drawable.ic_burger_svg_image, 20);
        Dish dish2 = new Dish("Salad Burger", R.drawable.ic_burger_svg_image, 19);
        Dish dish3 = new Dish("Fish Burger", R.drawable.ic_burger_svg_image, 30);
        Dish dish4 = new Dish("Beaf Burger", R.drawable.ic_burger_svg_image, 35);

        ArrayList<Dish> dishArrayList = new ArrayList<>();
        dishArrayList.add(dish1);
        dishArrayList.add(dish2);
        dishArrayList.add(dish3);
        dishArrayList.add(dish4);

        DishAdapter dishAdapter = new DishAdapter(dishArrayList, binding.recyclerViewDish);

        binding.recyclerViewDish.setAdapter(dishAdapter);
        binding.recyclerViewDish.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));


        binding.editTextSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable editable) {}
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if(binding.editTextSearch.length() > 0) {
                    binding.textHintSearch.setAlpha(0);
                } else {
                    binding.textHintSearch.setAlpha(1);
                }

                String query = charSequence.toString();
                categoryAdapter.filter(query);
                dishAdapter.filter(query);
            }
        });
    }
}