package com.example.campusconnect.fragments;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

import com.example.campusconnect.R;

public class ContactFragment extends Fragment {

    public ContactFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
            R.layout.fragment_contact, container, false);

        Button callButton = view.findViewById(R.id.btn_call);

        callButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:")
            );

            startActivity(intent);
        });

        return view;
    }
}

