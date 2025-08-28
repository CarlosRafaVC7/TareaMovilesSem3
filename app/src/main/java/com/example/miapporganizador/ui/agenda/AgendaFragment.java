package com.example.miapporganizador.ui.agenda;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.miapporganizador.databinding.FragmentAgendaBinding;
import com.google.android.material.tabs.TabLayoutMediator;

public class AgendaFragment extends Fragment {

    private FragmentAgendaBinding binding;
    private final String[] tabs = {"Pendientes", "En progreso", "Completadas"};

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentAgendaBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        // Configurar ViewPager con el adaptador
        ViewPagerAdapter adapter = new ViewPagerAdapter(requireActivity());
        binding.viewPager.setAdapter(adapter);

        // Conectar TabLayout con ViewPager
        new TabLayoutMediator(binding.tabLayout, binding.viewPager,
                (tab, position) -> tab.setText(tabs[position])
        ).attach();

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}