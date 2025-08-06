package com.example.testing;


import android.os.Bundle;
import android.os.Handler;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;


import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;

import com.example.testing.databinding.MainLayoutBinding;


public class MainActivity extends AppCompatActivity {

    private SharedViewModel viewModel;
    private MainLayoutBinding binding;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_layout);

        binding = DataBindingUtil.setContentView(this,R.layout.main_layout);
        viewModel = new ViewModelProvider(this).get(SharedViewModel.class);
        binding.setViewModel(viewModel);
        binding.setLifecycleOwner(this);


        binding.submitButton.setOnClickListener(v -> {

            String username = viewModel.username.get().toString().trim();
            String email = viewModel.email.get().toString().trim();


            boolean isValid = true;

            // Username validation
            if (username.isEmpty()) {
                binding.usernameField.setError("Required field");
                isValid = false;
            } else if (!username.matches("^[a-zA-Z]{3,15}$")) {
                binding.usernameField.setError("Username must be 3-15 letters with no spaces/symbols");
                isValid = false;
            }

            // Email validation
            if (email.isEmpty()) {
                binding.emailField.setError("Required field");
                isValid = false;
            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                binding.emailField.setError("Invalid email format");
                isValid = false;
            }

            if (!isValid) return;



            new Handler().postDelayed(() -> {
                Bundle bundle = new Bundle();
                bundle.putString("username", username);
                bundle.putString("email", email);

                DisplayFragment fragment = new DisplayFragment();
                fragment.setArguments(bundle);

                FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                transaction.replace(R.id.fragmentContainer, fragment);
                transaction.addToBackStack(null);
                transaction.commit();

                binding.formLayout.setVisibility(View.GONE);
                viewModel.username.set("");
                viewModel.email.set("");


            }, 2000);
        });


    }
    @Override
    protected void onResume() {
        super.onResume();
        if (binding != null) {
            binding.formLayout.setVisibility(View.VISIBLE);
            binding.usernameField.setText(viewModel.username.get());
            binding.emailField.setText(viewModel.email.get());
        }
    }

}

