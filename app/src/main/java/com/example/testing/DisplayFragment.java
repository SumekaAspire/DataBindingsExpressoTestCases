package com.example.testing;


import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;

import com.example.testing.R;
import com.example.testing.databinding.FragmentDisplayBinding;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;

public class DisplayFragment extends Fragment {

  private SharedViewModel  viewModel;
  private FragmentDisplayBinding binding;

    @SuppressLint("MissingInflatedId")
    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
      binding = DataBindingUtil.inflate(inflater, R.layout.fragment_display, container, false);
      viewModel= new ViewModelProvider(requireActivity()).get(SharedViewModel.class);
      binding.setViewModel(viewModel);
      binding.setLifecycleOwner(getViewLifecycleOwner());


        Bundle args = getArguments();
        if (args != null) {
            viewModel.username.set(args.getString("username", ""));
           // viewModel.email.set(args.getString("email", ""));

            Toast.makeText(requireContext(), "Submission Successful", Toast.LENGTH_SHORT).show();
        }

        binding.dummyButton.setOnClickListener(v -> {
            Toast.makeText(requireContext(), "Button is clicked", Toast.LENGTH_SHORT).show();
        });

        binding.navigateFromFragmentToFragment.setOnClickListener(v -> {
            new Handler().postDelayed(() -> {
                AnotherFragment anotherFragment = new AnotherFragment();
                FragmentTransaction transaction = requireActivity().getSupportFragmentManager().beginTransaction();
                transaction.replace(R.id.fragmentContainer, anotherFragment);
                transaction.addToBackStack(null);
                transaction.commit();
            }, 2000);
        });

        return binding.getRoot();
    }
}
